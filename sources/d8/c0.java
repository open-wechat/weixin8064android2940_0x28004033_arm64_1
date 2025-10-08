package d8;

import java.nio.ByteBuffer;

/* loaded from: classes11.dex */
public final class c0 implements f {

    /* renamed from: b, reason: collision with root package name */
    public int f208706b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f208707c = -1;

    /* renamed from: d, reason: collision with root package name */
    public int f208708d = 0;

    /* renamed from: e, reason: collision with root package name */
    public ByteBuffer f208709e;

    /* renamed from: f, reason: collision with root package name */
    public ByteBuffer f208710f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f208711g;

    public c0() {
        ByteBuffer byteBuffer = f.f208750a;
        this.f208709e = byteBuffer;
        this.f208710f = byteBuffer;
    }

    @Override // d8.f
    public boolean a() {
        int i16 = this.f208708d;
        return (i16 == 0 || i16 == 2) ? false : true;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0043  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0081 A[ADDED_TO_REGION, LOOP:2: B:25:0x0081->B:26:0x0083, LOOP_START, PHI: r0
  0x0081: PHI (r0v1 int) = (r0v0 int), (r0v2 int) binds: [B:16:0x0041, B:26:0x0083] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // d8.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.nio.ByteBuffer r8) {
        /*
            r7 = this;
            int r0 = r8.position()
            int r1 = r8.limit()
            int r2 = r1 - r0
            int r3 = r7.f208708d
            r4 = 1073741824(0x40000000, float:2.0)
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 3
            if (r3 == r5) goto L20
            if (r3 == r6) goto L21
            if (r3 != r4) goto L1a
            int r2 = r2 / 2
            goto L23
        L1a:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L20:
            int r2 = r2 / r6
        L21:
            int r2 = r2 * 2
        L23:
            java.nio.ByteBuffer r3 = r7.f208709e
            int r3 = r3.capacity()
            if (r3 >= r2) goto L3a
            java.nio.ByteBuffer r2 = java.nio.ByteBuffer.allocateDirect(r2)
            java.nio.ByteOrder r3 = java.nio.ByteOrder.nativeOrder()
            java.nio.ByteBuffer r2 = r2.order(r3)
            r7.f208709e = r2
            goto L3f
        L3a:
            java.nio.ByteBuffer r2 = r7.f208709e
            r2.clear()
        L3f:
            int r2 = r7.f208708d
            if (r2 == r5) goto L81
            if (r2 == r6) goto L68
            if (r2 != r4) goto L62
        L47:
            if (r0 >= r1) goto L9c
            java.nio.ByteBuffer r2 = r7.f208709e
            int r3 = r0 + 2
            byte r3 = r8.get(r3)
            r2.put(r3)
            java.nio.ByteBuffer r2 = r7.f208709e
            int r3 = r0 + 3
            byte r3 = r8.get(r3)
            r2.put(r3)
            int r0 = r0 + 4
            goto L47
        L62:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            r8.<init>()
            throw r8
        L68:
            if (r0 >= r1) goto L9c
            java.nio.ByteBuffer r2 = r7.f208709e
            r3 = 0
            r2.put(r3)
            java.nio.ByteBuffer r2 = r7.f208709e
            byte r3 = r8.get(r0)
            r3 = r3 & 255(0xff, float:3.57E-43)
            int r3 = r3 + (-128)
            byte r3 = (byte) r3
            r2.put(r3)
            int r0 = r0 + 1
            goto L68
        L81:
            if (r0 >= r1) goto L9c
            java.nio.ByteBuffer r2 = r7.f208709e
            int r3 = r0 + 1
            byte r3 = r8.get(r3)
            r2.put(r3)
            java.nio.ByteBuffer r2 = r7.f208709e
            int r3 = r0 + 2
            byte r3 = r8.get(r3)
            r2.put(r3)
            int r0 = r0 + 3
            goto L81
        L9c:
            int r0 = r8.limit()
            r8.position(r0)
            java.nio.ByteBuffer r8 = r7.f208709e
            r8.flip()
            java.nio.ByteBuffer r8 = r7.f208709e
            r7.f208710f = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: d8.c0.b(java.nio.ByteBuffer):void");
    }

    @Override // d8.f
    public int c() {
        return this.f208707c;
    }

    @Override // d8.f
    public int d() {
        return 2;
    }

    @Override // d8.f
    public void e() {
        this.f208711g = true;
    }

    @Override // d8.f
    public ByteBuffer f() {
        ByteBuffer byteBuffer = this.f208710f;
        this.f208710f = f.f208750a;
        return byteBuffer;
    }

    @Override // d8.f
    public void flush() {
        this.f208710f = f.f208750a;
        this.f208711g = false;
    }

    @Override // d8.f
    public boolean g(int i16, int i17, int i18) throws e {
        if (i18 != 3 && i18 != 2 && i18 != Integer.MIN_VALUE && i18 != 1073741824) {
            throw new e(i16, i17, i18);
        }
        if (this.f208706b == i16 && this.f208707c == i17 && this.f208708d == i18) {
            return false;
        }
        this.f208706b = i16;
        this.f208707c = i17;
        this.f208708d = i18;
        if (i18 != 2) {
            return true;
        }
        this.f208709e = f.f208750a;
        return true;
    }

    @Override // d8.f
    public boolean h() {
        return this.f208711g && this.f208710f == f.f208750a;
    }

    @Override // d8.f
    public void reset() {
        flush();
        this.f208709e = f.f208750a;
        this.f208706b = -1;
        this.f208707c = -1;
        this.f208708d = 0;
    }
}
