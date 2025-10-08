package xo4;

import android.database.MatrixCursor;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public abstract class a {

    /* renamed from: a, reason: collision with root package name */
    public static final String[] f425744a = {"retCode", "url"};

    public static MatrixCursor a(int i16) {
        m2.j("MicroMsg.ExtCommonUtils", "returnMatrix = " + i16, null);
        MatrixCursor matrixCursor = new MatrixCursor(yy1.a.f440518a);
        matrixCursor.addRow(new Object[]{Integer.valueOf(i16)});
        return matrixCursor;
    }

    public static MatrixCursor b(int i16, String str) {
        m2.j("MicroMsg.ExtCommonUtils", "returnMatrix = " + i16, null);
        MatrixCursor matrixCursor = new MatrixCursor(f425744a);
        matrixCursor.addRow(new Object[]{Integer.valueOf(i16), str});
        return matrixCursor;
    }
}
