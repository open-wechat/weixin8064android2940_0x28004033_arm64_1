package n25;

import android.content.Context;
import android.view.View;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingLocationMvvmView;

/* loaded from: classes7.dex */
public final class c0 implements yw0.n {

    /* renamed from: a */
    public hl.i0 f308429a;

    /* renamed from: b */
    public MvvmView f308430b;

    /* renamed from: c */
    public iy4.a f308431c;

    @Override // yw0.n
    public View a(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        hl.i0 i0Var = this.f308429a;
        View view = i0Var != null ? i0Var.f262668a : null;
        if (view != null) {
            return view;
        }
        hl.i0 i0VarA = hl.i0.a(context);
        this.f308429a = i0VarA;
        c(null, this.f308431c);
        return i0VarA.f262668a;
    }

    @Override // yw0.n
    public void b(yw0.p pVar) {
        iy4.a aVar = (iy4.a) pVar;
        iy4.a aVar2 = this.f308431c;
        this.f308431c = aVar;
        c(aVar2, aVar);
    }

    public final void c(iy4.a aVar, iy4.a aVar2) {
        hl.i0 i0Var = this.f308429a;
        if (aVar2 == null || i0Var == null) {
            return;
        }
        Context context = i0Var.f262668a.getContext();
        ju0.m mVar = new ju0.m();
        sn0.f0 f0Var = sn0.g0.U0;
        int i16 = aVar2.f25376d;
        i8 i8VarN = f0Var.n(aVar2.getString(i16 + 1), aVar2.getLong(i16 + 0));
        if (i8VarN == null || i8VarN.getMsgId() <= 0) {
            tn4.b bVarK = aVar2.k();
            mVar.f284235d = bVarK != null ? bVarK.k() : null;
        } else {
            tn4.b bVar = new tn4.b();
            String strJ = i8VarN.j();
            if (strJ == null) {
                strJ = "";
            }
            bVar.fromXml(strJ);
            mVar.f284235d = bVar.k();
        }
        MvvmView mvvmView = this.f308430b;
        if (mvvmView != null) {
            mvvmView.setViewModel(mVar);
            return;
        }
        bv4.m mVarC = bv4.n0.c(yw0.r.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((yw0.t) ((yw0.r) mVarC)).aa();
        kotlin.jvm.internal.o.d(context);
        this.f308430b = new ChattingLocationMvvmView(context, null, 0, 6, null);
        i0Var.b().addView(this.f308430b, -1, -1);
        MvvmView mvvmView2 = this.f308430b;
        if (mvvmView2 == null) {
            return;
        }
        mvvmView2.setViewModel(mVar);
    }

    @Override // yw0.n
    public yw0.p getViewModel() {
        return this.f308431c;
    }
}
