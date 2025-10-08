package rj;

import io.flutter.embedding.android.KeyboardMap;

/* loaded from: classes6.dex */
public class v extends Number {

    /* renamed from: d, reason: collision with root package name */
    public final int f346451d;

    public v(int i16) {
        this.f346451d = 0;
        this.f346451d = i16;
    }

    public static String a(int i16) {
        return new v(i16).toString();
    }

    public static int b(String str) {
        try {
            return new v(Long.valueOf(str).longValue()).f346451d;
        } catch (Exception unused) {
            return 0;
        }
    }

    @Override // java.lang.Number
    public double doubleValue() {
        return (this.f346451d | 0) + 0.0d;
    }

    @Override // java.lang.Number
    public float floatValue() {
        return (float) ((this.f346451d | 0) + 0.0d);
    }

    @Override // java.lang.Number
    public int intValue() {
        return this.f346451d;
    }

    @Override // java.lang.Number
    public long longValue() {
        return this.f346451d & KeyboardMap.kValueMask;
    }

    public String toString() {
        return "" + (this.f346451d & KeyboardMap.kValueMask);
    }

    public v(long j16) {
        this.f346451d = 0;
        this.f346451d = (int) (j16 & (-1));
    }
}
