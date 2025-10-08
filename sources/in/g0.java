package in;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.mvvm.MvvmView;

/* loaded from: classes7.dex */
public final class g0 implements yw0.n {

    /* renamed from: a */
    public hl.i0 f271158a;

    /* renamed from: b */
    public rz4.a f271159b;

    /* renamed from: c */
    public MvvmView f271160c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f271158a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f271158a = i0VarA;
        c(null, this.f271159b);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        rz4.a aVar = (rz4.a) pVar;
        rz4.a aVar2 = this.f271159b;
        this.f271159b = aVar;
        c(aVar2, aVar);
    }

    public final void c(rz4.a aVar, rz4.a aVar2) {
        hl.i0 i0Var = this.f271158a;
        if (aVar2 == null || i0Var == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        ju0.v vVar = new ju0.v();
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        vVar.f284274d = c2.ya().t4(aVar2.getThumbPath(), is4.a.g(context), context, R.drawable.bzt);
        vVar.f284280m = aVar2.getVideoDuration();
        vVar.f284290w = new f0(aVar2, context);
        MvvmView mvvmView = this.f271160c;
        if (mvvmView != null) {
            if (mvvmView == null) {
                return;
            }
            mvvmView.setViewModel(vVar);
            return;
        }
        int i16 = yw0.r.f440067n1;
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f271160c = ((xz4.a) nVarAa).n(context);
        i0Var.b().addView(this.f271160c, -1, -1);
        MvvmView mvvmView2 = this.f271160c;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(vVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271159b;
    }
}
