package in;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.storage.i8;
import nt0.oa;

/* loaded from: classes7.dex */
public final class y implements yw0.n {

    /* renamed from: a */
    public hl.i0 f271202a;

    /* renamed from: b */
    public MvvmView f271203b;

    /* renamed from: c */
    public ey4.a f271204c;

    @Override // yw0.n
    public View a(Context context) throws Throwable {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f271202a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f271202a = i0VarA;
        c(null, this.f271204c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) throws Throwable {
        ey4.a aVar = (ey4.a) pVar;
        ey4.a aVar2 = this.f271204c;
        this.f271204c = aVar;
        c(aVar2, aVar);
    }

    public final void c(ey4.a aVar, ey4.a aVar2) throws Throwable {
        i8 i8VarN;
        hl.i0 i0Var = this.f271202a;
        if (aVar2 == null || i0Var == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        if (aVar2.p() <= 0 || aVar2.k() <= 0) {
            PInt pInt = new PInt();
            PInt pInt2 = new PInt();
            com.tencent.mm.sdk.platformtools.x.n0(aVar2.m(), pInt, pInt2);
            aVar2.u(pInt.value);
            aVar2.r(pInt2.value);
        }
        ju0.l lVar = new ju0.l();
        lVar.y(aVar2.m());
        lVar.B(aVar2.k());
        lVar.C(aVar2.p());
        lVar.f284231f = new x(aVar2, context);
        int i16 = aVar2.f25376d;
        if (aVar2.getLong(i16 + 0) > 0 && (i8VarN = sn0.g0.U0.n(aVar2.getString(i16 + 1), aVar2.getLong(i16 + 0))) != null) {
            g73.e eVar = new g73.e();
            oa.a(eVar, i8VarN);
            lVar.x(eVar);
        }
        MvvmView mvvmView = this.f271203b;
        if (mvvmView != null) {
            if (mvvmView == null) {
                return;
            }
            mvvmView.setViewModel(lVar);
            return;
        }
        int i17 = yw0.r.f440067n1;
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f271203b = ((xz4.a) nVarAa).l(context);
        i0Var.b().addView(this.f271203b, -1, -1);
        MvvmView mvvmView2 = this.f271203b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(lVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271204c;
    }
}
