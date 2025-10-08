package cb1;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.widget.actionbar.AppBrandTranslateLayout;
import java.util.List;

/* loaded from: classes8.dex */
public final class z2 implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final AppBrandRuntime f21731a;

    /* renamed from: b, reason: collision with root package name */
    public final f2 f21732b;

    /* renamed from: c, reason: collision with root package name */
    public final List f21733c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f21734d;

    /* renamed from: e, reason: collision with root package name */
    public volatile g2 f21735e;

    public z2(AppBrandRuntime runtime) {
        kotlin.jvm.internal.o.g(runtime, "runtime");
        this.f21731a = runtime;
        this.f21732b = new f2(-1, null, 2, null);
        this.f21733c = ph5.c0.k(2);
        this.f21734d = oh5.h.a(x2.f21709d);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // cb1.e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object a(cb1.j0 r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof cb1.y2
            if (r0 == 0) goto L13
            r0 = r7
            cb1.y2 r0 = (cb1.y2) r0
            int r1 = r0.f21720g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21720g = r1
            goto L18
        L13:
            cb1.y2 r0 = new cb1.y2
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f21718e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f21720g
            oh5.f0 r3 = oh5.f0.f319900a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            java.lang.Object r6 = r0.f21717d
            cb1.j0 r6 = (cb1.j0) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L52
        L2d:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L35:
            kotlin.ResultKt.throwOnFailure(r7)
            if (r6 != 0) goto L3b
            return r3
        L3b:
            int r7 = r6.f21566b
            cb1.f2 r2 = r5.f21732b
            r2.f21535a = r7
            r2.f21536b = r6
            cb1.g2 r7 = r5.e()
            r0.f21717d = r6
            r0.f21720g = r4
            java.lang.Object r7 = r7.a(r2, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r0 = "adjustState: transTo "
            r7.<init>(r0)
            int r6 = r6.f21566b
            r7.append(r6)
            java.lang.String r6 = r7.toString()
            r7 = 0
            java.lang.String r0 = "TranslateAnimatorConsume"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r6, r7)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.z2.a(cb1.j0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // cb1.e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object b(kotlin.coroutines.Continuation r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof cb1.w2
            if (r0 == 0) goto L13
            r0 = r5
            cb1.w2 r0 = (cb1.w2) r0
            int r1 = r0.f21704f
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f21704f = r1
            goto L18
        L13:
            cb1.w2 r0 = new cb1.w2
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f21702d
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f21704f
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            kotlin.ResultKt.throwOnFailure(r5)
            goto L44
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L2f:
            kotlin.ResultKt.throwOnFailure(r5)
            cb1.f2 r5 = r4.f21732b
            r2 = -1
            r5.f21535a = r2
            cb1.g2 r2 = r4.e()
            r0.f21704f = r3
            java.lang.Object r5 = r2.a(r5, r0)
            if (r5 != r1) goto L44
            return r1
        L44:
            r5 = 0
            java.lang.String r0 = "TranslateAnimatorConsume"
            java.lang.String r1 = "translate dismiss"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r5)
            oh5.f0 r5 = oh5.f0.f319900a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: cb1.z2.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // cb1.e2
    public List c() {
        return this.f21733c;
    }

    @Override // cb1.e2
    public boolean d(j0 j0Var) {
        int i16;
        int i17;
        if (j0Var == null || (i17 = j0Var.f21566b) == (i16 = e().getF85791m().f21535a)) {
            return true;
        }
        if (i17 == -1 && i16 == 3) {
            return true;
        }
        return i17 == 3 && i16 == -1;
    }

    public final g2 e() {
        g2 g2Var = this.f21735e;
        if (g2Var != null) {
            return g2Var;
        }
        if (!kotlin.jvm.internal.o.b(Looper.myLooper(), Looper.getMainLooper())) {
            com.tencent.mm.sdk.platformtools.m2.s("TranslateAnimatorConsume", "stateOwner is empty and invoke not main thread", null);
            return (g2) ((oh5.n) this.f21734d).getValue();
        }
        AppBrandTranslateLayout appBrandTranslateLayoutE = this.f21731a.f70493y.e();
        this.f21735e = appBrandTranslateLayoutE;
        return appBrandTranslateLayoutE;
    }

    @Override // cb1.e2
    public boolean isShow() {
        return (e().getF85791m().f21535a == -1 || e().getF85791m().f21535a == 3) ? false : true;
    }
}
