package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingEmojiMvvmView;
import nt0.kc;

/* loaded from: classes7.dex */
public final class d implements yw0.n {

    /* renamed from: a */
    public hl.i0 f308432a;

    /* renamed from: b */
    public MvvmView f308433b;

    /* renamed from: c */
    public bx4.a f308434c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308432a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view == null) {
            hl.i0 i0VarA = hl.i0.a(context);
            this.f308432a = i0VarA;
            c(null, this.f308434c);
            view = i0VarA.f262668a;
        }
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        view.setScaleX(0.7f);
        view.setScaleY(0.7f);
        return view;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        bx4.a aVar = (bx4.a) pVar;
        bx4.a aVar2 = this.f308434c;
        this.f308434c = aVar;
        c(aVar2, aVar);
    }

    public final void c(bx4.a aVar, bx4.a aVar2) {
        hl.i0 i0Var = this.f308432a;
        if (aVar2 == null || i0Var == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        ju0.f fVar = new ju0.f();
        fVar.u(kc.c());
        fVar.x(0);
        String strK = aVar2.k();
        if (strK == null) {
            strK = "";
        }
        fVar.y(strK);
        rn0.q qVarU = rn0.q.u(aVar2.m());
        String str = qVarU != null ? qVarU.f347415d : null;
        if (str == null) {
            str = "";
        }
        fVar.s(str);
        String str2 = qVarU != null ? qVarU.G : null;
        fVar.t(str2 != null ? str2 : "");
        MvvmView mvvmView = this.f308433b;
        if (mvvmView != null) {
            mvvmView.setViewModel(fVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f308433b = new ChattingEmojiMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f308433b, -1, -1);
        MvvmView mvvmView2 = this.f308433b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(fVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308434c;
    }
}
