package v0;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public Object f377615d;

    /* renamed from: e */
    public int f377616e;

    /* renamed from: f */
    public /* synthetic */ Object f377617f;

    /* renamed from: g */
    public final /* synthetic */ v0 f377618g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(v0 v0Var, Continuation continuation) {
        super(2, continuation);
        this.f377618g = v0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t0 t0Var = new t0(this.f377618g, continuation);
        t0Var.f377617f = obj;
        return t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0061 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x006e  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0087 -> B:36:0x003f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r8.f377616e
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L2d
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            java.lang.Object r1 = r8.f377615d
            kotlin.jvm.internal.e0 r1 = (kotlin.jvm.internal.e0) r1
            java.lang.Object r4 = r8.f377617f
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            kotlin.ResultKt.throwOnFailure(r9)
            goto L3e
        L18:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L20:
            java.lang.Object r1 = r8.f377615d
            kotlin.jvm.internal.e0 r1 = (kotlin.jvm.internal.e0) r1
            java.lang.Object r4 = r8.f377617f
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            kotlin.ResultKt.throwOnFailure(r9)
            r9 = r8
            goto L62
        L2d:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.Object r9 = r8.f377617f
            r4 = r9
            kotlinx.coroutines.x0 r4 = (kotlinx.coroutines.x0) r4
            kotlin.jvm.internal.e0 r1 = new kotlin.jvm.internal.e0
            r1.<init>()
            r9 = 1065353216(0x3f800000, float:1.0)
            r1.f292774d = r9
        L3e:
            r9 = r8
        L3f:
            v0.q0 r5 = new v0.q0
            v0.v0 r6 = r9.f377618g
            r5.<init>(r6, r1, r4)
            r9.f377617f = r4
            r9.f377615d = r1
            r9.f377616e = r3
            th5.l r6 = r9.getContext()
            int r7 = androidx.compose.ui.platform.b3.f6199c0
            androidx.compose.ui.platform.a3 r7 = androidx.compose.ui.platform.a3.f6193d
            th5.i r6 = r6.get(r7)
            s.e.a(r6)
            java.lang.Object r5 = j1.r2.b(r5, r9)
            if (r5 != r0) goto L62
            return r0
        L62:
            float r5 = r1.f292774d
            r6 = 0
            int r5 = (r5 > r6 ? 1 : (r5 == r6 ? 0 : -1))
            if (r5 != 0) goto L6b
            r5 = r3
            goto L6c
        L6b:
            r5 = 0
        L6c:
            if (r5 == 0) goto L3f
            v0.r0 r5 = new v0.r0
            r5.<init>(r4)
            kotlinx.coroutines.flow.j r5 = j1.r4.f(r5)
            v0.s0 r6 = new v0.s0
            r7 = 0
            r6.<init>(r7)
            r9.f377617f = r4
            r9.f377615d = r1
            r9.f377616e = r2
            java.lang.Object r5 = kotlinx.coroutines.flow.l.j(r5, r6, r9)
            if (r5 != r0) goto L3f
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: v0.t0.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
