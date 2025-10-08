package so1;

import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes13.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357685d;

    /* renamed from: e */
    public /* synthetic */ Object f357686e;

    /* renamed from: f */
    public final /* synthetic */ k f357687f;

    /* renamed from: g */
    public final /* synthetic */ yo1.f f357688g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar, yo1.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f357687f = kVar;
        this.f357688g = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        e eVar = new e(this.f357687f, this.f357688g, continuation);
        eVar.f357686e = obj;
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e) create((uo1.b) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x005d  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) {
        /*
            r17 = this;
            r0 = r17
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f357685d
            r3 = 1
            if (r2 == 0) goto L19
            if (r2 != r3) goto L11
            kotlin.ResultKt.throwOnFailure(r18)
            r2 = r18
            goto L71
        L11:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L19:
            kotlin.ResultKt.throwOnFailure(r18)
            java.lang.Object r2 = r0.f357686e
            uo1.b r2 = (uo1.b) r2
            uo1.c r2 = r2.a()
            if (r2 == 0) goto L75
            so1.k r5 = r0.f357687f
            yo1.f r6 = r0.f357688g
            vo1.d r5 = r5.f357716g
            com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2 r2 = (com.tencent.mm.plugin.cloudvoip.cloudvoice.service.y2) r2
            android.util.Size r2 = r2.getRenderSize()
            java.lang.String r7 = "<this>"
            kotlin.jvm.internal.o.g(r6, r7)
            java.lang.String r7 = "drawSize"
            kotlin.jvm.internal.o.g(r2, r7)
            vo1.e r7 = new vo1.e
            xo1.g r15 = new xo1.g
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 24
            r16 = 0
            r8 = r15
            r4 = r15
            r15 = r16
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            boolean r8 = r6.f438141c
            if (r8 == 0) goto L5d
            yo1.d r6 = r6.f438140b
            boolean r8 = r6.f438131b
            if (r8 == 0) goto L5d
            lm0.c r6 = r6.f438130a
            goto L5e
        L5d:
            r6 = 0
        L5e:
            r8 = 0
            if (r6 == 0) goto L64
            int r6 = r6.f298746e
            goto L65
        L64:
            r6 = r8
        L65:
            r7.<init>(r4, r2, r6, r8)
            r0.f357685d = r3
            java.lang.Object r2 = r5.c(r7, r0)
            if (r2 != r1) goto L71
            return r1
        L71:
            r4 = r2
            vo1.f r4 = (vo1.f) r4
            goto L76
        L75:
            r4 = 0
        L76:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: so1.e.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
