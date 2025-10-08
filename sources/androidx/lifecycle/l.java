package androidx.lifecycle;

/* loaded from: classes11.dex */
public abstract /* synthetic */ class l {

    /* renamed from: a */
    public static final /* synthetic */ int[] f7309a;

    /* renamed from: b */
    public static final /* synthetic */ int[] f7310b;

    static {
        int[] iArr = new int[m.values().length];
        f7310b = iArr;
        try {
            iArr[m.ON_CREATE.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f7310b[m.ON_STOP.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f7310b[m.ON_START.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f7310b[m.ON_PAUSE.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f7310b[m.ON_RESUME.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
        try {
            f7310b[m.ON_DESTROY.ordinal()] = 6;
        } catch (NoSuchFieldError unused6) {
        }
        try {
            f7310b[m.ON_ANY.ordinal()] = 7;
        } catch (NoSuchFieldError unused7) {
        }
        int[] iArr2 = new int[n.values().length];
        f7309a = iArr2;
        try {
            iArr2[n.CREATED.ordinal()] = 1;
        } catch (NoSuchFieldError unused8) {
        }
        try {
            f7309a[n.STARTED.ordinal()] = 2;
        } catch (NoSuchFieldError unused9) {
        }
        try {
            f7309a[n.RESUMED.ordinal()] = 3;
        } catch (NoSuchFieldError unused10) {
        }
        try {
            f7309a[n.DESTROYED.ordinal()] = 4;
        } catch (NoSuchFieldError unused11) {
        }
        try {
            f7309a[n.INITIALIZED.ordinal()] = 5;
        } catch (NoSuchFieldError unused12) {
        }
    }
}
