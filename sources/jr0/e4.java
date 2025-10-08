package jr0;

import java.util.List;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class e4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f282544d;

    /* renamed from: e, reason: collision with root package name */
    public Object f282545e;

    /* renamed from: f, reason: collision with root package name */
    public Object f282546f;

    /* renamed from: g, reason: collision with root package name */
    public int f282547g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ z7 f282548h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f282549i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e4(z7 z7Var, List list, Continuation continuation) {
        super(2, continuation);
        this.f282548h = z7Var;
        this.f282549i = list;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e4(this.f282548h, this.f282549i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x006c -> B:17:0x0072). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f282547g
            r2 = 1
            if (r1 == 0) goto L26
            if (r1 != r2) goto L1e
            java.lang.Object r1 = r13.f282546f
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r3 = r13.f282545e
            java.util.Iterator r3 = (java.util.Iterator) r3
            java.lang.Object r4 = r13.f282544d
            zj0.p0 r4 = (zj0.p0) r4
            kotlin.ResultKt.throwOnFailure(r14)
            r5 = r1
            r10 = r3
            r11 = r4
            r1 = r0
            r0 = r13
            goto L72
        L1e:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L26:
            kotlin.ResultKt.throwOnFailure(r14)
            jr0.z7 r14 = r13.f282548h
            zj0.p0 r14 = r14.H
            if (r14 == 0) goto Lb9
            java.util.List r1 = r13.f282549i
            java.util.Iterator r1 = r1.iterator()
            r4 = r14
            r3 = r1
            r14 = r13
        L38:
            boolean r1 = r3.hasNext()
            if (r1 == 0) goto Lb9
            java.lang.Object r1 = r3.next()
            oh5.l r1 = (oh5.l) r1
            java.lang.Object r5 = r1.f319907d
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r1 = r1.f319908e
            java.lang.Number r1 = (java.lang.Number) r1
            long r6 = r1.longValue()
            gr0.a r1 = gr0.a.f255478a
            boolean r6 = r4.o0(r5, r6)
            r1.a(r6, r5, r2)
            com.tencent.maas.camstudio.p r1 = com.tencent.maas.camstudio.p.UserCommon
            jr0.d4 r6 = jr0.d4.f282511a
            r14.f282544d = r4
            r14.f282545e = r3
            r14.f282546f = r5
            r14.f282547g = r2
            java.lang.Object r1 = r4.b0(r5, r1, r6, r14)
            if (r1 != r0) goto L6c
            return r0
        L6c:
            r10 = r3
            r11 = r4
            r12 = r0
            r0 = r14
            r14 = r1
            r1 = r12
        L72:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "preloadTemplate >> "
            r3.<init>(r4)
            r3.append(r14)
            r14 = 32
            r3.append(r14)
            r3.append(r5)
            java.lang.String r14 = r3.toString()
            r3 = 0
            java.lang.String r4 = "MicroMsg.ShootComposingCorePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r14, r3)
            java.lang.String r14 = "templateID"
            kotlin.jvm.internal.o.g(r5, r14)
            java.lang.Class<zj0.m0> r14 = zj0.m0.class
            bv4.m r14 = bv4.n0.c(r14)
            java.lang.String r3 = "getService(...)"
            kotlin.jvm.internal.o.f(r14, r3)
            r3 = r14
            zj0.m0 r3 = (zj0.m0) r3
            java.lang.String r4 = "mjpublisher_sc_download_template"
            java.lang.String r6 = "Completed"
            r7 = 0
            r8 = 8
            r9 = 0
            zj0.m0.Pf(r3, r4, r5, r6, r7, r8, r9)
            r14 = r0
            r0 = r1
            r3 = r10
            r4 = r11
            goto L38
        Lb9:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: jr0.e4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
