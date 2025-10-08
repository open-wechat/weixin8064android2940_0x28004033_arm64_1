package lb1;

import com.tencent.mm.R;
import wq4.kn5;

/* loaded from: classes8.dex */
public final class r0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kn5 f297254d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f297255e;

    public r0(kn5 kn5Var, b1 b1Var) {
        this.f297254d = kn5Var;
        this.f297255e = b1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Long lValueOf;
        int i16 = this.f297254d.f403292d;
        b1 b1Var = this.f297255e;
        if (i16 == 0) {
            l2 l2Var = l2.f297218a;
            j2 j2VarA = l2Var.a(b1Var.f297090b);
            if (j2VarA == null) {
                return;
            }
            j2 j2VarA2 = l2Var.a(b1Var.f297090b);
            lValueOf = j2VarA2 != null ? Long.valueOf(j2VarA2.f297181m) : null;
            kotlin.jvm.internal.o.d(lValueOf);
            j2VarA.f297181m = lValueOf.longValue() + 1;
            return;
        }
        if (i16 == 1) {
            l2 l2Var2 = l2.f297218a;
            j2 j2VarA3 = l2Var2.a(b1Var.f297090b);
            if (j2VarA3 != null) {
                j2 j2VarA4 = l2Var2.a(b1Var.f297090b);
                lValueOf = j2VarA4 != null ? Long.valueOf(j2VarA4.f297182n) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA3.f297182n = lValueOf.longValue() + 1;
            }
            String string = b1Var.f297089a.getString(R.string.f46120m7);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            b1Var.a(string);
            return;
        }
        if (i16 == 2) {
            l2 l2Var3 = l2.f297218a;
            j2 j2VarA5 = l2Var3.a(b1Var.f297090b);
            if (j2VarA5 != null) {
                j2 j2VarA6 = l2Var3.a(b1Var.f297090b);
                lValueOf = j2VarA6 != null ? Long.valueOf(j2VarA6.f297182n) : null;
                kotlin.jvm.internal.o.d(lValueOf);
                j2VarA5.f297182n = lValueOf.longValue() + 1;
            }
            String string2 = b1Var.f297089a.getString(R.string.f46121m8);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            b1Var.a(string2);
            return;
        }
        l2 l2Var4 = l2.f297218a;
        j2 j2VarA7 = l2Var4.a(b1Var.f297090b);
        if (j2VarA7 != null) {
            j2 j2VarA8 = l2Var4.a(b1Var.f297090b);
            lValueOf = j2VarA8 != null ? Long.valueOf(j2VarA8.f297182n) : null;
            kotlin.jvm.internal.o.d(lValueOf);
            j2VarA7.f297182n = lValueOf.longValue() + 1;
        }
        String string3 = b1Var.f297089a.getString(R.string.f46120m7);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        b1Var.a(string3);
    }
}
