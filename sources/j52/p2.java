package j52;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class p2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f277162d;

    /* renamed from: e */
    public Object f277163e;

    /* renamed from: f */
    public int f277164f;

    /* renamed from: g */
    public final /* synthetic */ Context f277165g;

    /* renamed from: h */
    public final /* synthetic */ long f277166h;

    /* renamed from: i */
    public final /* synthetic */ di5.l f277167i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(Context context, long j16, di5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f277165g = context;
        this.f277166h = j16;
        this.f277167i = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p2(this.f277165g, this.f277166h, this.f277167i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x0094  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r17) {
        /*
            r16 = this;
            r0 = r16
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f277164f
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L39
            if (r2 == r5) goto L2f
            if (r2 == r4) goto L23
            if (r2 != r3) goto L1b
            java.lang.Object r1 = r0.f277162d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r17)
            goto Lae
        L1b:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L23:
            java.lang.Object r2 = r0.f277163e
            m82.h r2 = (m82.h) r2
            java.lang.Object r4 = r0.f277162d
            qp2.f r4 = (qp2.f) r4
            kotlin.ResultKt.throwOnFailure(r17)
            goto L8e
        L2f:
            java.lang.Object r2 = r0.f277162d
            qp2.f r2 = (qp2.f) r2
            kotlin.ResultKt.throwOnFailure(r17)
            r5 = r17
            goto L6a
        L39:
            kotlin.ResultKt.throwOnFailure(r17)
            qp2.c r7 = qp2.f.f338740d
            android.content.Context r8 = r0.f277165g
            r9 = 0
            r10 = 0
            r12 = 0
            r13 = 14
            r14 = 0
            qp2.f r2 = qp2.c.a(r7, r8, r9, r10, r12, r13, r14)
            r2.a()
            rb2.t r15 = new rb2.t
            long r8 = r0.f277166h
            xb5.d r7 = xb5.d.f422270e
            r10 = 8
            java.lang.String r11 = ""
            r12 = 0
            r13 = 0
            r14 = 0
            r7 = r15
            r7.<init>(r8, r10, r11, r12, r13, r14)
            r0.f277162d = r2
            r0.f277164f = r5
            java.lang.Object r5 = m82.g.c(r15, r6, r0, r5, r6)
            if (r5 != r1) goto L6a
            return r1
        L6a:
            m82.h r5 = (m82.h) r5
            boolean r7 = r5 instanceof m82.i
            if (r7 == 0) goto L90
            th5.l r7 = r5.f303344a
            if (r7 != 0) goto L78
            th5.l r7 = r16.getContext()
        L78:
            j52.o2 r8 = new j52.o2
            di5.l r9 = r0.f277167i
            r8.<init>(r5, r6, r2, r9)
            r0.f277162d = r2
            r0.f277163e = r5
            r0.f277164f = r4
            java.lang.Object r4 = kotlinx.coroutines.l.g(r7, r8, r0)
            if (r4 != r1) goto L8c
            return r1
        L8c:
            r4 = r2
            r2 = r5
        L8e:
            r5 = r2
            r2 = r4
        L90:
            boolean r4 = r5 instanceof m82.b
            if (r4 == 0) goto Lae
            th5.l r4 = r5.f303344a
            if (r4 != 0) goto L9c
            th5.l r4 = r16.getContext()
        L9c:
            j52.n2 r7 = new j52.n2
            r7.<init>(r5, r6, r2)
            r0.f277162d = r5
            r0.f277163e = r6
            r0.f277164f = r3
            java.lang.Object r2 = kotlinx.coroutines.l.g(r4, r7, r0)
            if (r2 != r1) goto Lae
            return r1
        Lae:
            oh5.f0 r1 = oh5.f0.f319900a
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: j52.p2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
