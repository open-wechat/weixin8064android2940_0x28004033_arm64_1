package oa3;

/* loaded from: classes4.dex */
public final class q {
    public q(kotlin.jvm.internal.i iVar) {
    }

    public final String a(int i16) {
        StringBuilder sb6 = new StringBuilder();
        long j16 = i16 / 60000;
        long jFloor = (long) Math.floor((r1 % 60000) / 1000.0d);
        if (j16 < 10) {
            sb6.append("0");
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append(j16);
        sb7.append(':');
        sb6.append(sb7.toString());
        if (jFloor < 10) {
            sb6.append("0");
        }
        sb6.append(jFloor);
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
