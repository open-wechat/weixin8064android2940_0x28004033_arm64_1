package xu4;

import com.tencent.wcdb.base.WCDBException;

/* loaded from: classes10.dex */
public abstract /* synthetic */ class u {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f427845a;

    static {
        int[] iArr = new int[WCDBException.Level.values().length];
        f427845a = iArr;
        try {
            iArr[WCDBException.Level.Fatal.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f427845a[WCDBException.Level.Error.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f427845a[WCDBException.Level.Warning.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f427845a[WCDBException.Level.Notice.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
    }
}
