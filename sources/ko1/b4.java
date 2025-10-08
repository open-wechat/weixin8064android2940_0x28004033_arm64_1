package ko1;

import java.util.BitSet;

/* loaded from: classes10.dex */
public final class b4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d4 f291845d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q3 f291846e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BitSet f291847f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f291848g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f291849h;

    public b4(d4 d4Var, q3 q3Var, BitSet bitSet, kotlin.jvm.internal.g0 g0Var, kotlin.jvm.internal.f0 f0Var) {
        this.f291845d = d4Var;
        this.f291846e = q3Var;
        this.f291847f = bitSet;
        this.f291848g = g0Var;
        this.f291849h = f0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d4 d4Var = this.f291845d;
        d4Var.f291938n = null;
        q3 q3Var = this.f291846e;
        d4Var.f291932e = q3Var.f292379a;
        d4Var.f291933f = q3Var.f292380b;
        d4Var.f291934g = q3Var.f292381c;
        d4Var.f291935h = this.f291847f;
        d4Var.notifyDataSetChanged();
        long j16 = this.f291848g.f292780d;
        d4Var.f291936i = j16;
        d4Var.f291937m = this.f291849h.f292775d;
        d4Var.f291931d.X6(j16, d4Var.f291932e.size(), d4Var.f291937m);
    }
}
