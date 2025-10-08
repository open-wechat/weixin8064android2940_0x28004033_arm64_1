package m42;

import com.tencent.mm.plugin.finder.extension.reddot.ra;

/* loaded from: classes9.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ra f302443d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f302444e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f302445f;

    public y(ra raVar, c0 c0Var, int i16) {
        this.f302443d = raVar;
        this.f302444e = c0Var;
        this.f302445f = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ra raVar = this.f302443d;
        int i16 = this.f302445f;
        c0 c0Var = this.f302444e;
        if (raVar == null) {
            a2.a(c0Var.e(), i16, false, 2, null);
            return;
        }
        a2.a(c0Var.c(), i16, false, 2, null);
        c0Var.f302250q = i16;
        h1.f302308a.b(c0Var.g(), c0Var.f302249p, c0Var.f302251r, c0Var.f302250q);
    }
}
