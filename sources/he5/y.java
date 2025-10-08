package he5;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes15.dex */
public final class y {

    /* renamed from: e, reason: collision with root package name */
    public static final short[] f261054e = new short[0];

    /* renamed from: a, reason: collision with root package name */
    public final o0 f261055a;

    /* renamed from: b, reason: collision with root package name */
    public final v f261056b;

    /* renamed from: c, reason: collision with root package name */
    public ByteBuffer f261057c;

    /* renamed from: d, reason: collision with root package name */
    public byte[] f261058d;

    public y(int i16) {
        o0 o0Var = new o0();
        this.f261055a = o0Var;
        this.f261056b = new v(this, null);
        new w(this, null);
        new x(this, null);
        new t(this, null);
        new q(this, null);
        new s(this, null);
        new o(this, null);
        new r(this, null);
        new p(this, null);
        this.f261058d = null;
        ByteBuffer byteBufferWrap = ByteBuffer.wrap(new byte[i16]);
        this.f261057c = byteBufferWrap;
        byteBufferWrap.order(ByteOrder.LITTLE_ENDIAN);
        o0Var.f261041y = i16;
    }

    public static void a(int i16, int i17) {
        if (i16 < 0 || i16 >= i17) {
            throw new IndexOutOfBoundsException("index:" + i16 + ", length=" + i17);
        }
    }

    public byte[] b(boolean z16) throws NoSuchAlgorithmException {
        byte[] bArr = this.f261058d;
        if (bArr != null && !z16) {
            return bArr;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            byte[] bArr2 = new byte[8192];
            ByteBuffer byteBufferDuplicate = this.f261057c.duplicate();
            byteBufferDuplicate.limit(byteBufferDuplicate.capacity());
            byteBufferDuplicate.position(32);
            while (byteBufferDuplicate.hasRemaining()) {
                int iMin = Math.min(8192, byteBufferDuplicate.remaining());
                byteBufferDuplicate.get(bArr2, 0, iMin);
                messageDigest.update(bArr2, 0, iMin);
            }
            byte[] bArrDigest = messageDigest.digest();
            this.f261058d = bArrDigest;
            return bArrDigest;
        } catch (NoSuchAlgorithmException unused) {
            throw new AssertionError();
        }
    }

    public u c(int i16) {
        if (i16 < 0 || i16 >= this.f261057c.capacity()) {
            throw new IllegalArgumentException("position=" + i16 + " length=" + this.f261057c.capacity());
        }
        ByteBuffer byteBufferDuplicate = this.f261057c.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferDuplicate.position(i16);
        byteBufferDuplicate.limit(this.f261057c.capacity());
        return new u(this, "temp-section", byteBufferDuplicate, null);
    }

    public u d(n0 n0Var) {
        int i16 = n0Var.f261014g;
        if (i16 < 0 || i16 >= this.f261057c.capacity()) {
            throw new IllegalArgumentException("position=" + i16 + " length=" + this.f261057c.capacity());
        }
        ByteBuffer byteBufferDuplicate = this.f261057c.duplicate();
        byteBufferDuplicate.order(ByteOrder.LITTLE_ENDIAN);
        byteBufferDuplicate.position(i16);
        byteBufferDuplicate.limit(i16 + n0Var.f261015h);
        return new u(this, "section", byteBufferDuplicate, null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:55:0x01ce, code lost:
    
        throw new he5.z("Unexpected map value for 0x" + java.lang.Integer.toHexString(r9));
     */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public y(java.io.InputStream r15) {
        /*
            Method dump skipped, instructions count: 638
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: he5.y.<init>(java.io.InputStream):void");
    }
}
