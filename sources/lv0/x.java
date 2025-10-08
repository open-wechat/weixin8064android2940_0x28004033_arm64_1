package lv0;

import s53.i0;
import wq4.lq4;

/* loaded from: classes7.dex */
public class x implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i0 f300845d;

    /* renamed from: e */
    public final /* synthetic */ int f300846e;

    /* renamed from: f */
    public final /* synthetic */ lq4 f300847f;

    /* renamed from: g */
    public final /* synthetic */ y f300848g;

    public x(y yVar, i0 i0Var, int i16, lq4 lq4Var) {
        this.f300848g = yVar;
        this.f300845d = i0Var;
        this.f300846e = i16;
        this.f300847f = lq4Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        b0 b0Var = this.f300848g.f300855m;
        int iB = this.f300845d.b();
        lq4 lq4Var = this.f300847f;
        b0Var.n(iB, this.f300846e, lq4Var == null ? "" : lq4Var.f404324e, lq4Var != null ? lq4Var.f404323d : "");
    }
}
