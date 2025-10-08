package com.tencent.mm.plugin.game.media.background;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import bv4.n0;
import cj3.c;
import com.tencent.mm.R;
import com.tencent.mm.booter.b;
import com.tencent.mm.plugin.gif.MMAnimateView;
import com.tencent.mm.plugin.recordvideo.ui.FakeVideoViewLayer;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.pluginsdk.ui.tools.r3;
import com.tencent.mm.pluginsdk.ui.tools.w3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.tools.n3;
import com.tencent.thumbplayer.api.ITPPlayer;
import d80.l2;
import e80.d1;
import e80.s0;
import ji1.h0;
import kj3.v;
import kotlin.jvm.internal.o;
import sv2.f;
import tw4.a;
import wq4.te0;
import xh3.e;
import xh3.g;
import xh3.n;

@a(3)
/* loaded from: classes13.dex */
public class GameFakeVideoUI extends MMActivity implements r3 {

    /* renamed from: e */
    public RelativeLayout f131672e;

    /* renamed from: f */
    public w3 f131673f;

    /* renamed from: g */
    public ImageView f131674g;

    /* renamed from: h */
    public RelativeLayout f131675h;

    /* renamed from: i */
    public TextView f131676i;

    /* renamed from: m */
    public String f131677m;

    /* renamed from: n */
    public n3 f131678n;

    /* renamed from: o */
    public c f131679o;

    /* renamed from: p */
    public long f131680p;

    /* renamed from: q */
    public long f131681q;

    /* renamed from: r */
    public final e4 f131682r = new e4(new f(this), true);

    /* renamed from: s */
    public int f131683s = 0;

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bfr;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        m2.j("MicroMsg.Haowan.GameFakeVideoUI", "on completion, startTime:%d", Long.valueOf(this.f131680p));
        ((VideoPlayerTextureView) this.f131673f).a(this.f131680p, true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        hideTitleView();
        getWindow().setFlags(1024, 1024);
        if (b.d() != null) {
            b.d().a();
        }
        this.f131672e = (RelativeLayout) findViewById(R.id.p0w);
        this.f131674g = (ImageView) findViewById(R.id.ght);
        this.f131675h = (RelativeLayout) findViewById(R.id.p06);
        this.f131676i = (TextView) findViewById(R.id.oyr);
        GameFakeVideoView gameFakeVideoView = new GameFakeVideoView(this);
        this.f131673f = gameFakeVideoView;
        gameFakeVideoView.setVideoCallback(this);
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -2);
        layoutParams.addRule(13);
        this.f131675h.addView((View) this.f131673f, layoutParams);
        String stringExtra = getIntent().getStringExtra("game_bg_mix_fake_local_id");
        if (stringExtra == null || !stringExtra.startsWith("weixin://bgmixid/")) {
            setResult(101);
            finish();
            return;
        }
        String taskId = stringExtra.replace("weixin://bgmixid/", "");
        m2.j("MicroMsg.Haowan.GameFakeVideoUI", "bgMixTaskId:%s", taskId);
        ((l2) ((d1) n0.c(d1.class))).getClass();
        o.g(taskId, "taskId");
        g gVarB = n.f423880a.b(taskId);
        if (gVarB == null || gVarB.y0() == null) {
            setResult(102);
            finish();
            return;
        }
        String str = gVarB.y0().f404101n;
        this.f131677m = str;
        m2.j("MicroMsg.Haowan.GameFakeVideoUI", "videoPath:%s", str);
        te0 te0Var = new te0();
        byte[] bArr = gVarB.field_baseItemData;
        if (bArr != null) {
            try {
                te0Var.parseFrom(bArr);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f131680p = te0Var.f410699e;
        this.f131681q = te0Var.f410700f;
        ((d80.c) ((s0) n0.c(s0.class))).getClass();
        e eVar = e.f423829a;
        FakeVideoViewLayer fakeVideoViewLayer = new FakeVideoViewLayer(this);
        this.f131679o = fakeVideoViewLayer;
        this.f131675h.addView(fakeVideoViewLayer, new ViewGroup.LayoutParams(-1, -1));
        this.f131679o.setFakeVideoInfo(gVarB);
        this.f131673f.setMute(((FakeVideoViewLayer) this.f131679o).f146652h);
        this.f131675h.setOnTouchListener(new sv2.e(this));
        this.f131678n = new n3(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        ((VideoPlayerTextureView) this.f131673f).stop();
        FakeVideoViewLayer fakeVideoViewLayer = (FakeVideoViewLayer) this.f131679o;
        StringBuilder sb6 = new StringBuilder("LogStory: stopFakeLayer ");
        te0 te0Var = fakeVideoViewLayer.f146649e;
        sb6.append(te0Var != null ? Long.valueOf(te0Var.f410714w) : null);
        m2.j(fakeVideoViewLayer.f146648d, sb6.toString(), null);
        ITPPlayer iTPPlayer = fakeVideoViewLayer.f146650f;
        if (iTPPlayer != null) {
            iTPPlayer.stop();
        }
        ITPPlayer iTPPlayer2 = fakeVideoViewLayer.f146650f;
        if (iTPPlayer2 != null) {
            iTPPlayer2.release();
        }
        fakeVideoViewLayer.f146650f = null;
        int childCount = fakeVideoViewLayer.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = fakeVideoViewLayer.getChildAt(i16);
            if (childAt instanceof MMAnimateView) {
                ((MMAnimateView) childAt).y();
            } else if (childAt instanceof v) {
                ((v) childAt).Q = false;
            }
        }
        fakeVideoViewLayer.f146655n = false;
        ImageView imageView = fakeVideoViewLayer.f146653i;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        ImageView imageView2 = fakeVideoViewLayer.f146653i;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        gk3.g gVar = fakeVideoViewLayer.f146654m;
        if (gVar != null) {
            gVar.c();
        }
        fakeVideoViewLayer.f146654m = null;
        this.f131682r.d();
        super.onDestroy();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        setResult(0);
        this.f131673f.stop();
        m2.e("MicroMsg.Haowan.GameFakeVideoUI", "play video error what %d extra %d.", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        ((VideoPlayerTextureView) this.f131673f).pause();
        FakeVideoViewLayer fakeVideoViewLayer = (FakeVideoViewLayer) this.f131679o;
        StringBuilder sb6 = new StringBuilder("LogStory: pauseFakeLayer ");
        te0 te0Var = fakeVideoViewLayer.f146649e;
        sb6.append(te0Var != null ? Long.valueOf(te0Var.f410714w) : null);
        m2.j(fakeVideoViewLayer.f146648d, sb6.toString(), null);
        ITPPlayer iTPPlayer = fakeVideoViewLayer.f146650f;
        if (iTPPlayer != null) {
            iTPPlayer.pause();
        }
        int childCount = fakeVideoViewLayer.getChildCount();
        for (int i16 = 0; i16 < childCount; i16++) {
            View childAt = fakeVideoViewLayer.getChildAt(i16);
            if (childAt instanceof MMAnimateView) {
                ((MMAnimateView) childAt).pause();
            } else if (childAt instanceof v) {
                ((v) childAt).Q = false;
            }
        }
        fakeVideoViewLayer.f146655n = false;
        ImageView imageView = fakeVideoViewLayer.f146653i;
        if (imageView != null) {
            imageView.setImageBitmap(null);
        }
        ImageView imageView2 = fakeVideoViewLayer.f146653i;
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        gk3.g gVar = fakeVideoViewLayer.f146654m;
        if (gVar != null) {
            gVar.c();
        }
        fakeVideoViewLayer.f146654m = null;
        super.onPause();
        w3 w3Var = this.f131673f;
        if (w3Var instanceof GameFakeVideoView) {
            ((GameFakeVideoView) w3Var).setKeepScreenOn(false);
        }
        h0.b();
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        setResult(-1);
        ((VideoPlayerTextureView) this.f131673f).start();
        this.f131683s = ((int) (this.f131681q - this.f131680p)) / 1000;
        this.f131682r.c(500L, 500L);
        ((VideoPlayerTextureView) this.f131673f).a(this.f131680p, true);
        m2.j("MicroMsg.Haowan.GameFakeVideoUI", "onPrepared videoView.start duration:%d", Integer.valueOf(this.f131683s));
    }

    /* JADX WARN: Removed duplicated region for block: B:245:0x0272  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [android.graphics.Matrix, java.lang.Object, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r5v13 */
    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onResume() {
        /*
            Method dump skipped, instructions count: 725
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.media.background.GameFakeVideoUI.onResume():void");
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public int p(int i16, int i17) {
        if (!this.f131673f.isPlaying()) {
            return 0;
        }
        long currentPosition = this.f131673f.getCurrentPosition();
        long j16 = this.f131681q;
        if (currentPosition < j16 || j16 >= this.f131673f.getDuration()) {
            return 0;
        }
        m2.j("MicroMsg.Haowan.GameFakeVideoUI", "currentPosition:%d reach endTime:%d, seekTo startTime:%d", Integer.valueOf(this.f131673f.getCurrentPosition()), Long.valueOf(this.f131681q), Long.valueOf(this.f131680p));
        this.f131673f.a(this.f131680p, true);
        return 0;
    }
}
