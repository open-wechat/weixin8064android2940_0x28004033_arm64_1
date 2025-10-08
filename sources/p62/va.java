package p62;

import wq4.rv1;

/* loaded from: classes.dex */
public final class va implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ gb f325180d;

    public va(gb gbVar) {
        this.f325180d = gbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        gb gbVar = this.f325180d;
        gbVar.getClass();
        ah0.v.V(new fb(true, gbVar, new r9(gbVar)));
        b32.s1 s1Var = gbVar.H;
        String str = "";
        String strO0 = s1Var != null ? s1Var.O0() : "";
        rv1 rv1Var = gbVar.I;
        if (rv1Var != null && (string = rv1Var.getString(4)) != null) {
            str = string;
        }
        rg0.j1.d().g(new g32.u6(strO0, str));
    }
}
