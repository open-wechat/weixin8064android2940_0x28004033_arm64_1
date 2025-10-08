package com.tencent.mm.mj_publisher.finder.movie_composing;

import android.os.Build;
import android.os.Bundle;
import ap0.a0;
import bv4.m;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.ui.nk;
import cp0.i1;
import cp0.q6;
import d15.x;
import ep0.g0;
import fq0.c1;
import fq0.r;
import fq0.s1;
import java.util.Set;
import js0.m0;
import js0.m7;
import kotlin.Metadata;
import lq1.v;
import mp0.n;
import np0.j2;
import p55.d;
import ph5.z;
import pp0.o;
import rq0.a6;
import rq0.c5;
import rq0.d0;
import rq0.d9;
import rq0.gb;
import rq0.h;
import rq0.k9;
import rq0.la;
import rq0.n5;
import rq0.o1;
import rq0.p5;
import rq0.pb;
import rq0.u0;
import rq0.w6;
import rq0.y8;
import to0.u;
import tw4.a;
import uo0.f0;
import vo0.c;
import w00.e;
import wp0.q;
import zj0.h0;
import zj0.l0;
import zp0.v0;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/mj_publisher/finder/movie_composing/MovieComposingUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "<init>", "()V", "plugin-mj-template_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes6.dex */
public final class MovieComposingUI extends BaseMvvmActivity {
    @Override // com.tencent.mm.ui.component.UIComponentActivity
    public boolean enableLazyInitUIC() {
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.db9;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{c5.class, w6.class, h.class, gb.class, y8.class, u0.class, d9.class, pb.class, n5.class, o1.class, c1.class, r.class, s1.class, v0.class, sp0.r.class, i1.class, q6.class, f0.class, d0.class, k9.class, q.class, sp0.d0.class, j2.class, o.class, c.class, p5.class, n.class, a0.class, g0.class, u.class, la.class, a6.class});
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        getWindow().clearFlags(67108864);
        getWindow().clearFlags(134217728);
        getWindow().addFlags(Integer.MIN_VALUE);
        if (Build.VERSION.SDK_INT >= 29) {
            getWindow().setNavigationBarContrastEnforced(false);
        }
        x.e(getWindow(), -16777216);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        super.onCreate(bundle);
        if (bundle == null) {
            m mVarC = n0.c(e.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            e.t2((e) mVarC, "MCImport", "MJShootComposing", null, 0, 12, null);
        }
        setSelfNavigationBarVisible(8);
        getController().H0(0);
        getController().F0(0);
        setIsDarkActionbarBg(true);
        setLightNavigationbarIcon();
        findViewById(R.id.q8o).setPadding(0, nk.h(this), 0, 0);
        ((m0) ((h0) n0.c(h0.class))).Ra();
        v vVar = (v) n0.c(v.class);
        l0 l0Var = (l0) n0.c(l0.class);
        kq1.a aVar = (kq1.a) ((kq1.a) vVar).Ld(this, qq1.c.MJPublisherMovieComposingUI);
        aVar.Xd(this, ((m7) l0Var).da());
        aVar.xd(this, 12, 6, false);
        m mVarC2 = n0.c(e.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        e.i4((e) mVarC2, "andr_MJ_Edit_Video_Expose", null, 2, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        getWindow().clearFlags(128);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        getWindow().addFlags(128);
    }
}
