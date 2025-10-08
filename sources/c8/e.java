package c8;

/* loaded from: classes15.dex */
public final class e extends Exception {

    /* renamed from: d, reason: collision with root package name */
    public final int f20498d;

    public e(int i16, String str, Throwable th6, int i17) {
        super(str, th6);
        this.f20498d = i16;
    }

    public static e a(Exception exc, int i16) {
        return new e(1, null, exc, i16);
    }
}
