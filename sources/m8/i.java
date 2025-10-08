package m8;

import java.util.Arrays;

/* loaded from: classes15.dex */
public final class i {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f303149e = {0, 0, 1};

    /* renamed from: a, reason: collision with root package name */
    public boolean f303150a;

    /* renamed from: b, reason: collision with root package name */
    public int f303151b;

    /* renamed from: c, reason: collision with root package name */
    public int f303152c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f303153d;

    public i(int i16) {
        this.f303153d = new byte[i16];
    }

    public void a(byte[] bArr, int i16, int i17) {
        if (this.f303150a) {
            int i18 = i17 - i16;
            byte[] bArr2 = this.f303153d;
            int length = bArr2.length;
            int i19 = this.f303151b;
            if (length < i19 + i18) {
                this.f303153d = Arrays.copyOf(bArr2, (i19 + i18) * 2);
            }
            System.arraycopy(bArr, i16, this.f303153d, this.f303151b, i18);
            this.f303151b += i18;
        }
    }
}
