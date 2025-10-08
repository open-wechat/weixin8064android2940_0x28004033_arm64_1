package f72;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f226236d;

    /* renamed from: e */
    public int f226237e;

    /* renamed from: f */
    public final /* synthetic */ Object f226238f;

    /* renamed from: g */
    public final /* synthetic */ e f226239g;

    /* renamed from: h */
    public final /* synthetic */ long f226240h;

    /* renamed from: i */
    public final /* synthetic */ int f226241i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Object obj, e eVar, long j16, int i16, Continuation continuation) {
        super(2, continuation);
        this.f226238f = obj;
        this.f226239g = eVar;
        this.f226240h = j16;
        this.f226241i = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(this.f226238f, this.f226239g, this.f226240h, this.f226241i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((d) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x008e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r19) {
        /*
            r18 = this;
            r0 = r18
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f226237e
            r3 = 3
            r4 = 2
            oh5.f0 r5 = oh5.f0.f319900a
            r6 = 1
            if (r2 == 0) goto L33
            if (r2 == r6) goto L2d
            if (r2 == r4) goto L24
            if (r2 != r3) goto L1c
            java.lang.Object r1 = r0.f226236d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r19)
            goto Lcf
        L1c:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L24:
            java.lang.Object r2 = r0.f226236d
            m82.h r2 = (m82.h) r2
            kotlin.ResultKt.throwOnFailure(r19)
            goto Laa
        L2d:
            kotlin.ResultKt.throwOnFailure(r19)
            r2 = r19
            goto L82
        L33:
            kotlin.ResultKt.throwOnFailure(r19)
            f72.w r2 = f72.x.f226337c
            java.lang.String r7 = "audience_username"
            java.lang.Object r8 = r0.f226238f
            java.lang.String r14 = r2.c(r8, r7)
            if (r14 != 0) goto L43
            return r5
        L43:
            java.lang.String r7 = "enable"
            java.lang.Boolean r2 = r2.a(r8, r7)
            if (r2 == 0) goto Lcf
            boolean r16 = r2.booleanValue()
            i62.j r2 = new i62.j
            f72.e r7 = r0.f226239g
            y62.k r8 = r7.f226338a
            java.lang.Class<zd2.x0> r9 = zd2.x0.class
            androidx.lifecycle.c1 r8 = r8.business(r9)
            zd2.x0 r8 = (zd2.x0) r8
            wq4.jp1 r8 = r8.f444317q
            r10 = 0
            long r10 = r8.getLong(r10)
            y62.k r7 = r7.f226338a
            androidx.lifecycle.c1 r7 = r7.business(r9)
            zd2.x0 r7 = (zd2.x0) r7
            long r12 = r7.f444313m
            r15 = 2
            f72.a r17 = new f72.a
            r17.<init>()
            r9 = r2
            r9.<init>(r10, r12, r14, r15, r16, r17)
            r0.f226237e = r6
            r7 = 0
            java.lang.Object r2 = m82.g.c(r2, r7, r0, r6, r7)
            if (r2 != r1) goto L82
            return r1
        L82:
            m82.h r2 = (m82.h) r2
            f72.e r9 = r0.f226239g
            long r10 = r0.f226240h
            int r12 = r0.f226241i
            boolean r6 = r2 instanceof m82.i
            if (r6 == 0) goto Laa
            th5.l r6 = r2.f303344a
            if (r6 != 0) goto L96
            th5.l r6 = r18.getContext()
        L96:
            r13 = r6
            f72.c r14 = new f72.c
            r8 = 0
            r6 = r14
            r7 = r2
            r6.<init>(r7, r8, r9, r10, r12)
            r0.f226236d = r2
            r0.f226237e = r4
            java.lang.Object r4 = kotlinx.coroutines.l.g(r13, r14, r0)
            if (r4 != r1) goto Laa
            return r1
        Laa:
            f72.e r9 = r0.f226239g
            long r10 = r0.f226240h
            int r12 = r0.f226241i
            boolean r4 = r2 instanceof m82.b
            if (r4 == 0) goto Lcf
            th5.l r4 = r2.f303344a
            if (r4 != 0) goto Lbc
            th5.l r4 = r18.getContext()
        Lbc:
            f72.b r13 = new f72.b
            r8 = 0
            r6 = r13
            r7 = r2
            r6.<init>(r7, r8, r9, r10, r12)
            r0.f226236d = r2
            r0.f226237e = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r4, r13, r0)
            if (r2 != r1) goto Lcf
            return r1
        Lcf:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: f72.d.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
