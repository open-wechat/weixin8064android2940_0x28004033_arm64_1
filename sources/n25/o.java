package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingFinderNameCardMvvmView;

/* loaded from: classes7.dex */
public final class o implements yw0.n {

    /* renamed from: a */
    public hl.i0 f308494a;

    /* renamed from: b */
    public MvvmView f308495b;

    /* renamed from: c */
    public ux4.e f308496c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308494a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308494a = i0VarA;
        c(null, this.f308496c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        ux4.e eVar = (ux4.e) pVar;
        ux4.e eVar2 = this.f308496c;
        this.f308496c = eVar;
        c(eVar2, eVar);
    }

    public final void c(ux4.e eVar, ux4.e eVar2) {
        dn4.d dVar;
        hl.i0 i0Var = this.f308494a;
        String strK = eVar2 != null ? eVar2.k() : null;
        if (eVar2 == null || i0Var == null || strK == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        qn4.c cVar = new qn4.c();
        cVar.fromXml(strK);
        bn4.b bVarM = cVar.m();
        if (bVarM == null || (dVar = (dn4.d) bVarM.getCustom(bVarM.f17155e + 56)) == null) {
            return;
        }
        ju0.k kVar = new ju0.k();
        kVar.f284226d = dVar;
        kVar.f284228f = new n(this, context, dVar, eVar2);
        MvvmView mvvmView = this.f308495b;
        if (mvvmView != null) {
            mvvmView.setViewModel(kVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f308495b = new ChattingFinderNameCardMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f308495b, -1, -1);
        MvvmView mvvmView2 = this.f308495b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(kVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308496c;
    }
}
