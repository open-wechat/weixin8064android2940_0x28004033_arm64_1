package rg1;

/* loaded from: classes5.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final long f345633a = System.currentTimeMillis();

    public String toString() {
        StringBuilder sb6 = new StringBuilder("ST(start=");
        long j16 = this.f345633a;
        sb6.append(j16);
        sb6.append(", elapsed=");
        sb6.append(System.currentTimeMillis() - j16);
        sb6.append(')');
        return sb6.toString();
    }
}
