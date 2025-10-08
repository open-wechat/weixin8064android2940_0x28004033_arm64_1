package rc2;

import com.tencent.mm.protocal.protobuf.FinderContact;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class k extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f344234d;

    /* renamed from: e */
    public int f344235e;

    /* renamed from: f */
    public final /* synthetic */ f0 f344236f;

    /* renamed from: g */
    public final /* synthetic */ FinderContact f344237g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(f0 f0Var, FinderContact finderContact, Continuation continuation) {
        super(2, continuation);
        this.f344236f = f0Var;
        this.f344237g = finderContact;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new k(this.f344236f, this.f344237g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((k) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0093  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r0 = r23
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f344235e
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            rc2.f0 r7 = r0.f344236f
            if (r2 == 0) goto L33
            if (r2 == r5) goto L2d
            if (r2 == r4) goto L25
            if (r2 != r3) goto L1d
            java.lang.Object r1 = r0.f344234d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r24)
            goto Lab
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            java.lang.Object r2 = r0.f344234d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r24)
            goto L8f
        L2d:
            kotlin.ResultKt.throwOnFailure(r24)
            r2 = r24
            goto L6f
        L33:
            kotlin.ResultKt.throwOnFailure(r24)
            rb2.p1 r2 = new rb2.p1
            g32.i4 r8 = g32.i4.f235504a
            r9 = 5874(0x16f2, float:8.231E-42)
            wq4.rq0 r9 = r8.a(r9)
            android.content.Context r8 = r7.f111497e
            java.lang.String r10 = np2.c.e(r8)
            r11 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r17 = 0
            r19 = 2
            r20 = 0
            r21 = 120(0x78, float:1.68E-43)
            r22 = 0
            r8 = r2
            r8.<init>(r9, r10, r11, r12, r14, r16, r17, r19, r20, r21, r22)
            android.content.Context r9 = r7.f111497e
            r10 = 0
            r11 = 0
            r13 = 6
            r14 = 0
            r8 = r2
            qp2.j.r(r8, r9, r10, r11, r13, r14)
            r0.f344235e = r5
            java.lang.Object r2 = m82.g.c(r2, r6, r0, r5, r6)
            if (r2 != r1) goto L6f
            return r1
        L6f:
            m82.h r2 = (m82.h) r2
            boolean r5 = r2 instanceof m82.i
            if (r5 == 0) goto L8f
            th5.l r5 = r2.f303344a
            if (r5 != 0) goto L7d
            th5.l r5 = r23.getContext()
        L7d:
            rc2.j r8 = new rc2.j
            com.tencent.mm.protocal.protobuf.FinderContact r9 = r0.f344237g
            r8.<init>(r2, r6, r7, r9)
            r0.f344234d = r2
            r0.f344235e = r4
            java.lang.Object r4 = kotlinx.coroutines.l.g(r5, r8, r0)
            if (r4 != r1) goto L8f
            return r1
        L8f:
            boolean r4 = r2 instanceof m82.b
            if (r4 == 0) goto Lab
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto L9b
            th5.l r4 = r23.getContext()
        L9b:
            rc2.i r5 = new rc2.i
            r5.<init>(r2, r6, r7)
            r0.f344234d = r2
            r0.f344235e = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r4, r5, r0)
            if (r2 != r1) goto Lab
            return r1
        Lab:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: rc2.k.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
