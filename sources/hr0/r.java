package hr0;

import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f264488d;

    /* renamed from: e, reason: collision with root package name */
    public int f264489e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c0 f264490f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f264491g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(c0 c0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f264490f = c0Var;
        this.f264491g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f264490f, this.f264491g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00bd  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r11.f264489e
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L22
            if (r1 == r4) goto L1e
            if (r1 != r3) goto L16
            java.lang.Object r0 = r11.f264488d
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r0 = (com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView) r0
            kotlin.ResultKt.throwOnFailure(r12)
            goto La9
        L16:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L1e:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L73
        L22:
            kotlin.ResultKt.throwOnFailure(r12)
            hr0.c0 r12 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r12 = r12.b()
            hr0.n r1 = new hr0.n
            di5.a r5 = r11.f264491g
            r1.<init>(r5)
            r12.setOnDismissListener(r1)
            hr0.c0 r12 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r12 = r12.b()
            hr0.o r1 = new hr0.o
            hr0.c0 r5 = r11.f264490f
            r1.<init>(r5)
            r12.setOnBeautyViewDismissListener(r1)
            hr0.c0 r12 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r12 = r12.b()
            hr0.q r1 = new hr0.q
            hr0.c0 r5 = r11.f264490f
            r1.<init>(r5)
            r12.setOnBeautySwitch(r1)
            hr0.c0 r12 = r11.f264490f
            jr0.z7 r12 = r12.f264416g
            r11.f264489e = r4
            kotlinx.coroutines.x0 r5 = r12.I
            r6 = 0
            r7 = 0
            jr0.f2 r8 = new jr0.f2
            r8.<init>(r12, r2)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.e1 r12 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)
            kotlinx.coroutines.f1 r12 = (kotlinx.coroutines.f1) r12
            java.lang.Object r12 = r12.f(r11)
            if (r12 != r0) goto L73
            return r0
        L73:
            yq0.y r12 = (yq0.y) r12
            hr0.c0 r1 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r1 = r1.b()
            yq0.y r1 = r1.getF65503u()
            if (r12 == r1) goto Lae
            hr0.c0 r12 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r12 = r12.b()
            hr0.c0 r1 = r11.f264490f
            jr0.z7 r1 = r1.f264416g
            r11.f264488d = r12
            r11.f264489e = r3
            kotlinx.coroutines.x0 r5 = r1.I
            r6 = 0
            r7 = 0
            jr0.f2 r8 = new jr0.f2
            r8.<init>(r1, r2)
            r9 = 3
            r10 = 0
            kotlinx.coroutines.e1 r1 = kotlinx.coroutines.l.b(r5, r6, r7, r8, r9, r10)
            kotlinx.coroutines.f1 r1 = (kotlinx.coroutines.f1) r1
            java.lang.Object r1 = r1.f(r11)
            if (r1 != r0) goto La7
            return r0
        La7:
            r0 = r12
            r12 = r1
        La9:
            yq0.y r12 = (yq0.y) r12
            r0.setBeautyModel(r12)
        Lae:
            hr0.c0 r12 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r12 = r12.b()
            hr0.c0 r0 = r11.f264490f
            jr0.z7 r0 = r0.f264416g
            com.tencent.maas.camstudio.MJCamTemplateInfo r0 = r0.M
            if (r0 != 0) goto Lbd
            goto Lbe
        Lbd:
            r4 = 0
        Lbe:
            r12.setEnableMakeup(r4)
            hr0.c0 r12 = r11.f264490f
            com.tencent.mm.mj_publisher.finder.shoot_composing.beautify.BeautyView r12 = r12.b()
            r12.e()
            oh5.f0 r12 = oh5.f0.f319900a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: hr0.r.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
