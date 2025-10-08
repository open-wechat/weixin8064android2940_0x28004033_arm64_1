package ke5;

import java.io.EOFException;

/* loaded from: classes15.dex */
public final class g extends a {

    /* renamed from: c, reason: collision with root package name */
    public final short[] f288988c;

    public g(short[] sArr) {
        if (sArr == null) {
            throw new NullPointerException("array == null");
        }
        this.f288988c = sArr;
    }

    public int b() throws EOFException {
        try {
            short[] sArr = this.f288988c;
            int i16 = this.f288961b;
            short s16 = sArr[i16];
            this.f288961b = i16 + 1;
            return s16 & 65535;
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new EOFException();
        }
    }

    public int c() {
        return b() | (b() << 16);
    }

    public long d() {
        return b() | (b() << 16) | (b() << 32) | (b() << 48);
    }
}
