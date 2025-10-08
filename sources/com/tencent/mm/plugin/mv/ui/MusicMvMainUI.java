package com.tencent.mm.plugin.mv.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import ca3.t;
import com.tencent.mm.R;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.MusicCheckErrorEvent;
import com.tencent.mm.autogen.events.MusicPlayerEvent;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvMainUIC;
import com.tencent.mm.plugin.mv.ui.uic.MusicMvSongInfoUIC;
import com.tencent.mm.plugin.mv.ui.uic.d0;
import com.tencent.mm.plugin.mv.ui.uic.e1;
import com.tencent.mm.plugin.mv.ui.uic.k0;
import com.tencent.mm.plugin.mv.ui.uic.n0;
import com.tencent.mm.plugin.mv.ui.uic.q7;
import com.tencent.mm.plugin.mv.ui.uic.s1;
import com.tencent.mm.plugin.mv.ui.uic.t0;
import com.tencent.mm.plugin.mv.ui.uic.y0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import da3.b1;
import da3.q0;
import dl.ik;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.q1;
import ph5.z;
import tw4.a;
import x50.c0;
import x74.l;
import y50.h0;
import zl2.x0;

@a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/mv/ui/MusicMvMainUI;", "Lcom/tencent/mm/plugin/mv/ui/BaseMusicMvUI;", "<init>", "()V", "plugin-mv_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class MusicMvMainUI extends BaseMusicMvUI {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f142045i = 0;

    /* renamed from: f, reason: collision with root package name */
    public final String f142046f = "MicroMsg.Mv.MusicMvMainUI";

    /* renamed from: g, reason: collision with root package name */
    public final MusicMvMainUI$musicPlayEventListener$1 f142047g;

    /* renamed from: h, reason: collision with root package name */
    public final IListener f142048h;

    /* JADX WARN: Type inference failed for: r1v0, types: [com.tencent.mm.plugin.mv.ui.MusicMvMainUI$musicPlayEventListener$1] */
    public MusicMvMainUI() {
        final b0 b0Var = b0.f50648d;
        this.f142047g = new IListener<MusicPlayerEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.MusicMvMainUI$musicPlayEventListener$1
            {
                this.__eventId = -1155728636;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicPlayerEvent event = (MusicPlayerEvent) iEvent;
                o.g(event, "event");
                ik ikVar = event.f51857g;
                Integer numValueOf = ikVar != null ? Integer.valueOf(ikVar.f213155a) : null;
                if (numValueOf == null || numValueOf.intValue() != 4) {
                    return false;
                }
                m2.j(this.f142050d.f142046f, "musicPlayEventListener error", null);
                l lVar = l.f421331a;
                return false;
            }
        };
        this.f142048h = new IListener<MusicCheckErrorEvent>(b0Var) { // from class: com.tencent.mm.plugin.mv.ui.MusicMvMainUI$musicCheckErrorListener$1
            {
                this.__eventId = -1443570203;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                MusicCheckErrorEvent event = (MusicCheckErrorEvent) iEvent;
                o.g(event, "event");
                MusicMvMainUI musicMvMainUI = this.f142049d;
                m2.j(musicMvMainUI.f142046f, "musicCheckErrorListener check error", null);
                if (event.f51856g.f213042a == 0) {
                    m2.e(musicMvMainUI.f142046f, "musicCheckErrorListener, must has error.", null);
                    return false;
                }
                l lVar = l.f421331a;
                return false;
            }
        };
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45340c52;
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set setImportUIComponents = super.importUIComponents();
        if (setImportUIComponents != null) {
            return q1.g(setImportUIComponents, z.y0(new Class[]{n0.class, q7.class, MusicMvSongInfoUIC.class, e1.class, d0.class, MusicMvMainUIC.class, x0.class, t0.class, s1.class, k0.class, y0.class}));
        }
        return null;
    }

    @Override // com.tencent.mm.plugin.mv.ui.BaseMusicMvUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!(t.f21326g != null)) {
            finish();
            m2.e(this.f142046f, "MusicPlayerManager is not init!", null);
            return;
        }
        la3.a.f297022b = "2.0";
        h0 h0Var = (h0) bv4.n0.c(h0.class);
        Bundle extras = getIntent().getExtras();
        ((c0) h0Var).getClass();
        q0.f(extras);
        if (getIntent().getStringExtra("key_mv_thumb_path") == null) {
            h0 h0Var2 = (h0) bv4.n0.c(h0.class);
            String stringExtra = getIntent().getStringExtra("key_mv_album_cover_url");
            ((c0) h0Var2).getClass();
            m2.j("MicroMsg.GlobalMusicFloatBallManager", "updateCurrentMusicCover %s", stringExtra);
            b1.f209430b.y2(stringExtra, true);
        }
        hideTitleView();
        View decorView = getWindow().getDecorView();
        o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1280);
        setActionbarColor(getContext().getResources().getColor(R.color.a9e));
        hideActionbarLine();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        setBounceEnabled(false);
        super.onCreateBeforeSetContentView();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        la3.a.f297022b = "1.0";
    }

    @Override // com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        m2.j(this.f142046f, "onNewIntent", null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        dead();
        this.f142048h.dead();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        alive();
        this.f142048h.alive();
    }
}
