package com.tencent.mm.plugin.game.media;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import aw2.f;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.game.commlib.util.l;
import com.tencent.mm.plugin.game.commlib.util.m;
import com.tencent.mm.plugin.game.commlib.view.CycleProgressView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;
import cs.s0;
import dm.n;
import ds.r0;
import java.util.HashMap;
import java.util.Map;
import rv2.e3;
import rv2.g3;
import rv2.h3;
import rv2.i3;
import rv2.i4;
import rv2.l3;
import rv2.m3;
import rv2.n3;
import rv2.p3;
import rv2.q3;
import rv2.r3;
import rv2.t3;
import rv2.v3;
import rv2.w3;
import tw4.a;
import tw4.e1;

@a(19)
/* loaded from: classes10.dex */
public class GameVideoDownloadUI extends MMActivity {

    /* renamed from: t */
    public static final String f131641t = m.b(l.ONE_WEEK) + "haowan/";

    /* renamed from: e */
    public int f131642e;

    /* renamed from: g */
    public Context f131644g;

    /* renamed from: h */
    public String f131645h;

    /* renamed from: i */
    public int f131646i;

    /* renamed from: m */
    public String f131647m;

    /* renamed from: n */
    public String f131648n;

    /* renamed from: o */
    public String f131649o;

    /* renamed from: q */
    public CycleProgressView f131651q;

    /* renamed from: r */
    public w3 f131652r;

    /* renamed from: f */
    public final i4 f131643f = new m3(this);

    /* renamed from: p */
    public long f131650p = 0;

    /* renamed from: s */
    public int f131653s = 0;

    public final void K6(String str) {
        t3 t3Var = new t3(this, findViewById(R.id.imn));
        long jCurrentTimeMillis = System.currentTimeMillis();
        n nVar = new n();
        nVar.f214947d = "task_GameVideoDownloadUI";
        nVar.field_mediaId = this.f131645h;
        nVar.D1 = str;
        nVar.f214980y1 = 0;
        nVar.W = 3;
        nVar.Z = 4;
        w6.v(w6.s(this.f131649o));
        nVar.field_fullpath = this.f131649o;
        nVar.T1 = new v3(this, jCurrentTimeMillis, str, t3Var);
        this.f131650p = System.currentTimeMillis();
        w3 w3Var = new w3(this, nVar);
        this.f131652r = w3Var;
        x3.i(w3Var, 500L);
    }

    public final void L6() {
        m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "cancel video download!", null);
        com.tencent.mm.game.report.l.f(this.f131644g, 87, 8760, 1, 2, this.f131648n, this.f131653s, vd0.a.a(this.f131646i, M6(0)));
        int i16 = this.f131646i;
        if (i16 == 3) {
            ((s0) ((r0) n0.c(r0.class))).da(this.f131647m, "video download cancel", this.f131648n, -2, "video download cancel");
        } else if (i16 == 5) {
            setResult(-1, new Intent().putExtra("webview_callback_err", 1));
        }
        finish();
    }

    public final Map M6(int i16) {
        long jCurrentTimeMillis = this.f131650p != 0 ? System.currentTimeMillis() - this.f131650p : 0L;
        HashMap map = new HashMap();
        map.put("costtime", Long.valueOf(jCurrentTimeMillis));
        map.put("failid", Integer.valueOf(i16));
        return map;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.bhy;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "requestCode:%d, resultCode:%d", Integer.valueOf(i16), Integer.valueOf(i17));
        if ((this.f131642e == 11) || i16 != 223) {
            return;
        }
        setResult(i17, intent);
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        if (this.f131642e == 11) {
            ((m3) this.f131643f).a();
        } else {
            L6();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        this.f131644g = this;
        int intExtra = getIntent().getIntExtra("game_from", -1);
        this.f131642e = intExtra;
        if (intExtra == 11) {
            m3 m3Var = (m3) this.f131643f;
            MMActivity mMActivity = m3Var.f349899a;
            String stringExtra = mMActivity.getIntent().getStringExtra("video_url");
            String stringExtra2 = mMActivity.getIntent().getStringExtra("thumb_url");
            m3Var.f349902d = (CycleProgressView) mMActivity.findViewById(R.id.cq2);
            mMActivity.findViewById(R.id.d33).setOnClickListener(new e3(m3Var));
            ImageView imageView = (ImageView) mMActivity.findViewById(R.id.oz8);
            ImageView imageView2 = (ImageView) mMActivity.findViewById(R.id.oyi);
            int iH = f.h(mMActivity);
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) imageView2.getLayoutParams();
            layoutParams.width = iH;
            layoutParams.height = (iH * 1080) / 1920;
            imageView2.setLayoutParams(layoutParams);
            imageView.setVisibility(8);
            imageView2.setVisibility(0);
            vu0.a aVarB = vu0.a.b();
            wu0.f fVar = new wu0.f();
            fVar.f417281b = true;
            aVarB.i(stringExtra2, imageView, fVar.a(), new g3(m3Var, imageView, imageView2));
            m3Var.f349901c = m3.f349898f + "MMVideo_" + z2.a(stringExtra) + ".mp4";
            StringBuilder sb6 = new StringBuilder("MMVideo_");
            sb6.append(z2.b(stringExtra.getBytes()));
            m3Var.f349900b = sb6.toString();
            if (w4.i(mMActivity) == 0) {
                m3Var.b(stringExtra);
            } else {
                MMActivity mMActivity2 = m3Var.f349899a;
                e1.B(mMActivity2, mMActivity2.getString(R.string.fpu), "", mMActivity.getString(R.string.fps), mMActivity.getString(R.string.fpr), false, new h3(m3Var, stringExtra), new i3(m3Var));
            }
            m2.j("MicroMsg.GameVideoDownloadPerform", "onCreate", null);
            return;
        }
        this.f131646i = getIntent().getIntExtra("from", -1);
        this.f131647m = getIntent().getStringExtra("business_type");
        this.f131648n = getIntent().getStringExtra("appid");
        String stringExtra3 = getIntent().getStringExtra("video_url");
        String stringExtra4 = getIntent().getStringExtra("thumb_url");
        this.f131653s = getIntent().getIntExtra("game_haowan_source_scene_id", 0);
        this.f131651q = (CycleProgressView) findViewById(R.id.cq2);
        findViewById(R.id.d33).setOnClickListener(new n3(this));
        ImageView imageView3 = (ImageView) findViewById(R.id.oz8);
        ImageView imageView4 = (ImageView) findViewById(R.id.oyi);
        int iH2 = f.h(this.f131644g);
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) imageView4.getLayoutParams();
        layoutParams2.width = iH2;
        layoutParams2.height = (iH2 * 1080) / 1920;
        imageView4.setLayoutParams(layoutParams2);
        imageView3.setVisibility(8);
        imageView4.setVisibility(0);
        vu0.a aVarB2 = vu0.a.b();
        wu0.f fVar2 = new wu0.f();
        fVar2.f417281b = true;
        aVarB2.i(stringExtra4, imageView3, fVar2.a(), new p3(this, imageView3, imageView4));
        Bundle bundleExtra = getIntent().getBundleExtra("ext_data");
        if (bundleExtra != null) {
            this.f131649o = bundleExtra.getString("key_video_cache_path");
            this.f131645h = bundleExtra.getString("key_video_media_id");
        }
        m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "video cache path:%s", this.f131649o);
        if (!w6.k(this.f131649o)) {
            this.f131649o = f131641t + "MMVideo_" + z2.a(stringExtra3) + ".mp4";
        }
        if (x8.K0(this.f131645h)) {
            this.f131645h = "MMVideo_" + z2.a(stringExtra3);
        }
        if ((w4.i(this) == 0) || this.f131646i != 3) {
            K6(stringExtra3);
        } else {
            e1.B(this, getString(R.string.fpv), "", getString(R.string.fps), getString(R.string.fpr), false, new q3(this, stringExtra3), new r3(this));
        }
        m2.j("MicroMsg.Haowan.GameVideoDownloadUI", "onCreate", null);
        com.tencent.mm.game.report.l.f(this, 87, 8760, 0, 1, this.f131648n, this.f131653s, vd0.a.a(this.f131646i, null));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (!(this.f131642e == 11)) {
            w3 w3Var = this.f131652r;
            if (w3Var != null) {
                x3.l(w3Var);
            }
            ((gb0.e1) ((hb0.n0) n0.c(hb0.n0.class))).getClass();
            aw0.m2.ga().f(this.f131645h, null);
            return;
        }
        m3 m3Var = (m3) this.f131643f;
        l3 l3Var = m3Var.f349903e;
        if (l3Var != null) {
            x3.l(l3Var);
        }
        ((gb0.e1) ((hb0.n0) n0.c(hb0.n0.class))).getClass();
        aw0.m2.ga().f(m3Var.f349900b, null);
    }
}
