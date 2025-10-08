package iq1;

import di5.p;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class i extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f272010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f272011e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f272012f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(l lVar, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f272011e = lVar;
        this.f272012f = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f272011e, this.f272012f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0091  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f272010d
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            iq1.l r6 = r9.f272011e
            if (r1 == 0) goto L23
            if (r1 == r5) goto L1f
            if (r1 == r4) goto L12
            if (r1 != r3) goto L17
        L12:
            kotlin.ResultKt.throwOnFailure(r10)
            goto Lab
        L17:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1f:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L59
        L23:
            kotlin.ResultKt.throwOnFailure(r10)
            java.lang.String r10 = r6.f()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r7 = "requestCache checkCache:"
            r1.<init>(r7)
            boolean r7 = r9.f272012f
            r1.append(r7)
            java.lang.String r8 = " key:"
            r1.append(r8)
            java.lang.Object r8 = r6.c()
            r1.append(r8)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r10, r1, r2)
            if (r7 == 0) goto L9e
            jq1.d r10 = r6.e()
            r9.f272010d = r5
            java.lang.Object r10 = r10.b(r9)
            if (r10 != r0) goto L59
            return r0
        L59:
            if (r10 == 0) goto L91
            r6.getClass()
            boolean r0 = r6 instanceof y12.e
            r0 = r0 ^ r5
            java.lang.String r1 = r6.f()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "requestCache with cache:"
            r3.<init>(r4)
            r3.append(r10)
            java.lang.String r4 = " needRemove="
            r3.append(r4)
            r3.append(r0)
            java.lang.String r3 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r1, r3, r2)
            if (r0 == 0) goto L89
            jq1.d r0 = r6.e()
            r1 = 0
            r0.a(r1)
        L89:
            iq1.m r0 = r6.b()
            r0.c(r10)
            goto Lab
        L91:
            iq1.m r10 = r6.b()
            r9.f272010d = r4
            java.lang.Object r10 = r10.a(r9)
            if (r10 != r0) goto Lab
            return r0
        L9e:
            iq1.m r10 = r6.b()
            r9.f272010d = r3
            java.lang.Object r10 = r10.a(r9)
            if (r10 != r0) goto Lab
            return r0
        Lab:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: iq1.i.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
