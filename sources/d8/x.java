package d8;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Arrays;

/* loaded from: classes11.dex */
public final class x implements f {

    /* renamed from: b, reason: collision with root package name */
    public int f208818b;

    /* renamed from: c, reason: collision with root package name */
    public int f208819c;

    /* renamed from: d, reason: collision with root package name */
    public int[] f208820d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f208821e;

    /* renamed from: f, reason: collision with root package name */
    public int[] f208822f;

    /* renamed from: g, reason: collision with root package name */
    public ByteBuffer f208823g;

    /* renamed from: h, reason: collision with root package name */
    public ByteBuffer f208824h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f208825i;

    public x() {
        ByteBuffer byteBuffer = f.f208750a;
        this.f208823g = byteBuffer;
        this.f208824h = byteBuffer;
        this.f208818b = -1;
        this.f208819c = -1;
    }

    @Override // d8.f
    public boolean a() {
        return this.f208821e;
    }

    @Override // d8.f
    public void b(ByteBuffer byteBuffer) {
        int iPosition = byteBuffer.position();
        int iLimit = byteBuffer.limit();
        int length = ((iLimit - iPosition) / (this.f208818b * 2)) * this.f208822f.length * 2;
        if (this.f208823g.capacity() < length) {
            this.f208823g = ByteBuffer.allocateDirect(length).order(ByteOrder.nativeOrder());
        } else {
            this.f208823g.clear();
        }
        while (iPosition < iLimit) {
            for (int i16 : this.f208822f) {
                this.f208823g.putShort(byteBuffer.getShort((i16 * 2) + iPosition));
            }
            iPosition += this.f208818b * 2;
        }
        byteBuffer.position(iLimit);
        this.f208823g.flip();
        this.f208824h = this.f208823g;
    }

    @Override // d8.f
    public int c() {
        int[] iArr = this.f208822f;
        return iArr == null ? this.f208818b : iArr.length;
    }

    @Override // d8.f
    public int d() {
        return 2;
    }

    @Override // d8.f
    public void e() {
        this.f208825i = true;
    }

    @Override // d8.f
    public ByteBuffer f() {
        ByteBuffer byteBuffer = this.f208824h;
        this.f208824h = f.f208750a;
        return byteBuffer;
    }

    @Override // d8.f
    public void flush() {
        this.f208824h = f.f208750a;
        this.f208825i = false;
    }

    @Override // d8.f
    public boolean g(int i16, int i17, int i18) throws e {
        boolean z16 = !Arrays.equals(this.f208820d, this.f208822f);
        int[] iArr = this.f208820d;
        this.f208822f = iArr;
        if (iArr == null) {
            this.f208821e = false;
            return z16;
        }
        if (i18 != 2) {
            throw new e(i16, i17, i18);
        }
        if (!z16 && this.f208819c == i16 && this.f208818b == i17) {
            return false;
        }
        this.f208819c = i16;
        this.f208818b = i17;
        this.f208821e = i17 != iArr.length;
        int i19 = 0;
        while (true) {
            int[] iArr2 = this.f208822f;
            if (i19 >= iArr2.length) {
                return true;
            }
            int i26 = iArr2[i19];
            if (i26 >= i17) {
                throw new e(i16, i17, i18);
            }
            this.f208821e = (i26 != i19) | this.f208821e;
            i19++;
        }
    }

    @Override // d8.f
    public boolean h() {
        return this.f208825i && this.f208824h == f.f208750a;
    }

    @Override // d8.f
    public void reset() {
        flush();
        this.f208823g = f.f208750a;
        this.f208818b = -1;
        this.f208819c = -1;
        this.f208822f = null;
        this.f208821e = false;
    }
}
