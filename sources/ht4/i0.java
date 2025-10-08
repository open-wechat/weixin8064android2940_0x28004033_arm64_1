package ht4;

import android.content.ContentValues;
import android.database.Cursor;

/* loaded from: classes4.dex */
public interface i0 {
    Cursor a(String str, String[] strArr, int i16);

    long b(long j16);

    long c(String str, String str2, ContentValues contentValues);

    void close();

    long d(String str, String str2, ContentValues contentValues);

    int delete(String str, String str2, String[] strArr);

    int e(String str, ContentValues contentValues, String str2, String[] strArr);

    Cursor f(String str, String[] strArr);

    long g(String str, String str2, ContentValues contentValues);

    int h(long j16);

    boolean i(String str, String str2);

    Cursor j(String str, String[] strArr);

    Cursor k(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, int i16);

    Cursor l(String str, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5);

    boolean m();
}
