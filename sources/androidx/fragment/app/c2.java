package androidx.fragment.app;

/* loaded from: classes8.dex */
public abstract /* synthetic */ class c2 {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f6946a;

    static {
        int[] iArr = new int[androidx.lifecycle.n.values().length];
        f6946a = iArr;
        try {
            iArr[androidx.lifecycle.n.RESUMED.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f6946a[androidx.lifecycle.n.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f6946a[androidx.lifecycle.n.CREATED.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f6946a[androidx.lifecycle.n.INITIALIZED.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
