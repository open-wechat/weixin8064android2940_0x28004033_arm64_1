package e24;

import kotlin.jvm.internal.q;

/* loaded from: classes4.dex */
public final class e extends q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public static final e f218037d = new e();

    public e() {
        super(2);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        long jLongValue = ((Number) obj).longValue();
        long jLongValue2 = ((Number) obj2).longValue();
        return Boolean.valueOf(((jLongValue < 0) ^ (jLongValue < jLongValue2)) ^ (jLongValue2 < 0));
    }
}
