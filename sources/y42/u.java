package y42;

/* loaded from: classes2.dex */
public final class u {
    public u(kotlin.jvm.internal.i iVar) {
    }

    public final String a(long j16, int i16) {
        Integer num = (Integer) i0.f429560y.get(Integer.valueOf(i16));
        int iIntValue = num != null ? num.intValue() : 0;
        if (iIntValue > 0) {
            i16 = iIntValue;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j16);
        sb6.append('#');
        sb6.append(i16);
        return sb6.toString();
    }
}
