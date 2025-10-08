package y62;

import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class cv extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f430407d;

    /* renamed from: e */
    public final /* synthetic */ kotlin.jvm.internal.f0 f430408e;

    /* renamed from: f */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430409f;

    /* renamed from: g */
    public final /* synthetic */ iv f430410g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cv(kotlin.jvm.internal.f0 f0Var, kotlin.jvm.internal.h0 h0Var, iv ivVar, Continuation continuation) {
        super(2, continuation);
        this.f430408e = f0Var;
        this.f430409f = h0Var;
        this.f430410g = ivVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new cv(this.f430408e, this.f430409f, this.f430410g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((cv) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x007b  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:51:0x003c -> B:53:0x003f). Please report as a decompilation issue!!! */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r7.f430407d
            r2 = 1
            if (r1 == 0) goto L16
            if (r1 != r2) goto Le
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
            goto L3f
        Le:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L16:
            kotlin.ResultKt.throwOnFailure(r8)
            r8 = r7
        L1a:
            kotlin.jvm.internal.f0 r1 = r8.f430408e
            int r1 = r1.f292775d
            r3 = 0
            kotlin.jvm.internal.h0 r4 = r8.f430409f
            if (r1 <= 0) goto L48
            java.lang.Object r1 = r4.f292782d
            com.tencent.mm.ui.widget.dialog.g0 r1 = (com.tencent.mm.ui.widget.dialog.g0) r1
            if (r1 == 0) goto L31
            boolean r1 = r1.isShowing()
            if (r1 != r2) goto L31
            r1 = r2
            goto L32
        L31:
            r1 = r3
        L32:
            if (r1 == 0) goto L48
            r8.f430407d = r2
            r3 = 1000(0x3e8, double:4.94E-321)
            java.lang.Object r1 = kotlinx.coroutines.j1.b(r3, r8)
            if (r1 != r0) goto L3f
            return r0
        L3f:
            kotlin.jvm.internal.f0 r1 = r8.f430408e
            int r3 = r1.f292775d
            int r3 = r3 + (-1)
            r1.f292775d = r3
            goto L1a
        L48:
            y62.iv r8 = r8.f430410g
            java.lang.String r0 = r8.f430932m
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r5 = "showAlertDialog "
            r1.<init>(r5)
            java.lang.Object r6 = r4.f292782d
            com.tencent.mm.ui.widget.dialog.g0 r6 = (com.tencent.mm.ui.widget.dialog.g0) r6
            int r6 = r6.hashCode()
            r1.append(r6)
            java.lang.String r6 = " countDown"
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r6 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r6)
            java.lang.Object r0 = r4.f292782d
            com.tencent.mm.ui.widget.dialog.g0 r0 = (com.tencent.mm.ui.widget.dialog.g0) r0
            if (r0 == 0) goto L78
            boolean r0 = r0.isShowing()
            if (r0 != r2) goto L78
            goto L79
        L78:
            r2 = r3
        L79:
            if (r2 == 0) goto La0
            java.lang.Object r0 = r4.f292782d
            com.tencent.mm.ui.widget.dialog.g0 r0 = (com.tencent.mm.ui.widget.dialog.g0) r0
            r0.dismiss()
            java.lang.String r8 = r8.f430932m
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>(r5)
            java.lang.Object r1 = r4.f292782d
            com.tencent.mm.ui.widget.dialog.g0 r1 = (com.tencent.mm.ui.widget.dialog.g0) r1
            int r1 = r1.hashCode()
            r0.append(r1)
            java.lang.String r1 = " auto dismiss"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r8, r0, r6)
        La0:
            oh5.f0 r8 = oh5.f0.f319900a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.cv.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
