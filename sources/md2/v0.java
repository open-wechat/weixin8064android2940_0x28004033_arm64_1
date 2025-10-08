package md2;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class v0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f304242d;

    /* renamed from: e, reason: collision with root package name */
    public int f304243e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f304244f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f304245g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f304246h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.y2 f304247i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f304248m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.i1 f304249n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(Context context, int i16, int i17, com.tencent.mm.storage.y2 y2Var, kotlin.jvm.internal.c0 c0Var, com.tencent.mm.ui.widget.dialog.i1 i1Var, Continuation continuation) {
        super(2, continuation);
        this.f304244f = context;
        this.f304245g = i16;
        this.f304246h = i17;
        this.f304247i = y2Var;
        this.f304248m = c0Var;
        this.f304249n = i1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v0(this.f304244f, this.f304245g, this.f304246h, this.f304247i, this.f304248m, this.f304249n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x009e  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            r12 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r12.f304243e
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L2d
            if (r1 == r4) goto L29
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r0 = r12.f304242d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r13)
            goto Lc5
        L18:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L20:
            java.lang.Object r1 = r12.f304242d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r13)
            goto L9c
        L29:
            kotlin.ResultKt.throwOnFailure(r13)
            goto L70
        L2d:
            kotlin.ResultKt.throwOnFailure(r13)
            wq4.fr1 r13 = new wq4.fr1
            r13.<init>()
            g32.i4 r1 = g32.i4.f235504a
            r5 = 8334(0x208e, float:1.1678E-41)
            wq4.rq0 r1 = r1.a(r5)
            r13.set(r4, r1)
            int r1 = r12.f304245g
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r13.set(r3, r1)
            int r1 = r12.f304246h
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r13.set(r2, r1)
            com.tencent.mm.modelbase.i r13 = r13.d()
            qp2.j r13 = (qp2.j) r13
            android.content.Context r6 = r12.f304244f
            r7 = 0
            r8 = 0
            r10 = 6
            r11 = 0
            r5 = r13
            qp2.j.r(r5, r6, r7, r8, r10, r11)
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r1 = kotlinx.coroutines.internal.b0.f293133a
            r12.f304243e = r4
            java.lang.Object r13 = m82.g.a(r13, r1, r12)
            if (r13 != r0) goto L70
            return r0
        L70:
            r1 = r13
            m82.h r1 = (m82.h) r1
            if (r1 == 0) goto Lc5
            com.tencent.mm.storage.y2 r7 = r12.f304247i
            int r8 = r12.f304246h
            kotlin.jvm.internal.c0 r9 = r12.f304248m
            com.tencent.mm.ui.widget.dialog.i1 r10 = r12.f304249n
            boolean r13 = r1 instanceof m82.i
            if (r13 == 0) goto L9c
            th5.l r13 = r1.f303344a
            if (r13 != 0) goto L89
            th5.l r13 = r12.getContext()
        L89:
            md2.u0 r11 = new md2.u0
            r6 = 0
            r4 = r11
            r5 = r1
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r12.f304242d = r1
            r12.f304243e = r3
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r11, r12)
            if (r13 != r0) goto L9c
            return r0
        L9c:
            if (r1 == 0) goto Lc5
            kotlinx.coroutines.o0 r13 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r13 = kotlinx.coroutines.internal.b0.f293133a
            boolean r3 = r1 instanceof m82.b
            if (r3 == 0) goto Lc5
            if (r13 != 0) goto Lb0
            th5.l r13 = r1.f303344a
            if (r13 != 0) goto Lb0
            th5.l r13 = r12.getContext()
        Lb0:
            md2.t0 r3 = new md2.t0
            r4 = 0
            android.content.Context r5 = r12.f304244f
            com.tencent.mm.ui.widget.dialog.i1 r6 = r12.f304249n
            r3.<init>(r1, r4, r5, r6)
            r12.f304242d = r1
            r12.f304243e = r2
            java.lang.Object r13 = kotlinx.coroutines.l.g(r13, r3, r12)
            if (r13 != r0) goto Lc5
            return r0
        Lc5:
            oh5.f0 r13 = oh5.f0.f319900a
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: md2.v0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
