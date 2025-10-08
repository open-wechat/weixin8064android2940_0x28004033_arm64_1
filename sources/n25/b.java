package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingCardMvvmView;

/* loaded from: classes7.dex */
public final class b implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.i0 f308422a;

    /* renamed from: b, reason: collision with root package name */
    public MvvmView f308423b;

    /* renamed from: c, reason: collision with root package name */
    public ex4.a f308424c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308422a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308422a = i0VarA;
        c(null, this.f308424c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ex4.a aVar = (ex4.a) pVar;
        ex4.a aVar2 = this.f308424c;
        this.f308424c = aVar;
        c(aVar2, aVar);
    }

    public final void c(ex4.a aVar, ex4.a aVar2) {
        hl.i0 i0Var = this.f308422a;
        if (aVar2 == null || i0Var == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        ju0.e eVar = new ju0.e();
        eVar.f284174d = aVar2.k();
        eVar.f284177g = new a(aVar2);
        MvvmView mvvmView = this.f308423b;
        if (mvvmView != null) {
            mvvmView.setViewModel(eVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f308423b = new ChattingCardMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f308423b, -1, -1);
        MvvmView mvvmView2 = this.f308423b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(eVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308424c;
    }
}
