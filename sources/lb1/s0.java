package lb1;

import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class s0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b1 f297262d;

    public s0(b1 b1Var) {
        this.f297262d = b1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l2 l2Var = l2.f297218a;
        b1 b1Var = this.f297262d;
        j2 j2VarA = l2Var.a(b1Var.f297090b);
        if (j2VarA != null) {
            j2 j2VarA2 = l2Var.a(b1Var.f297090b);
            Long lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297182n) : null;
            kotlin.jvm.internal.o.d(lValueOf);
            j2VarA.f297182n = lValueOf.longValue() + 1;
        }
        String string = b1Var.f297089a.getString(R.string.f46120m7);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        b1Var.a(string);
    }
}
