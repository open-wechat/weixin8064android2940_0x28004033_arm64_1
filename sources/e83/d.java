package e83;

import android.util.Size;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import oh5.h;
import oh5.n;

/* loaded from: classes13.dex */
public final class d implements w73.c {

    /* renamed from: a, reason: collision with root package name */
    public final oh5.g f219760a = h.a(b.f219755d);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // w73.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof e83.c
            if (r0 == 0) goto L13
            r0 = r6
            e83.c r0 = (e83.c) r0
            int r1 = r0.f219759g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f219759g = r1
            goto L18
        L13:
            e83.c r0 = new e83.c
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f219757e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f219759g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r0 = r0.f219756d
            e83.d r0 = (e83.d) r0
            kotlin.ResultKt.throwOnFailure(r6)
            goto L40
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r6)
            r0.f219756d = r5
            r0.f219759g = r4
            if (r3 != r1) goto L3f
            return r1
        L3f:
            r0 = r5
        L40:
            e83.a r6 = r0.e()
            r6.n()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: e83.d.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // w73.c
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public Object c(e eVar, Continuation continuation) {
        if (eVar.f219763c.f227342e.isLocked()) {
            m2.j("MicroMsg.MTR.GLYuvRenderMTRTask", "execute: texture uploading, skip frame", null);
        } else {
            ReentrantLock reentrantLock = eVar.f219763c.f227342e;
            reentrantLock.lock();
            try {
                f(eVar);
            } finally {
                reentrantLock.unlock();
            }
        }
        return new f();
    }

    public final a e() {
        return (a) ((n) this.f219760a).getValue();
    }

    public final void f(e params) {
        a aVarE = e();
        aVarE.getClass();
        o.g(params, "params");
        g gVar = params.f219761a;
        aVarE.w(gVar.f219764a, gVar.f219765b);
        Size size = params.f219762b;
        aVarE.u(size.getWidth(), size.getHeight());
        aVarE.f346944n = gVar.f219766c;
        aVarE.f346936f = gVar.f219768e ? 2 : 6;
        aVarE.f219754J = params;
        if (params.f219761a.f219768e) {
            e().f346936f = 2;
        } else {
            e().f346936f = 6;
        }
        e().o();
    }
}
