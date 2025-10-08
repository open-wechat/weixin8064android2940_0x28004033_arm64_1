package s72;

import android.view.ViewGroup;
import kotlin.coroutines.Continuation;
import wq4.an0;

/* loaded from: classes9.dex */
public final class e3 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f352901d;

    /* renamed from: e */
    public final /* synthetic */ an0 f352902e;

    /* renamed from: f */
    public final /* synthetic */ ViewGroup f352903f;

    /* renamed from: g */
    public final /* synthetic */ n5.j0 f352904g;

    /* renamed from: h */
    public final /* synthetic */ ViewGroup f352905h;

    /* renamed from: i */
    public final /* synthetic */ n3 f352906i;

    /* renamed from: m */
    public final /* synthetic */ n5.j0 f352907m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(an0 an0Var, ViewGroup viewGroup, n5.j0 j0Var, ViewGroup viewGroup2, n3 n3Var, n5.j0 j0Var2, Continuation continuation) {
        super(2, continuation);
        this.f352902e = an0Var;
        this.f352903f = viewGroup;
        this.f352904g = j0Var;
        this.f352905h = viewGroup2;
        this.f352906i = n3Var;
        this.f352907m = j0Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e3(this.f352902e, this.f352903f, this.f352904g, this.f352905h, this.f352906i, this.f352907m, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((e3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0097  */
    @Override // vh5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            r10 = this;
            uh5.a r0 = uh5.a.f373049d
            int r1 = r10.f352901d
            r2 = 1000(0x3e8, double:4.94E-321)
            wq4.an0 r4 = r10.f352902e
            r5 = 1
            r6 = 2
            r7 = 0
            if (r1 == 0) goto L21
            if (r1 == r5) goto L1d
            if (r1 != r6) goto L15
            kotlin.ResultKt.throwOnFailure(r11)
            goto L74
        L15:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1d:
            kotlin.ResultKt.throwOnFailure(r11)
            goto L48
        L21:
            kotlin.ResultKt.throwOnFailure(r11)
            r11 = 0
            java.lang.String r1 = "LiveConvertShoppingPromoteController"
            java.lang.String r8 = "start job"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r8, r11)
            if (r4 == 0) goto L3c
            com.tencent.mm.protobuf.f r11 = r4.getCustom(r6)
            wq4.x36 r11 = (wq4.x36) r11
            if (r11 == 0) goto L3c
            int r11 = r11.getInteger(r5)
            goto L3d
        L3c:
            r11 = r7
        L3d:
            long r8 = (long) r11
            long r8 = r8 * r2
            r10.f352901d = r5
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r8, r10)
            if (r11 != r0) goto L48
            return r0
        L48:
            android.view.ViewGroup r11 = r10.f352903f
            r11.setVisibility(r7)
            n5.j0 r11 = r10.f352904g
            if (r11 == 0) goto L59
            androidx.transition.AutoTransition r1 = new androidx.transition.AutoTransition
            r1.<init>()
            n5.g1.c(r11, r1)
        L59:
            if (r4 == 0) goto L68
            com.tencent.mm.protobuf.f r11 = r4.getCustom(r6)
            wq4.x36 r11 = (wq4.x36) r11
            if (r11 == 0) goto L68
            int r11 = r11.getInteger(r7)
            goto L69
        L68:
            r11 = r7
        L69:
            long r4 = (long) r11
            long r4 = r4 * r2
            r10.f352901d = r6
            java.lang.Object r11 = kotlinx.coroutines.j1.b(r4, r10)
            if (r11 != r0) goto L74
            return r0
        L74:
            android.view.ViewGroup r11 = r10.f352905h
            r11.setVisibility(r7)
            s72.n3 r0 = r10.f352906i
            r0.getClass()
            androidx.transition.AutoTransition r1 = new androidx.transition.AutoTransition
            r1.<init>()
            r1.b0(r7)
            r2 = 500(0x1f4, double:2.47E-321)
            r1.Z(r2)
            android.view.animation.AccelerateDecelerateInterpolator r2 = new android.view.animation.AccelerateDecelerateInterpolator
            r2.<init>()
            r1.a0(r2)
            n5.j0 r2 = r10.f352907m
            if (r2 == 0) goto Lb3
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r3 = r0.f353154i
            if (r3 == 0) goto L9e
            r3.e()
        L9e:
            r3 = 2131316450(0x7f094ee2, float:1.8251382E38)
            android.view.View r11 = r11.findViewById(r3)
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r11 = (com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget) r11
            r0.f353154i = r11
            com.tencent.mm.plugin.finder.view.FinderLiveOnliveWidget r11 = r0.f353154i
            if (r11 == 0) goto Lb0
            r11.c()
        Lb0:
            n5.g1.c(r2, r1)
        Lb3:
            oh5.f0 r11 = oh5.f0.f319900a
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.e3.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
