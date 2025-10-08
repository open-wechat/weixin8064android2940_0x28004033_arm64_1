package in;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingAppBrandMvvmView;

/* loaded from: classes7.dex */
public final class f implements yw0.n {

    /* renamed from: a */
    public hl.i0 f271146a;

    /* renamed from: b */
    public MvvmView f271147b;

    /* renamed from: c */
    public dx4.b f271148c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f271146a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f271146a = i0VarA;
        c(null, this.f271148c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        dx4.b bVar = (dx4.b) pVar;
        dx4.b bVar2 = this.f271148c;
        this.f271148c = bVar;
        c(bVar2, bVar);
    }

    public final void c(dx4.b bVar, dx4.b bVar2) {
        hl.i0 i0Var = this.f271146a;
        bn4.b bVarK = bVar2 != null ? bVar2.k() : null;
        if (bVar2 == null || i0Var == null || bVarK == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        ju0.b bVar3 = new ju0.b();
        bVar3.f284153r = 1295;
        bn4.b bVarK2 = bVar2.k();
        bVar3.f284145g = bVarK2 != null ? (zm4.d) bVarK2.getCustom(bVarK2.f17155e + 38) : null;
        bn4.b bVarK3 = bVar2.k();
        bVar3.f284146h = bVarK3 != null ? (bn4.a) bVarK3.getCustom(bVarK3.f17155e + 8) : null;
        bn4.b bVarK4 = bVar2.k();
        bVar3.f284142d = bVarK4 != null ? bVarK4.getString(bVarK4.f437858d + 2) : null;
        bVar3.f284143e = bVar2.m();
        bn4.b bVarK5 = bVar2.k();
        bVar3.f284144f = bVarK5 != null ? bVarK5.getString(bVarK5.f17155e + 12) : null;
        if (bVar2.getBoolean(bVar2.f25376d + 6)) {
            bVar3.f284149n = e.f271143d;
        }
        MvvmView mvvmView = this.f271147b;
        if (mvvmView != null) {
            mvvmView.setViewModel(bVar3);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f271147b = new ChattingAppBrandMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f271147b, -1, -1);
        MvvmView mvvmView2 = this.f271147b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(bVar3);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f271148c;
    }
}
