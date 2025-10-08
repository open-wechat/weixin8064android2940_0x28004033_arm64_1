package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingNoteMvvmView;

/* loaded from: classes7.dex */
public final class g0 implements yw0.n {

    /* renamed from: a, reason: collision with root package name */
    public hl.i0 f308451a;

    /* renamed from: b, reason: collision with root package name */
    public MvvmView f308452b;

    /* renamed from: c, reason: collision with root package name */
    public sx4.c f308453c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308451a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308451a = i0VarA;
        c(null, this.f308453c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        sx4.c cVar = (sx4.c) pVar;
        sx4.c cVar2 = this.f308453c;
        this.f308453c = cVar;
        c(cVar2, cVar);
    }

    public final void c(sx4.c cVar, sx4.c cVar2) {
        String string;
        bn4.b bVarM;
        hl.i0 i0Var = this.f308451a;
        qn4.c cVarM = cVar2 != null ? cVar2.m() : null;
        if (cVar2 == null || i0Var == null || cVarM == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        ju0.o oVar = new ju0.o();
        xn4.w wVar = new xn4.w();
        qn4.c cVarM2 = cVar2.m();
        if (cVarM2 == null || (bVarM = cVarM2.m()) == null || (string = bVarM.getString(bVarM.f17155e + 43)) == null) {
            string = "";
        }
        wVar.fromXml(string);
        oVar.f284242g = wVar;
        oVar.f284243h = cVar2.getScene() == 1;
        int i16 = cVar2.f25376d;
        oVar.f284239d = cVar2.getLong(i16 + 0);
        String string2 = cVar2.getString(i16 + 1);
        kotlin.jvm.internal.o.g(string2, "<set-?>");
        oVar.f284240e = string2;
        oVar.f284241f = R.drawable.d17;
        oVar.f284244i = new f0(cVar2, context, cVarM);
        MvvmView mvvmView = this.f308452b;
        if (mvvmView != null) {
            mvvmView.setViewModel(oVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f308452b = new ChattingNoteMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f308452b, -1, -1);
        MvvmView mvvmView2 = this.f308452b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(oVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308453c;
    }
}
