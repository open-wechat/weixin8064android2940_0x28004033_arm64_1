package xq1;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes12.dex */
public final class h extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f426910d;

    /* renamed from: e */
    public int f426911e;

    /* renamed from: f */
    public int f426912f;

    /* renamed from: g */
    public final /* synthetic */ m f426913g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(m mVar, Continuation continuation) {
        super(2, continuation);
        this.f426913g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h(this.f426913g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0048  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:27:0x003c -> B:29:0x003f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r6.f426912f
            r2 = 1
            if (r1 == 0) goto L1a
            if (r1 != r2) goto L12
            int r1 = r6.f426911e
            int r3 = r6.f426910d
            kotlin.ResultKt.throwOnFailure(r7)
            r7 = r6
            goto L3f
        L12:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L1a:
            kotlin.ResultKt.throwOnFailure(r7)
            xq1.m r7 = r6.f426913g
            int r7 = r7.f426926b
            r1 = 0
            r3 = r1
            r1 = r7
            r7 = r6
        L25:
            if (r3 >= r1) goto L48
            xq1.m r4 = r7.f426913g
            zk5.w r4 = r4.f426927c
            xq1.i r5 = new xq1.i
            r5.<init>(r3)
            r7.f426910d = r3
            r7.f426911e = r1
            r7.f426912f = r2
            zk5.o r4 = (zk5.o) r4
            java.lang.Object r4 = r4.p(r5, r7)
            if (r4 != r0) goto L3f
            return r0
        L3f:
            xq1.m r4 = r7.f426913g
            java.util.concurrent.atomic.AtomicInteger r4 = r4.f426925a
            r4.incrementAndGet()
            int r3 = r3 + r2
            goto L25
        L48:
            oh5.f0 r7 = oh5.f0.f319900a
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: xq1.h.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
