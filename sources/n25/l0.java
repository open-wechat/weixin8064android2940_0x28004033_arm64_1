package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderFeedMvvmView;

/* loaded from: classes7.dex */
public final class l0 implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.i0 f308481a;

    /* renamed from: b, reason: collision with root package name */
    public MvvmView f308482b;

    /* renamed from: c, reason: collision with root package name */
    public ux4.i f308483c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308481a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308481a = i0VarA;
        c(null, this.f308483c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.i iVar = (ux4.i) pVar;
        ux4.i iVar2 = this.f308483c;
        this.f308483c = iVar;
        c(iVar2, iVar);
    }

    public final void c(ux4.i iVar, ux4.i iVar2) {
        hl.i0 i0Var;
        ju0.i iVar3;
        if (iVar2 == null || (i0Var = this.f308481a) == null || (iVar3 = iVar2.f376840e) == null) {
            return;
        }
        MvvmView mvvmView = this.f308482b;
        if (mvvmView != null) {
            mvvmView.setViewModel(iVar3);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        Context context = i0Var.f262668a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f308482b = new ChattingFinderFeedMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f308482b, -1, -1);
        MvvmView mvvmView2 = this.f308482b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(iVar3);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308483c;
    }
}
