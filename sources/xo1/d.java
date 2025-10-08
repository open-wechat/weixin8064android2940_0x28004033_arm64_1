package xo1;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes13.dex */
public final class d implements po1.c {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f425708a = h.a(b.f425703d);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // po1.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof xo1.c
            if (r0 == 0) goto L13
            r0 = r6
            xo1.c r0 = (xo1.c) r0
            int r1 = r0.f425707g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f425707g = r1
            goto L18
        L13:
            xo1.c r0 = new xo1.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f425705e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f425707g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.f425704d
            xo1.d r0 = (xo1.d) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f425704d = r5
            r0.f425707g = r4
            if (r3 != r1) goto L3f
            return r1
        L3f:
            r0 = r5
        L40:
            oh5.g r6 = r0.f425708a
            oh5.n r6 = (oh5.n) r6
            java.lang.Object r6 = r6.getValue()
            xo1.a r6 = (xo1.a) r6
            r6.n()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: xo1.d.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // po1.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object c(e eVar, Continuation continuation) {
        if (eVar.f425711c.f438137e.isLocked()) {
            m2.j("MicroMsg.MTR.GLYuvRenderMTRTask", "execute: texture uploading, skip frame", null);
        } else {
            ReentrantLock reentrantLock = eVar.f425711c.f438137e;
            reentrantLock.lock();
            try {
                e(eVar);
            } finally {
                reentrantLock.unlock();
            }
        }
        return new f();
    }

    public final void e(e params) {
        oh5.g gVar = this.f425708a;
        a aVar = (a) ((n) gVar).getValue();
        aVar.getClass();
        o.g(params, "params");
        g gVar2 = params.f425709a;
        aVar.w(gVar2.f425712a, gVar2.f425713b);
        Size size = params.f425710b;
        aVar.u(size.getWidth(), size.getHeight());
        aVar.f346944n = gVar2.f425714c;
        int i16 = 1;
        int i17 = gVar2.f425716e;
        if (i17 != 0) {
            if (i17 == 1) {
                i16 = 6;
            } else if (i17 == 2) {
                i16 = 2;
            }
        }
        aVar.f346936f = i16;
        aVar.f425702J = params;
        ((a) ((n) gVar).getValue()).o();
    }
}
