package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public final class y {

    /* renamed from: e */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293184e;

    /* renamed from: f */
    public static final /* synthetic */ AtomicLongFieldUpdater f293185f;

    /* renamed from: g */
    public static final l0 f293186g;
    private volatile /* synthetic */ Object _next = null;
    private volatile /* synthetic */ long _state = 0;

    /* renamed from: a */
    public final int f293187a;

    /* renamed from: b */
    public final boolean f293188b;

    /* renamed from: c */
    public final int f293189c;

    /* renamed from: d */
    public final /* synthetic */ AtomicReferenceArray f293190d;

    static {
        new w(null);
        f293186g = new l0("REMOVE_FROZEN");
        f293184e = AtomicReferenceFieldUpdater.newUpdater(y.class, Object.class, "_next");
        f293185f = AtomicLongFieldUpdater.newUpdater(y.class, "_state");
    }

    public y(int i16, boolean z16) {
        this.f293187a = i16;
        this.f293188b = z16;
        int i17 = i16 - 1;
        this.f293189c = i17;
        this.f293190d = new AtomicReferenceArray(i16);
        if (!(i17 <= 1073741823)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        if (!((i16 & i17) == 0)) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x004e, code lost:
    
        return 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int a(java.lang.Object r15) {
        /*
            r14 = this;
        L0:
            long r2 = r14._state
            r0 = 3458764513820540928(0x3000000000000000, double:1.727233711018889E-77)
            long r0 = r0 & r2
            r6 = 0
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            r1 = 1
            if (r0 == 0) goto L15
            r4 = 2305843009213693952(0x2000000000000000, double:1.4916681462400413E-154)
            long r2 = r2 & r4
            int r15 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r15 == 0) goto L14
            r1 = 2
        L14:
            return r1
        L15:
            r4 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r4 = r4 & r2
            r8 = 0
            long r4 = r4 >> r8
            int r0 = (int) r4
            r4 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r4 = r4 & r2
            r9 = 30
            long r4 = r4 >> r9
            int r10 = (int) r4
            int r11 = r14.f293189c
            int r4 = r10 + 2
            r4 = r4 & r11
            r5 = r0 & r11
            if (r4 != r5) goto L30
            return r1
        L30:
            boolean r4 = r14.f293188b
            r5 = 1073741823(0x3fffffff, float:1.9999999)
            if (r4 != 0) goto L4f
            java.util.concurrent.atomic.AtomicReferenceArray r4 = r14.f293190d
            r12 = r10 & r11
            java.lang.Object r4 = r4.get(r12)
            if (r4 == 0) goto L4f
            int r2 = r14.f293187a
            r3 = 1024(0x400, float:1.435E-42)
            if (r2 < r3) goto L4e
            int r10 = r10 - r0
            r0 = r10 & r5
            int r2 = r2 >> 1
            if (r0 <= r2) goto L0
        L4e:
            return r1
        L4f:
            int r0 = r10 + 1
            r0 = r0 & r5
            java.util.concurrent.atomic.AtomicLongFieldUpdater r1 = kotlinx.coroutines.internal.y.f293185f
            r4 = -1152921503533105153(0xf00000003fffffff, double:-3.1050369248997324E231)
            long r4 = r4 & r2
            long r12 = (long) r0
            long r12 = r12 << r9
            long r4 = r4 | r12
            r0 = r1
            r1 = r14
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L0
            java.util.concurrent.atomic.AtomicReferenceArray r0 = r14.f293190d
            r1 = r10 & r11
            r0.set(r1, r15)
            r0 = r14
        L6d:
            long r1 = r0._state
            r3 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r1 = r1 & r3
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 == 0) goto L94
            kotlinx.coroutines.internal.y r0 = r0.e()
            java.util.concurrent.atomic.AtomicReferenceArray r1 = r0.f293190d
            int r2 = r0.f293189c
            r2 = r2 & r10
            java.lang.Object r3 = r1.get(r2)
            boolean r4 = r3 instanceof kotlinx.coroutines.internal.x
            if (r4 == 0) goto L91
            kotlinx.coroutines.internal.x r3 = (kotlinx.coroutines.internal.x) r3
            int r3 = r3.f293183a
            if (r3 != r10) goto L91
            r1.set(r2, r15)
            goto L92
        L91:
            r0 = 0
        L92:
            if (r0 != 0) goto L6d
        L94:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.y.a(java.lang.Object):int");
    }

    public final boolean b() {
        long j16;
        do {
            j16 = this._state;
            if ((j16 & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j16) != 0) {
                return false;
            }
        } while (!f293185f.compareAndSet(this, j16, j16 | 2305843009213693952L));
        return true;
    }

    public final int c() {
        long j16 = this._state;
        return (((int) ((j16 & 1152921503533105152L) >> 30)) - ((int) ((1073741823 & j16) >> 0))) & 1073741823;
    }

    public final boolean d() {
        long j16 = this._state;
        return ((int) ((1073741823 & j16) >> 0)) == ((int) ((j16 & 1152921503533105152L) >> 30));
    }

    public final y e() {
        long j16;
        while (true) {
            j16 = this._state;
            if ((j16 & 1152921504606846976L) != 0) {
                break;
            }
            long j17 = j16 | 1152921504606846976L;
            if (f293185f.compareAndSet(this, j16, j17)) {
                j16 = j17;
                break;
            }
        }
        while (true) {
            y yVar = (y) this._next;
            if (yVar != null) {
                return yVar;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f293184e;
            y yVar2 = new y(this.f293187a * 2, this.f293188b);
            int i16 = (int) ((1073741823 & j16) >> 0);
            int i17 = (int) ((1152921503533105152L & j16) >> 30);
            while (true) {
                int i18 = this.f293189c;
                int i19 = i16 & i18;
                if (i19 == (i18 & i17)) {
                    break;
                }
                Object xVar = this.f293190d.get(i19);
                if (xVar == null) {
                    xVar = new x(i16);
                }
                yVar2.f293190d.set(yVar2.f293189c & i16, xVar);
                i16++;
            }
            yVar2._state = (-1152921504606846977L) & j16;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, yVar2) && atomicReferenceFieldUpdater.get(this) == null) {
            }
        }
    }

    public final Object f() {
        while (true) {
            long j16 = this._state;
            if ((j16 & 1152921504606846976L) != 0) {
                return f293186g;
            }
            int i16 = (int) ((j16 & 1073741823) >> 0);
            int i17 = this.f293189c;
            int i18 = ((int) ((1152921503533105152L & j16) >> 30)) & i17;
            int i19 = i17 & i16;
            if (i18 == i19) {
                return null;
            }
            Object obj = this.f293190d.get(i19);
            if (obj == null) {
                if (this.f293188b) {
                    return null;
                }
            } else {
                if (obj instanceof x) {
                    return null;
                }
                long j17 = ((i16 + 1) & 1073741823) << 0;
                if (f293185f.compareAndSet(this, j16, (j16 & (-1073741824)) | j17)) {
                    this.f293190d.set(this.f293189c & i16, null);
                    return obj;
                }
                if (this.f293188b) {
                    y yVarE = this;
                    while (true) {
                        long j18 = yVarE._state;
                        int i26 = (int) ((j18 & 1073741823) >> 0);
                        if ((j18 & 1152921504606846976L) != 0) {
                            yVarE = yVarE.e();
                        } else {
                            if (f293185f.compareAndSet(yVarE, j18, (j18 & (-1073741824)) | j17)) {
                                yVarE.f293190d.set(yVarE.f293189c & i26, null);
                                yVarE = null;
                            } else {
                                continue;
                            }
                        }
                        if (yVarE == null) {
                            return obj;
                        }
                    }
                }
            }
        }
    }
}
