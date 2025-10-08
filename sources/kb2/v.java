package kb2;

import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f288146d;

    /* renamed from: e, reason: collision with root package name */
    public int f288147e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f288148f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f288149g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ xd2.z f288150h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(b0 b0Var, boolean z16, xd2.z zVar, Continuation continuation) {
        super(2, continuation);
        this.f288148f = b0Var;
        this.f288149g = z16;
        this.f288150h = zVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v(this.f288148f, this.f288149g, this.f288150h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r14) {
        /*
            r13 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r13.f288147e
            r2 = 0
            r3 = 3
            r4 = 2
            boolean r5 = r13.f288149g
            kb2.b0 r6 = r13.f288148f
            r7 = 1
            if (r1 == 0) goto L31
            if (r1 == r7) goto L2d
            if (r1 == r4) goto L25
            if (r1 != r3) goto L1d
            java.lang.Object r0 = r13.f288146d
            m82.h r0 = (m82.h) r0
            kotlin.ResultKt.throwOnFailure(r14)
            goto L97
        L1d:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L25:
            java.lang.Object r1 = r13.f288146d
            m82.h r1 = (m82.h) r1
            kotlin.ResultKt.throwOnFailure(r14)
            goto L7b
        L2d:
            kotlin.ResultKt.throwOnFailure(r14)
            goto L5c
        L31:
            kotlin.ResultKt.throwOnFailure(r14)
            jb2.a r14 = r6.f288101q
            jb2.e r1 = new jb2.e
            if (r5 == 0) goto L3c
            r8 = r7
            goto L3d
        L3c:
            r8 = 4
        L3d:
            xd2.z r9 = r13.f288150h
            java.lang.String r10 = r9.f422784a
            java.lang.String r11 = r9.f422786c
            java.lang.String r12 = ""
            if (r11 != 0) goto L48
            r11 = r12
        L48:
            java.lang.String r9 = r9.f422788e
            if (r9 != 0) goto L4d
            goto L4e
        L4d:
            r12 = r9
        L4e:
            r1.<init>(r8, r10, r11, r12)
            r13.f288147e = r7
            jb2.f r14 = (jb2.f) r14
            java.lang.Object r14 = r14.a(r1, r13)
            if (r14 != r0) goto L5c
            return r0
        L5c:
            r1 = r14
            m82.h r1 = (m82.h) r1
            boolean r14 = r1 instanceof m82.i
            if (r14 == 0) goto L7b
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L6b
            th5.l r14 = r13.getContext()
        L6b:
            kb2.u r7 = new kb2.u
            r7.<init>(r1, r2, r5, r6)
            r13.f288146d = r1
            r13.f288147e = r4
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r7, r13)
            if (r14 != r0) goto L7b
            return r0
        L7b:
            boolean r14 = r1 instanceof m82.b
            if (r14 == 0) goto L97
            th5.l r14 = r1.f303344a
            if (r14 != 0) goto L87
            th5.l r14 = r13.getContext()
        L87:
            kb2.t r4 = new kb2.t
            r4.<init>(r1, r2, r5, r6)
            r13.f288146d = r1
            r13.f288147e = r3
            java.lang.Object r14 = kotlinx.coroutines.l.g(r14, r4, r13)
            if (r14 != r0) goto L97
            return r0
        L97:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: kb2.v.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
