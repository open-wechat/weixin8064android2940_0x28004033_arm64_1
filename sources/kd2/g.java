package kd2;

import android.app.Activity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.plugin.finder.assist.f9;
import com.tencent.mm.plugin.finder.assist.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMFragmentActivity;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import pp2.qa;

/* loaded from: classes.dex */
public final class g implements u0 {

    /* renamed from: d, reason: collision with root package name */
    public final Activity f288464d;

    /* renamed from: e, reason: collision with root package name */
    public final i9 f288465e;

    /* renamed from: f, reason: collision with root package name */
    public final g0 f288466f;

    /* renamed from: g, reason: collision with root package name */
    public final x0 f288467g;

    public g(Activity activity) {
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f288464d = activity;
        g0 g0Var = new g0((MMFragmentActivity) activity, 3, 0L, 4, null);
        this.f288466f = g0Var;
        this.f288467g = y0.b();
        this.f288465e = f9.a(i9.f96777f, activity, activity.getResources().getString(R.string.f9y), 500L, null, 8, null);
        bv4.m mVarC = n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa.te((qa) mVarC, 1, g0Var.f288469b, g0Var.f288470c, null, 8, null);
    }

    public static final void a(g gVar) {
        gVar.getClass();
        m2.j("Finder.FinderLivePostForNearby", "handleConfirmPostLive", null);
        bv4.m mVarC = n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        g0 g0Var = gVar.f288466f;
        qa.te(qaVar, 4, g0Var.f288469b, g0Var.f288470c, null, 8, null);
        kotlinx.coroutines.l.d(gVar.f288467g, null, null, new b(gVar, null), 3, null);
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
    }
}
