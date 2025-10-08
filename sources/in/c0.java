package in;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingRecordMvvmView;
import vr.u1;

/* loaded from: classes7.dex */
public final class c0 implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.i0 f271136a;

    /* renamed from: b, reason: collision with root package name */
    public MvvmView f271137b;

    /* renamed from: c, reason: collision with root package name */
    public vy4.a f271138c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f271136a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f271136a = i0VarA;
        c(null, this.f271138c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        vy4.a aVar = (vy4.a) pVar;
        vy4.a aVar2 = this.f271138c;
        this.f271138c = aVar;
        c(aVar2, aVar);
    }

    public final void c(vy4.a aVar, vy4.a aVar2) {
        Context context;
        hl.i0 i0Var = this.f271136a;
        qn4.c cVarM = aVar2 != null ? aVar2.m() : null;
        if (aVar2 == null || i0Var == null || cVarM == null || (context = i0Var.f262668a.getContext()) == null) {
            return;
        }
        bv4.m mVarC = bv4.n0.c(u1.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ju0.p pVarAa = ((pz4.q) ((u1) mVarC)).aa(context, cVarM);
        pVarAa.f284249f = R.drawable.d17;
        pVarAa.f284250g = new b0(aVar2, context, cVarM);
        MvvmView mvvmView = this.f271137b;
        if (mvvmView != null) {
            mvvmView.setViewModel(pVarAa);
            return;
        }
        bv4.m mVarC2 = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC2)).aa();
        this.f271137b = new ChattingRecordMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f271137b, -1, -1);
        MvvmView mvvmView2 = this.f271137b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(pVarAa);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271138c;
    }
}
