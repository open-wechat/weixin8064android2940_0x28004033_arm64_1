package m8;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final int f303261a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f303262b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f303263c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f303264d;

    /* renamed from: e, reason: collision with root package name */
    public int f303265e;

    public s(int i16, int i17) {
        this.f303261a = i16;
        byte[] bArr = new byte[i17 + 3];
        this.f303264d = bArr;
        bArr[2] = 1;
    }

    public void a(byte[] bArr, int i16, int i17) {
        if (this.f303262b) {
            int i18 = i17 - i16;
            byte[] bArr2 = this.f303264d;
            int length = bArr2.length;
            int i19 = this.f303265e;
            if (length < i19 + i18) {
                this.f303264d = Arrays.copyOf(bArr2, (i19 + i18) * 2);
            }
            System.arraycopy(bArr, i16, this.f303264d, this.f303265e, i18);
            this.f303265e += i18;
        }
    }

    public boolean b(int i16) {
        if (!this.f303262b) {
            return false;
        }
        this.f303265e -= i16;
        this.f303262b = false;
        this.f303263c = true;
        return true;
    }

    public void c() {
        this.f303262b = false;
        this.f303263c = false;
    }

    public void d(int i16) {
        j9.a.d(!this.f303262b);
        boolean z16 = i16 == this.f303261a;
        this.f303262b = z16;
        if (z16) {
            this.f303265e = 3;
            this.f303263c = false;
        }
    }
}
