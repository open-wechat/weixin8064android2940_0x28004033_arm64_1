package we2;

import kotlin.coroutines.Continuation;
import sf2.j5;
import wq4.al2;

/* loaded from: classes.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f391414d;

    /* renamed from: e, reason: collision with root package name */
    public int f391415e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ al2 f391416f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j5 f391417g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f391418h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(al2 al2Var, j5 j5Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f391416f = al2Var;
        this.f391417g = j5Var;
        this.f391418h = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f391416f, this.f391417g, this.f391418h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0095  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f391415e
            java.lang.String r2 = r10.f391418h
            sf2.j5 r3 = r10.f391417g
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r1 == 0) goto L31
            if (r1 == r7) goto L2d
            if (r1 == r5) goto L25
            if (r1 != r4) goto L1d
            java.lang.Object r0 = r10.f391414d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r11)
            goto Lad
        L1d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L25:
            java.lang.Object r1 = r10.f391414d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r11)
            goto L91
        L2d:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L72
        L31:
            kotlin.ResultKt.throwOnFailure(r11)
            wq4.jm2 r11 = new wq4.jm2
            r11.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r8 = 10460(0x28dc, float:1.4658E-41)
            wq4.al2 r9 = r10.f391416f
            wq4.rq0 r1 = r1.b(r8, r9)
            r11.set(r7, r1)
            long r8 = r3.getItemId()
            java.lang.Long r1 = java.lang.Long.valueOf(r8)
            r11.set(r5, r1)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            r11.set(r4, r1)
            r1 = r3
            com.tencent.mm.plugin.finder.model.BaseFinderFeed r1 = (com.tencent.mm.plugin.finder.model.BaseFinderFeed) r1
            java.lang.String r1 = r1.c0()
            r8 = 4
            r11.set(r8, r1)
            com.tencent.mm.modelbase.i r11 = r11.d()
            qp2.j r11 = (qp2.j) r11
            r10.f391415e = r7
            java.lang.Object r11 = m82.g.c(r11, r6, r10, r7, r6)
            if (r11 != r0) goto L72
            return r0
        L72:
            r1 = r11
            m82.h r1 = (m82.h) r1
            boolean r11 = r1 instanceof m82.i
            if (r11 == 0) goto L91
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto L81
            th5.l r11 = r10.getContext()
        L81:
            we2.s r7 = new we2.s
            r7.<init>(r1, r6, r2, r3)
            r10.f391414d = r1
            r10.f391415e = r5
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r7, r10)
            if (r11 != r0) goto L91
            return r0
        L91:
            boolean r11 = r1 instanceof m82.b
            if (r11 == 0) goto Lad
            th5.l r11 = r1.f303344a
            if (r11 != 0) goto L9d
            th5.l r11 = r10.getContext()
        L9d:
            we2.r r3 = new we2.r
            r3.<init>(r1, r6, r2)
            r10.f391414d = r1
            r10.f391415e = r4
            java.lang.Object r11 = kotlinx.coroutines.l.g(r11, r3, r10)
            if (r11 != r0) goto Lad
            return r0
        Lad:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: we2.t.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
