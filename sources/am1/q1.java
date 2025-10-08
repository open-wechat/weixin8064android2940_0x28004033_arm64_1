package am1;

import android.text.SpannableStringBuilder;

/* loaded from: classes4.dex */
public final class q1 {
    public q1(kotlin.jvm.internal.i iVar) {
    }

    public final long a(CharSequence source) {
        r1[] r1VarArr;
        r1 r1Var;
        kotlin.jvm.internal.o.g(source, "source");
        if (!(source instanceof SpannableStringBuilder) || (r1VarArr = (r1[]) ((SpannableStringBuilder) source).getSpans(0, source.length(), r1.class)) == null) {
            return 0L;
        }
        if (r1VarArr.length == 0) {
            r1Var = null;
        } else {
            r1 r1Var2 = r1VarArr[0];
            int length = r1VarArr.length - 1;
            if (length != 0) {
                long j16 = r1Var2.f4420d;
                ph5.x0 it = new ji5.k(1, length).iterator();
                while (((ji5.j) it).f280347f) {
                    r1 r1Var3 = r1VarArr[it.b()];
                    long j17 = r1Var3.f4420d;
                    if (j16 < j17) {
                        r1Var2 = r1Var3;
                        j16 = j17;
                    }
                }
            }
            r1Var = r1Var2;
        }
        if (r1Var != null) {
            return r1Var.f4420d;
        }
        return 0L;
    }
}
