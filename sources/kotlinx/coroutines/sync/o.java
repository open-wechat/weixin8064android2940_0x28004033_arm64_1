package kotlinx.coroutines.sync;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* loaded from: classes12.dex */
public final class o implements m {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293309c = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "head");

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f293310d = AtomicLongFieldUpdater.newUpdater(o.class, "deqIdx");

    /* renamed from: e, reason: collision with root package name */
    public static final /* synthetic */ AtomicReferenceFieldUpdater f293311e = AtomicReferenceFieldUpdater.newUpdater(o.class, Object.class, "tail");

    /* renamed from: f, reason: collision with root package name */
    public static final /* synthetic */ AtomicLongFieldUpdater f293312f = AtomicLongFieldUpdater.newUpdater(o.class, "enqIdx");

    /* renamed from: g, reason: collision with root package name */
    public static final /* synthetic */ AtomicIntegerFieldUpdater f293313g = AtomicIntegerFieldUpdater.newUpdater(o.class, "_availablePermits");
    volatile /* synthetic */ int _availablePermits;

    /* renamed from: a, reason: collision with root package name */
    public final int f293314a;

    /* renamed from: b, reason: collision with root package name */
    public final di5.l f293315b;
    private volatile /* synthetic */ long deqIdx = 0;
    private volatile /* synthetic */ long enqIdx = 0;
    private volatile /* synthetic */ Object head;
    private volatile /* synthetic */ Object tail;

    public o(int i16, int i17) {
        this.f293314a = i16;
        if (!(i16 > 0)) {
            throw new IllegalArgumentException(("Semaphore should have at least 1 permit, but had " + i16).toString());
        }
        if (!(i17 >= 0 && i17 <= i16)) {
            throw new IllegalArgumentException(("The number of acquired permits should be in 0.." + i16).toString());
        }
        q qVar = new q(0L, null, 2);
        this.head = qVar;
        this.tail = qVar;
        this._availablePermits = i16 - i17;
        this.f293315b = new n(this);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x0077, code lost:
    
        r9 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00db A[EDGE_INSN: B:89:0x00db->B:67:0x00db BREAK  A[LOOP:0: B:6:0x0015->B:91:?], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v0, types: [kotlinx.coroutines.internal.l0] */
    /* JADX WARN: Type inference failed for: r9v4, types: [kotlinx.coroutines.internal.i0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(kotlin.coroutines.Continuation r17) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.o.a(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x007c, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [kotlinx.coroutines.internal.l0] */
    /* JADX WARN: Type inference failed for: r8v4, types: [kotlinx.coroutines.internal.i0] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b() {
        /*
            Method dump skipped, instructions count: 320
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.sync.o.b():void");
    }
}
