package f83;

import a83.l;
import a83.m;
import android.util.ArrayMap;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.Closeable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentLinkedQueue;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.o0;

/* loaded from: classes13.dex */
public final class j implements Closeable {

    /* renamed from: d */
    public final o0 f227365d;

    /* renamed from: e */
    public final ConcurrentLinkedQueue f227366e;

    /* renamed from: f */
    public final ConcurrentLinkedQueue f227367f;

    /* renamed from: g */
    public final ArrayMap f227368g;

    /* renamed from: h */
    public c f227369h;

    /* renamed from: i */
    public f f227370i;

    public j(o0 coroutineDispatcher) {
        o.g(coroutineDispatcher, "coroutineDispatcher");
        this.f227365d = coroutineDispatcher;
        this.f227366e = new ConcurrentLinkedQueue();
        this.f227367f = new ConcurrentLinkedQueue();
        this.f227368g = new ArrayMap();
    }

    public final Object a(Continuation continuation) {
        l lVar = m.f1590e;
        return kotlinx.coroutines.l.g(this.f227365d.plus(m.f1591f), new g(this, null), continuation);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(java.lang.String r6, boolean r7, kotlin.coroutines.Continuation r8) {
        /*
            r5 = this;
            boolean r0 = r8 instanceof f83.h
            if (r0 == 0) goto L13
            r0 = r8
            f83.h r0 = (f83.h) r0
            int r1 = r0.f227355i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f227355i = r1
            goto L18
        L13:
            f83.h r0 = new f83.h
            r0.<init>(r5, r8)
        L18:
            java.lang.Object r8 = r0.f227353g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f227355i
            r3 = 1
            if (r2 == 0) goto L3b
            if (r2 != r3) goto L33
            java.lang.Object r6 = r0.f227352f
            f83.j r6 = (f83.j) r6
            java.lang.Object r7 = r0.f227351e
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r0 = r0.f227350d
            f83.j r0 = (f83.j) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L66
        L33:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L3b:
            kotlin.ResultKt.throwOnFailure(r8)
            f83.f r8 = r5.f227370i
            r2 = 0
            if (r8 == 0) goto L52
            java.lang.String r4 = r8.f227344a
            boolean r4 = kotlin.jvm.internal.o.b(r4, r6)
            if (r4 == 0) goto L4c
            goto L4d
        L4c:
            r8 = r2
        L4d:
            if (r8 != 0) goto L50
            goto L52
        L50:
            r2 = r8
            goto L6f
        L52:
            if (r7 == 0) goto L6f
            r0.f227350d = r5
            r0.f227351e = r6
            r0.f227352f = r5
            r0.f227355i = r3
            java.lang.Object r8 = r5.a(r0)
            if (r8 != r1) goto L63
            return r1
        L63:
            r0 = r5
            r7 = r6
            r6 = r0
        L66:
            f83.d r8 = (f83.d) r8
            f83.f r2 = new f83.f
            r2.<init>(r6, r7, r8)
            r0.f227370i = r2
        L6f:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: f83.j.b(java.lang.String, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0019  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00de A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00df  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 245
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: f83.j.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m2.j("MicroMsg.MTR.GLTextureManager", "close", null);
        f fVar = this.f227370i;
        if (fVar != null) {
            fVar.f227345b.a();
        }
        for (Map.Entry entry : this.f227368g.entrySet()) {
            o.d(entry);
            e eVar = (e) entry.getValue();
            eVar.f227341d = false;
            eVar.f227338a.a();
            eVar.f227339b.a();
            eVar.f227340c.a();
        }
        Iterator it = this.f227367f.iterator();
        while (it.hasNext()) {
            ((lm0.c) it.next()).close();
        }
        this.f227368g.clear();
        this.f227366e.clear();
        this.f227367f.clear();
    }
}
