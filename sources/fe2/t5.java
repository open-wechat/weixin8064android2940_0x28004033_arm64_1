package fe2;

import android.app.Activity;
import android.view.ViewGroup;

/* loaded from: classes11.dex */
public final class t5 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228334d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f228335e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f228336f;

    public t5(l5 l5Var, Activity activity, ViewGroup viewGroup) {
        this.f228334d = l5Var;
        this.f228335e = activity;
        this.f228336f = viewGroup;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
    @Override // kotlinx.coroutines.flow.k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object emit(java.lang.Object r14, kotlin.coroutines.Continuation r15) {
        /*
            r13 = this;
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            fe2.l5 r15 = r13.f228334d
            java.lang.String r0 = r15.f228160f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "watchShoppingAvailable shoppingAvailableState "
            r1.<init>(r2)
            r1.append(r14)
            java.lang.String r1 = r1.toString()
            r2 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r2)
            if (r14 == 0) goto Lc1
            java.lang.String r14 = "activity"
            android.app.Activity r0 = r13.f228335e
            kotlin.jvm.internal.o.g(r0, r14)
            oh5.g r14 = r15.f228149J
            oh5.n r14 = (oh5.n) r14
            java.lang.Object r14 = r14.getValue()
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            if (r14 == 0) goto Lc1
            com.tencent.mm.plugin.finder.live.plugin.a80 r14 = r15.I
            if (r14 != 0) goto Lc1
            m15.e r14 = r15.K
            r1 = 1
            if (r14 == 0) goto L4a
            m15.b r14 = r14.f301999c
            kotlin.jvm.internal.o.d(r14)
            boolean r14 = r14.f301994e
            if (r14 != r1) goto L4a
            r14 = r1
            goto L4b
        L4a:
            r14 = 0
        L4b:
            if (r14 != 0) goto Lc1
            m15.e r14 = r15.K
            if (r14 == 0) goto L5b
            java.util.concurrent.Future r14 = r14.f302000d
            kotlin.jvm.internal.o.d(r14)
            r75.d1 r14 = (r75.d1) r14
            r14.cancel(r1)
        L5b:
            android.view.ViewGroup r14 = r13.f228336f
            if (r14 != 0) goto L77
            np2.b r3 = np2.b.f313277b
            java.lang.String r4 = "liveInitContentViewError"
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 124(0x7c, float:1.74E-43)
            r12 = 0
            ah0.z.a(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            java.lang.String r14 = r15.f228160f
            java.lang.String r15 = "asyncInflateShoppingPlugin root is empty!"
            com.tencent.mm.sdk.platformtools.m2.e(r14, r15, r2)
            goto Lc1
        L77:
            m15.e r1 = new m15.e
            r1.<init>(r0)
            fe2.r5 r3 = new fe2.r5
            r3.<init>(r15, r14, r0)
            f4.g r0 = m15.e.f301996f
            java.lang.Object r0 = r0.a()
            m15.a r0 = (m15.a) r0
            if (r0 != 0) goto L90
            m15.a r0 = new m15.a
            r0.<init>()
        L90:
            r0.f301987a = r1
            r4 = 2131495959(0x7f0c0c17, float:1.861547E38)
            r0.f301989c = r4
            r0.f301988b = r14
            r0.f301991e = r3
            r0.f301992f = r2
            m15.b r14 = new m15.b
            r14.<init>(r0)
            r1.f301999c = r14
            java.lang.Class<s75.e> r0 = s75.e.class
            bv4.m r0 = bv4.n0.c(r0)
            s75.e r0 = (s75.e) r0
            r75.a r0 = (r75.a) r0
            r0.getClass()
            r75.e1 r0 = r75.e1.f343024a
            r75.d1 r0 = new r75.d1
            r0.<init>(r14, r14)
            android.os.Handler r2 = r75.e1.f343027d
            r2.post(r14)
            r1.f302000d = r0
            r15.K = r1
        Lc1:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: fe2.t5.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
