package y62;

import kotlin.coroutines.Continuation;
import wq4.e42;

/* loaded from: classes3.dex */
public final class fx extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430686d;

    /* renamed from: e */
    public /* synthetic */ Object f430687e;

    /* renamed from: f */
    public final /* synthetic */ e42 f430688f;

    /* renamed from: g */
    public final /* synthetic */ gx f430689g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fx(e42 e42Var, gx gxVar, Continuation continuation) {
        super(2, continuation);
        this.f430688f = e42Var;
        this.f430689g = gxVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        fx fxVar = new fx(this.f430688f, this.f430689g, continuation);
        fxVar.f430687e = obj;
        return fxVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fx) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f430686d
            r2 = 2
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L25
            if (r1 == r4) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r0 = r13.f430687e
            com.tencent.mm.rfx.RfxPagFile r0 = (com.tencent.mm.rfx.RfxPagFile) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L63
        L15:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1d:
            java.lang.Object r1 = r13.f430687e
            kotlinx.coroutines.e1 r1 = (kotlinx.coroutines.e1) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L54
        L25:
            kotlin.ResultKt.throwOnFailure(r14)
            java.lang.Object r14 = r13.f430687e
            kotlinx.coroutines.x0 r14 = (kotlinx.coroutines.x0) r14
            r6 = 0
            r7 = 0
            y62.ex r8 = new y62.ex
            wq4.e42 r1 = r13.f430688f
            y62.gx r11 = r13.f430689g
            r8.<init>(r1, r11, r3)
            r9 = 3
            r10 = 0
            r5 = r14
            kotlinx.coroutines.e1 r12 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)
            y62.dx r8 = new y62.dx
            r8.<init>(r1, r11, r3)
            kotlinx.coroutines.e1 r1 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)
            r13.f430687e = r1
            r13.f430686d = r4
            kotlinx.coroutines.f1 r12 = (kotlinx.coroutines.f1) r12
            java.lang.Object r14 = r12.f(r13)
            if (r14 != r0) goto L54
            return r0
        L54:
            com.tencent.mm.rfx.RfxPagFile r14 = (com.tencent.mm.rfx.RfxPagFile) r14
            r13.f430687e = r14
            r13.f430686d = r2
            java.lang.Object r1 = r1.f(r13)
            if (r1 != r0) goto L61
            return r0
        L61:
            r0 = r14
            r14 = r1
        L63:
            com.tencent.mm.rfx.RfxPagFile r14 = (com.tencent.mm.rfx.RfxPagFile) r14
            r1 = 0
            if (r0 == 0) goto L6a
            r2 = r4
            goto L6b
        L6a:
            r2 = r1
        L6b:
            if (r2 == 0) goto L78
            if (r14 == 0) goto L70
            goto L71
        L70:
            r4 = r1
        L71:
            if (r4 == 0) goto L78
            oh5.l r3 = new oh5.l
            r3.<init>(r0, r14)
        L78:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.fx.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
