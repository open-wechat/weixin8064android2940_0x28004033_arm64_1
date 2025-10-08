package xd2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class k0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f422682d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f422683e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l0 f422684f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(l0 l0Var, Continuation continuation) {
        super(2, continuation);
        this.f422684f = l0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        k0 k0Var = new k0(this.f422684f, continuation);
        k0Var.f422683e = obj;
        return k0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0063 -> B:12:0x002f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f422682d
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L27
            if (r1 == r3) goto L1d
            if (r1 != r2) goto L15
            java.lang.Object r1 = r10.f422683e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = r1
            goto L2e
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1d:
            java.lang.Object r1 = r10.f422683e
            kotlinx.coroutines.x0 r1 = (kotlinx.coroutines.x0) r1
            kotlin.ResultKt.throwOnFailure(r11)
            r4 = r1
            r1 = r10
            goto L48
        L27:
            kotlin.ResultKt.throwOnFailure(r11)
            java.lang.Object r11 = r10.f422683e
            kotlinx.coroutines.x0 r11 = (kotlinx.coroutines.x0) r11
        L2e:
            r1 = r10
        L2f:
            boolean r4 = kotlinx.coroutines.y0.h(r11)
            if (r4 != 0) goto L36
            goto L65
        L36:
            xd2.l0 r4 = r1.f422684f
            xd2.j0 r4 = r4.f422685a
            r1.f422683e = r11
            r1.f422682d = r3
            java.lang.Object r4 = r4.a(r1)
            if (r4 != r0) goto L45
            return r0
        L45:
            r9 = r4
            r4 = r11
            r11 = r9
        L48:
            xd2.i0 r11 = (xd2.i0) r11
            boolean r5 = r11.f422668a
            if (r5 == 0) goto L65
            xd2.l0 r5 = r1.f422684f
            long r5 = r5.f422687c
            long r7 = r11.f422669b
            long r5 = java.lang.Math.max(r7, r5)
            r1.f422683e = r4
            r1.f422682d = r2
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r5, r1)
            if (r11 != r0) goto L63
            return r0
        L63:
            r11 = r4
            goto L2f
        L65:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: xd2.k0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
