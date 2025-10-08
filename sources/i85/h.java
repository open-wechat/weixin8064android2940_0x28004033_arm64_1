package i85;

import android.util.SparseArray;
import java.io.Closeable;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;

/* loaded from: classes13.dex */
public final class h implements Closeable {

    /* renamed from: d */
    public final o0 f268397d;

    /* renamed from: e */
    public final ConcurrentLinkedQueue f268398e;

    /* renamed from: f */
    public final ConcurrentLinkedQueue f268399f;

    /* renamed from: g */
    public final SparseArray f268400g;

    public h(o0 coroutineDispatcher) {
        o.g(coroutineDispatcher, "coroutineDispatcher");
        this.f268397d = coroutineDispatcher;
        this.f268398e = new ConcurrentLinkedQueue();
        this.f268399f = new ConcurrentLinkedQueue();
        this.f268400g = new SparseArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof i85.g
            if (r0 == 0) goto L13
            r0 = r12
            i85.g r0 = (i85.g) r0
            int r1 = r0.f268396h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f268396h = r1
            goto L18
        L13:
            i85.g r0 = new i85.g
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f268394f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f268396h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r11 = r0.f268393e
            java.lang.Object r0 = r0.f268392d
            i85.h r0 = (i85.h) r0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L59
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
            android.util.SparseArray r12 = r10.f268400g
            java.lang.Object r12 = r12.get(r11)
            i85.c r12 = (i85.c) r12
            if (r12 != 0) goto L80
            r0.f268392d = r10
            r0.f268393e = r11
            r0.f268396h = r3
            i85.f r12 = new i85.f
            r2 = 0
            r4 = 3
            r12.<init>(r4, r10, r2)
            kotlinx.coroutines.o0 r2 = r10.f268397d
            java.lang.Object r12 = kotlinx.coroutines.l.g(r2, r12, r0)
            if (r12 != r1) goto L58
            return r1
        L58:
            r0 = r10
        L59:
            java.util.List r12 = (java.util.List) r12
            i85.c r1 = new i85.c
            r2 = 0
            java.lang.Object r2 = r12.get(r2)
            r7 = r2
            i85.d r7 = (i85.d) r7
            java.lang.Object r2 = r12.get(r3)
            r8 = r2
            i85.d r8 = (i85.d) r8
            r2 = 2
            java.lang.Object r12 = r12.get(r2)
            r9 = r12
            i85.d r9 = (i85.d) r9
            r4 = r1
            r5 = r0
            r6 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            android.util.SparseArray r12 = r0.f268400g
            r12.put(r11, r1)
            r12 = r1
        L80:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: i85.h.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        n85.c.f309425a.i("MicroMsg.MTR.IGLTextureManager", "close", new Object[0]);
        SparseArray sparseArray = this.f268400g;
        int size = sparseArray.size();
        if (size > 0) {
            int i16 = 0;
            while (true) {
                int i17 = i16 + 1;
                sparseArray.keyAt(i16);
                c cVar = (c) sparseArray.valueAt(i16);
                cVar.f268375d = false;
                d dVar = cVar.f268372a;
                dVar.f268378b = false;
                dVar.f268379c.f268398e.add(dVar.f268377a);
                d dVar2 = cVar.f268373b;
                dVar2.f268378b = false;
                dVar2.f268379c.f268398e.add(dVar2.f268377a);
                d dVar3 = cVar.f268374c;
                dVar3.f268378b = false;
                dVar3.f268379c.f268398e.add(dVar3.f268377a);
                if (i17 >= size) {
                    break;
                } else {
                    i16 = i17;
                }
            }
        }
        Iterator it = this.f268399f.iterator();
        while (it.hasNext()) {
            ((l85.f) it.next()).close();
        }
        this.f268400g.clear();
        this.f268398e.clear();
        this.f268399f.clear();
    }
}
