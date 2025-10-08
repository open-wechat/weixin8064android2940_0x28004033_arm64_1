package f12;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f225622d;

    /* renamed from: e */
    public int f225623e;

    /* renamed from: f */
    public final /* synthetic */ Context f225624f;

    /* renamed from: g */
    public final /* synthetic */ long f225625g;

    /* renamed from: h */
    public final /* synthetic */ String f225626h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(Context context, long j16, String str, Continuation continuation) {
        super(2, continuation);
        this.f225624f = context;
        this.f225625g = j16;
        this.f225626h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f225624f, this.f225625g, this.f225626h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x008e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f225623e
            r2 = 2
            r3 = 3
            r4 = 0
            r5 = 1
            if (r1 == 0) goto L2d
            if (r1 == r5) goto L29
            if (r1 == r2) goto L21
            if (r1 != r3) goto L19
            java.lang.Object r0 = r13.f225622d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto La6
        L19:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L21:
            java.lang.Object r1 = r13.f225622d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L8a
        L29:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L69
        L2d:
            kotlin.ResultKt.throwOnFailure(r14)
            wq4.xl1 r14 = new wq4.xl1
            r14.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r6 = 30026(0x754a, float:4.2075E-41)
            wq4.rq0 r1 = r1.a(r6)
            r14.set(r5, r1)
            long r6 = r13.f225625g
            java.lang.Long r1 = java.lang.Long.valueOf(r6)
            r14.set(r3, r1)
            r1 = 5
            java.lang.String r6 = r13.f225626h
            r14.set(r1, r6)
            com.tencent.mm.modelbase.i r14 = r14.d()
            qp2.j r14 = (qp2.j) r14
            android.content.Context r7 = r13.f225624f
            r8 = 0
            r9 = 0
            r11 = 6
            r12 = 0
            r6 = r14
            qp2.j.r(r6, r7, r8, r9, r11, r12)
            r13.f225623e = r5
            java.lang.Object r14 = m82.g.c(r14, r4, r13, r5, r4)
            if (r14 != r0) goto L69
            return r0
        L69:
            r1 = r14
            m82.h r1 = (m82.h) r1
            boolean r14 = r1 instanceof m82.i
            if (r14 == 0) goto L8a
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L78
            th5.l r14 = r13.getContext()
        L78:
            f12.w0 r5 = new f12.w0
            android.content.Context r6 = r13.f225624f
            r5.<init>(r1, r4, r6)
            r13.f225622d = r1
            r13.f225623e = r2
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r5, r13)
            if (r14 != r0) goto L8a
            return r0
        L8a:
            boolean r14 = r1 instanceof m82.b
            if (r14 == 0) goto La6
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L96
            th5.l r14 = r13.getContext()
        L96:
            f12.v0 r2 = new f12.v0
            r2.<init>(r1, r4)
            r13.f225622d = r1
            r13.f225623e = r3
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r2, r13)
            if (r14 != r0) goto La6
            return r0
        La6:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: f12.x0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
