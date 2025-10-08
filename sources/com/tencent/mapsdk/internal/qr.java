package com.tencent.mapsdk.internal;

/* loaded from: classes11.dex */
public final class qr {

    /* renamed from: a, reason: collision with root package name */
    public final String f32460a;

    /* renamed from: b, reason: collision with root package name */
    public final String f32461b;

    /* renamed from: c, reason: collision with root package name */
    public final int f32462c;

    /* renamed from: d, reason: collision with root package name */
    public final String[] f32463d;

    public qr(String str, String str2, String[] strArr, int i16) {
        String[] strArr2;
        this.f32460a = str;
        this.f32461b = str2;
        if (strArr == null) {
            strArr2 = null;
        } else {
            int length = strArr.length;
            String[] strArr3 = new String[length];
            System.arraycopy(strArr, 0, strArr3, 0, length);
            strArr2 = strArr3;
        }
        this.f32463d = strArr2;
        this.f32462c = i16;
    }

    private static String[] a(String[] strArr) {
        if (strArr == null) {
            return null;
        }
        int length = strArr.length;
        String[] strArr2 = new String[length];
        System.arraycopy(strArr, 0, strArr2, 0, length);
        return strArr2;
    }
}
