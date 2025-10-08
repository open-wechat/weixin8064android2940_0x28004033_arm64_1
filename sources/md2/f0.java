package md2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.coroutines.Continuation;
import wq4.d24;

/* loaded from: classes.dex */
public final class f0 {

    /* renamed from: a, reason: collision with root package name */
    public static final f0 f304024a = new f0();

    public final Object a(AppCompatActivity appCompatActivity, d24 d24Var, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        us4.n nVar = new us4.n(rVar);
        LifecycleScope lifecycleScope = new LifecycleScope("FinderLiveShareProductDialog", appCompatActivity, 0, 4, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveShareProductDialog", "open product share, appId = " + d24Var.getString(0) + ", entranceGMsgId = " + d24Var.getString(7) + ", productId = " + d24Var.getString(1) + ", ecSource = " + d24Var.getString(4) + ", token = " + d24Var.getString(5) + ", finderUsername = " + d24Var.getString(6), null);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) appCompatActivity, 0, true);
        i1Var.O1 = false;
        i1Var.L1 = true;
        i1Var.U1 = false;
        ((com.tencent.mm.pluginsdk.forward.m) ((qo4.w1) bv4.n0.c(qo4.w1.class))).getClass();
        new com.tencent.mm.pluginsdk.forward.m().ga(appCompatActivity, i1Var, 2, null, new e0(d24Var, i1Var, lifecycleScope, d24Var, appCompatActivity, nVar));
        i1Var.f198461i = new y(i1Var, appCompatActivity, d24Var);
        i1Var.f198463m = new z(d24Var, appCompatActivity);
        c0 c0Var = new c0(lifecycleScope, i1Var, nVar, d24Var, appCompatActivity, d24Var);
        i1Var.f198469q = c0Var;
        i1Var.f198475t = c0Var;
        i1Var.p(new a0(nVar));
        i1Var.u();
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
