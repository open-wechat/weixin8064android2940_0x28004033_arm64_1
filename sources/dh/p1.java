package dh;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.util.NoSuchElementException;

/* loaded from: classes11.dex */
public final class p1 {

    /* renamed from: a, reason: collision with root package name */
    public final byte[] f211421a;

    /* renamed from: b, reason: collision with root package name */
    public final String f211422b;

    /* renamed from: c, reason: collision with root package name */
    public RandomAccessFile f211423c;

    /* renamed from: e, reason: collision with root package name */
    public int f211425e;

    /* renamed from: f, reason: collision with root package name */
    public char f211426f;

    /* renamed from: g, reason: collision with root package name */
    public char f211427g;

    /* renamed from: d, reason: collision with root package name */
    public int f211424d = -1;

    /* renamed from: h, reason: collision with root package name */
    public boolean f211428h = true;

    /* renamed from: i, reason: collision with root package name */
    public boolean f211429i = false;

    public p1(String str, byte[] bArr) {
        this.f211422b = str;
        this.f211421a = bArr;
    }

    public void a() {
        RandomAccessFile randomAccessFile = this.f211423c;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.close();
            } catch (IOException unused) {
            } catch (Throwable th6) {
                this.f211423c = null;
                throw th6;
            }
            this.f211423c = null;
        }
    }

    public boolean b() {
        RandomAccessFile randomAccessFile;
        if (this.f211428h && (randomAccessFile = this.f211423c) != null) {
            int i16 = this.f211424d;
            int i17 = this.f211425e;
            if (i16 <= i17 - 1) {
                if (i16 < i17 - 1) {
                    return true;
                }
                try {
                    this.f211425e = randomAccessFile.read(this.f211421a);
                    this.f211424d = -1;
                } catch (IOException unused) {
                    this.f211428h = false;
                    a();
                }
                return b();
            }
        }
        return false;
    }

    public final void c() {
        if (!b()) {
            throw new NoSuchElementException();
        }
        int i16 = this.f211424d + 1;
        this.f211424d = i16;
        this.f211427g = this.f211426f;
        this.f211426f = (char) this.f211421a[i16];
        this.f211429i = false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x003d, code lost:
    
        if (r0 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x003f, code lost:
    
        r4.flip();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004a, code lost:
    
        throw new dh.o1("Couldn't read string because file ended!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.CharBuffer d(char r3, java.nio.CharBuffer r4) {
        /*
            r2 = this;
            r4.clear()
            r0 = 1
        L4:
            boolean r1 = r2.b()
            if (r1 == 0) goto L3d
            r2.c()
            char r1 = r2.f211426f
            if (r3 == r1) goto L2f
            boolean r0 = r4.hasRemaining()
            if (r0 != 0) goto L28
            int r0 = r4.capacity()
            int r0 = r0 * 2
            java.nio.CharBuffer r0 = java.nio.CharBuffer.allocate(r0)
            r4.flip()
            r0.put(r4)
            r4 = r0
        L28:
            char r0 = r2.f211426f
            r4.put(r0)
            r0 = 0
            goto L4
        L2f:
            if (r0 != 0) goto L35
            r2.g()
            goto L3d
        L35:
            dh.o1 r3 = new dh.o1
            java.lang.String r4 = "Couldn't read string!"
            r3.<init>(r4)
            throw r3
        L3d:
            if (r0 != 0) goto L43
            r4.flip()
            return r4
        L43:
            dh.o1 r3 = new dh.o1
            java.lang.String r4 = "Couldn't read string because file ended!"
            r3.<init>(r4)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.p1.d(char, java.nio.CharBuffer):java.nio.CharBuffer");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0041, code lost:
    
        if (r0 != false) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0043, code lost:
    
        r3.flip();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0046, code lost:
    
        return r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x004e, code lost:
    
        throw new dh.o1("Couldn't read string because file ended!");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.nio.CharBuffer e(java.nio.CharBuffer r3) {
        /*
            r2 = this;
            r3.clear()
            r0 = 1
        L4:
            boolean r1 = r2.b()
            if (r1 == 0) goto L41
            r2.c()
            char r1 = r2.f211426f
            boolean r1 = java.lang.Character.isWhitespace(r1)
            if (r1 != 0) goto L33
            boolean r0 = r3.hasRemaining()
            if (r0 != 0) goto L2c
            int r0 = r3.capacity()
            int r0 = r0 * 2
            java.nio.CharBuffer r0 = java.nio.CharBuffer.allocate(r0)
            r3.flip()
            r0.put(r3)
            r3 = r0
        L2c:
            char r0 = r2.f211426f
            r3.put(r0)
            r0 = 0
            goto L4
        L33:
            if (r0 != 0) goto L39
            r2.g()
            goto L41
        L39:
            dh.o1 r3 = new dh.o1
            java.lang.String r0 = "Couldn't read string!"
            r3.<init>(r0)
            throw r3
        L41:
            if (r0 != 0) goto L47
            r3.flip()
            return r3
        L47:
            dh.o1 r3 = new dh.o1
            java.lang.String r0 = "Couldn't read string because file ended!"
            r3.<init>(r0)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dh.p1.e(java.nio.CharBuffer):java.nio.CharBuffer");
    }

    public p1 f() throws s1, IOException {
        this.f211428h = true;
        RandomAccessFile randomAccessFile = this.f211423c;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.seek(0L);
            } catch (IOException unused) {
                a();
            }
        }
        if (this.f211423c == null) {
            try {
                this.f211423c = new RandomAccessFile(this.f211422b, "r");
            } catch (IOException e16) {
                this.f211428h = false;
                a();
                throw new s1("RAF err: " + e16.getMessage());
            }
        }
        if (this.f211428h) {
            this.f211424d = -1;
            this.f211425e = 0;
            this.f211426f = (char) 0;
            this.f211427g = (char) 0;
            this.f211429i = false;
        }
        return this;
    }

    public void finalize() {
        a();
    }

    public final void g() {
        if (this.f211429i) {
            throw new o1("Can only rewind one step!");
        }
        this.f211424d--;
        this.f211426f = this.f211427g;
        this.f211429i = true;
    }
}
