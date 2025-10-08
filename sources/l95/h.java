package l95;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;

/* loaded from: classes13.dex */
public final class h implements Closeable {

    /* renamed from: d */
    public final o0 f296928d;

    /* renamed from: e */
    public final ConcurrentLinkedQueue f296929e;

    /* renamed from: f */
    public final ConcurrentLinkedQueue f296930f;

    /* renamed from: g */
    public final SparseArray f296931g;

    public h(o0 coroutineDispatcher) {
        o.g(coroutineDispatcher, "coroutineDispatcher");
        this.f296928d = coroutineDispatcher;
        this.f296929e = new ConcurrentLinkedQueue();
        this.f296930f = new ConcurrentLinkedQueue();
        this.f296931g = new SparseArray();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object a(int r11, kotlin.coroutines.Continuation r12) {
        /*
            r10 = this;
            boolean r0 = r12 instanceof l95.g
            if (r0 == 0) goto L13
            r0 = r12
            l95.g r0 = (l95.g) r0
            int r1 = r0.f296927h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f296927h = r1
            goto L18
        L13:
            l95.g r0 = new l95.g
            r0.<init>(r10, r12)
        L18:
            java.lang.Object r12 = r0.f296925f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f296927h
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            int r11 = r0.f296924e
            java.lang.Object r0 = r0.f296923d
            l95.h r0 = (l95.h) r0
            kotlin.ResultKt.throwOnFailure(r12)
            goto L59
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            kotlin.ResultKt.throwOnFailure(r12)
            android.util.SparseArray r12 = r10.f296931g
            java.lang.Object r12 = r12.get(r11)
            l95.c r12 = (l95.c) r12
            if (r12 != 0) goto L80
            r0.f296923d = r10
            r0.f296924e = r11
            r0.f296927h = r3
            l95.f r12 = new l95.f
            r2 = 0
            r4 = 3
            r12.<init>(r4, r10, r2)
            kotlinx.coroutines.o0 r2 = r10.f296928d
            java.lang.Object r12 = kotlinx.coroutines.l.g(r2, r12, r0)
            if (r12 != r1) goto L58
            return r1
        L58:
            r0 = r10
        L59:
            java.util.List r12 = (java.util.List) r12
            l95.c r1 = new l95.c
            r2 = 0
            java.lang.Object r2 = r12.get(r2)
            r7 = r2
            l95.d r7 = (l95.d) r7
            java.lang.Object r2 = r12.get(r3)
            r8 = r2
            l95.d r8 = (l95.d) r8
            r2 = 2
            java.lang.Object r12 = r12.get(r2)
            r9 = r12
            l95.d r9 = (l95.d) r9
            r4 = r1
            r5 = r0
            r6 = r11
            r4.<init>(r5, r6, r7, r8, r9)
            android.util.SparseArray r12 = r0.f296931g
            r12.put(r11, r1)
            r12 = r1
        L80:
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: l95.h.a(int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.IGLTextureManager", "close", null);
        SparseArray sparseArray = this.f296931g;
        int size = sparseArray.size();
        for (int i16 = 0; i16 < size; i16++) {
            sparseArray.keyAt(i16);
            c cVar = (c) sparseArray.valueAt(i16);
            cVar.f296906d = false;
            d dVar = cVar.f296903a;
            dVar.f296909b = false;
            dVar.f296910c.f296929e.add(dVar.f296908a);
            d dVar2 = cVar.f296904b;
            dVar2.f296909b = false;
            dVar2.f296910c.f296929e.add(dVar2.f296908a);
            d dVar3 = cVar.f296905c;
            dVar3.f296909b = false;
            dVar3.f296910c.f296929e.add(dVar3.f296908a);
        }
        Iterator it = this.f296930f.iterator();
        while (it.hasNext()) {
            ((m95.a) ((m95.f) it.next())).close();
        }
        this.f296931g.clear();
        this.f296929e.clear();
        this.f296930f.clear();
    }
}
