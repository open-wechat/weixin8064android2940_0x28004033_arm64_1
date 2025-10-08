package bm5;

import java.io.Closeable;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final class i implements Closeable {

    /* renamed from: d, reason: collision with root package name */
    public k f17053d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f17054e;

    /* renamed from: f, reason: collision with root package name */
    public c0 f17055f;

    /* renamed from: h, reason: collision with root package name */
    public byte[] f17057h;

    /* renamed from: g, reason: collision with root package name */
    public long f17056g = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f17058i = -1;

    /* renamed from: m, reason: collision with root package name */
    public int f17059m = -1;

    public final int a(long j16) {
        c0 c0Var;
        k kVar = this.f17053d;
        if (kVar == null) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        if (j16 >= -1) {
            long j17 = kVar.f17066e;
            if (j16 <= j17) {
                if (j16 == -1 || j16 == j17) {
                    this.f17055f = null;
                    this.f17056g = j16;
                    this.f17057h = null;
                    this.f17058i = -1;
                    this.f17059m = -1;
                    return -1;
                }
                c0 c0Var2 = kVar.f17065d;
                c0 c0Var3 = this.f17055f;
                long j18 = 0;
                if (c0Var3 != null) {
                    long j19 = this.f17056g;
                    int i16 = this.f17058i;
                    kotlin.jvm.internal.o.d(c0Var3);
                    long j26 = j19 - (i16 - c0Var3.f17030b);
                    if (j26 > j16) {
                        c0Var = c0Var2;
                        c0Var2 = this.f17055f;
                        j17 = j26;
                    } else {
                        c0Var = this.f17055f;
                        j18 = j26;
                    }
                } else {
                    c0Var = c0Var2;
                }
                if (j17 - j16 > j16 - j18) {
                    while (true) {
                        kotlin.jvm.internal.o.d(c0Var);
                        int i17 = c0Var.f17031c;
                        int i18 = c0Var.f17030b;
                        if (j16 < (i17 - i18) + j18) {
                            break;
                        }
                        j18 += i17 - i18;
                        c0Var = c0Var.f17034f;
                    }
                } else {
                    while (j17 > j16) {
                        kotlin.jvm.internal.o.d(c0Var2);
                        c0Var2 = c0Var2.f17035g;
                        kotlin.jvm.internal.o.d(c0Var2);
                        j17 -= c0Var2.f17031c - c0Var2.f17030b;
                    }
                    c0Var = c0Var2;
                    j18 = j17;
                }
                if (this.f17054e) {
                    kotlin.jvm.internal.o.d(c0Var);
                    if (c0Var.f17032d) {
                        byte[] bArr = c0Var.f17029a;
                        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                        kotlin.jvm.internal.o.f(bArrCopyOf, "java.util.Arrays.copyOf(this, size)");
                        c0 c0Var4 = new c0(bArrCopyOf, c0Var.f17030b, c0Var.f17031c, false, true);
                        if (kVar.f17065d == c0Var) {
                            kVar.f17065d = c0Var4;
                        }
                        c0Var.b(c0Var4);
                        c0 c0Var5 = c0Var4.f17035g;
                        kotlin.jvm.internal.o.d(c0Var5);
                        c0Var5.a();
                        c0Var = c0Var4;
                    }
                }
                this.f17055f = c0Var;
                this.f17056g = j16;
                kotlin.jvm.internal.o.d(c0Var);
                this.f17057h = c0Var.f17029a;
                int i19 = c0Var.f17030b + ((int) (j16 - j18));
                this.f17058i = i19;
                int i26 = c0Var.f17031c;
                this.f17059m = i26;
                return i26 - i19;
            }
        }
        throw new ArrayIndexOutOfBoundsException("offset=" + j16 + " > size=" + kVar.f17066e);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (!(this.f17053d != null)) {
            throw new IllegalStateException("not attached to a buffer".toString());
        }
        this.f17053d = null;
        this.f17055f = null;
        this.f17056g = -1L;
        this.f17057h = null;
        this.f17058i = -1;
        this.f17059m = -1;
    }
}
