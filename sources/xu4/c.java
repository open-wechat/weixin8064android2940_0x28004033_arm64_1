package xu4;

import com.tencent.wcdb.winq.ColumnType;

/* loaded from: classes10.dex */
public abstract /* synthetic */ class c {

    /* renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int[] f427791a;

    static {
        int[] iArr = new int[ColumnType.values().length];
        f427791a = iArr;
        try {
            iArr[ColumnType.Null.ordinal()] = 1;
        } catch (NoSuchFieldError unused) {
        }
        try {
            f427791a[ColumnType.Integer.ordinal()] = 2;
        } catch (NoSuchFieldError unused2) {
        }
        try {
            f427791a[ColumnType.Float.ordinal()] = 3;
        } catch (NoSuchFieldError unused3) {
        }
        try {
            f427791a[ColumnType.Text.ordinal()] = 4;
        } catch (NoSuchFieldError unused4) {
        }
        try {
            f427791a[ColumnType.BLOB.ordinal()] = 5;
        } catch (NoSuchFieldError unused5) {
        }
    }
}
