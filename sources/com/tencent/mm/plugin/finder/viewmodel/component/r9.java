package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class r9 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f127644d;

    /* renamed from: e */
    public final /* synthetic */ ca f127645e;

    /* renamed from: f */
    public final /* synthetic */ c75.s0 f127646f;

    /* renamed from: g */
    public final /* synthetic */ FinderCommentInfo f127647g;

    /* renamed from: h */
    public final /* synthetic */ View f127648h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r9(ca caVar, c75.s0 s0Var, FinderCommentInfo finderCommentInfo, View view, Continuation continuation) {
        super(2, continuation);
        this.f127645e = caVar;
        this.f127646f = s0Var;
        this.f127647g = finderCommentInfo;
        this.f127648h = view;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r9(this.f127645e, this.f127646f, this.f127647g, this.f127648h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r9) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0075 A[RETURN] */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r9.f127644d
            java.lang.String r2 = "$holder"
            c75.s0 r3 = r9.f127646f
            r4 = 2
            r5 = 1
            com.tencent.mm.plugin.finder.viewmodel.component.ca r6 = r9.f127645e
            if (r1 == 0) goto L22
            if (r1 == r5) goto L1e
            if (r1 != r4) goto L16
            kotlin.ResultKt.throwOnFailure(r10)
            goto L76
        L16:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L1e:
            kotlin.ResultKt.throwOnFailure(r10)
            goto L66
        L22:
            kotlin.ResultKt.throwOnFailure(r10)
            kotlin.jvm.internal.o.f(r3, r2)
            android.view.View r10 = r6.B3(r3)
            if (r10 == 0) goto L6b
            r9.f127644d = r5
            r6.getClass()
            kotlinx.coroutines.r r1 = new kotlinx.coroutines.r
            kotlin.coroutines.Continuation r7 = uh5.f.b(r9)
            r1.<init>(r7, r5)
            r1.j()
            us4.n r5 = new us4.n
            r5.<init>(r1)
            android.view.ViewPropertyAnimator r10 = r10.animate()
            r7 = 0
            android.view.ViewPropertyAnimator r10 = r10.alpha(r7)
            r7 = 250(0xfa, double:1.235E-321)
            android.view.ViewPropertyAnimator r10 = r10.setDuration(r7)
            com.tencent.mm.plugin.finder.viewmodel.component.o9 r7 = new com.tencent.mm.plugin.finder.viewmodel.component.o9
            r7.<init>(r5)
            android.view.ViewPropertyAnimator r10 = r10.setListener(r7)
            r10.start()
            java.lang.Object r10 = r1.i()
            if (r10 != r0) goto L66
            return r0
        L66:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            r10.booleanValue()
        L6b:
            r9.f127644d = r4
            r4 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r10 = kotlinx.coroutines.j1.b(r4, r9)
            if (r10 != r0) goto L76
            return r0
        L76:
            java.lang.String r10 = "nextTask"
            com.tencent.mm.protocal.protobuf.FinderCommentInfo r0 = r9.f127647g
            android.view.View r1 = r9.f127648h
            r6.V3(r10, r0, r1)
            r10 = 0
            r6.f125970q = r10
            kotlin.jvm.internal.o.f(r3, r2)
            r6.M3(r10, r3)
            oh5.f0 r10 = oh5.f0.f319900a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.viewmodel.component.r9.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
