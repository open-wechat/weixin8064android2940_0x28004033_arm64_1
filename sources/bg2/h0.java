package bg2;

import com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$createFeedLoader$1;

/* loaded from: classes9.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ v0 f15528d;

    /* renamed from: e */
    public final /* synthetic */ NearbyLivePresenter$createFeedLoader$1 f15529e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(v0 v0Var, NearbyLivePresenter$createFeedLoader$1 nearbyLivePresenter$createFeedLoader$1) {
        super(1);
        this.f15528d = v0Var;
        this.f15529e = nearbyLivePresenter$createFeedLoader$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x003c  */
    @Override // di5.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke(java.lang.Object r14) throws org.json.JSONException {
        /*
            r13 = this;
            com.tencent.mm.plugin.finder.feed.model.internal.IResponse r14 = (com.tencent.mm.plugin.finder.feed.model.internal.IResponse) r14
            java.lang.String r0 = "it"
            kotlin.jvm.internal.o.g(r14, r0)
            int r0 = r14.getPullType()
            r1 = 0
            bg2.v0 r2 = r13.f15528d
            r3 = 1
            if (r0 != r3) goto L8f
            wq4.i52 r0 = r2.f15648n
            r4 = 6
            if (r0 == 0) goto L24
            java.util.LinkedList r0 = r0.getList(r4)
            if (r0 == 0) goto L24
            int r0 = r0.size()
            if (r0 != r3) goto L24
            r0 = r3
            goto L25
        L24:
            r0 = r1
        L25:
            if (r0 != 0) goto L3c
            wq4.i52 r0 = r2.f15648n
            if (r0 == 0) goto L39
            java.util.LinkedList r0 = r0.getList(r4)
            if (r0 == 0) goto L39
            int r0 = r0.size()
            if (r0 != 0) goto L39
            r0 = r3
            goto L3a
        L39:
            r0 = r1
        L3a:
            if (r0 == 0) goto L8f
        L3c:
            wq4.i52 r0 = r2.f15648n
            if (r0 == 0) goto L4d
            java.util.LinkedList r0 = r0.getList(r4)
            if (r0 == 0) goto L4d
            java.lang.Object r0 = ph5.n0.X(r0)
            wq4.i52 r0 = (wq4.i52) r0
            goto L4e
        L4d:
            r0 = 0
        L4e:
            d05.u r4 = d05.u.f207372a
            java.lang.Class<dz0.w6> r5 = dz0.w6.class
            d05.v r4 = r4.e(r5)
            java.lang.Class<to2.q2> r5 = to2.q2.class
            androidx.lifecycle.c1 r4 = r4.a(r5)
            java.lang.String r5 = "get(...)"
            kotlin.jvm.internal.o.f(r4, r5)
            to2.q2 r4 = (to2.q2) r4
            wq4.i52 r5 = r2.f15648n
            java.lang.String r0 = r4.A3(r5, r0)
            if (r0 == 0) goto L8f
            java.util.List r5 = r14.getIncrementList()
            if (r5 == 0) goto L8f
            boolean r6 = r5.isEmpty()
            r6 = r6 ^ r3
            if (r6 == 0) goto L8f
            java.util.HashMap r4 = r4.f366342h
            to2.o2 r12 = new to2.o2
            r7 = 0
            long r8 = java.lang.System.currentTimeMillis()
            r10 = 1
            r11 = 0
            r6 = r12
            r6.<init>(r7, r8, r10, r11)
            java.util.ArrayList r6 = r12.f366323a
            r6.addAll(r5)
            r4.put(r0, r12)
        L8f:
            int r0 = r14.getPullType()
            if (r0 == 0) goto L9b
            int r0 = r14.getPullType()
            if (r0 != r3) goto Lc3
        L9b:
            androidx.fragment.app.Fragment r0 = r2.f15647m
            boolean r2 = r0 instanceof com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment
            if (r2 == 0) goto Lae
            java.lang.String r2 = "null cannot be cast to non-null type com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment"
            kotlin.jvm.internal.o.e(r0, r2)
            com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment r0 = (com.tencent.mm.plugin.finder.nearby.base.AbsNearByFragment) r0
            java.lang.String r0 = r0.X()
            goto Lb0
        Lae:
            java.lang.String r0 = ""
        Lb0:
            com.tencent.mm.plugin.finder.extension.reddot.p9 r2 = com.tencent.mm.plugin.finder.extension.reddot.q9.f100003a
            com.tencent.mm.plugin.finder.nearby.live.NearbyLivePresenter$createFeedLoader$1 r4 = r13.f15529e
            wq4.al2 r4 = r4.getContextObj()
            int r14 = r14.getPullType()
            if (r14 != 0) goto Lbf
            r1 = r3
        Lbf:
            r14 = 2
            r2.l(r14, r4, r1, r0)
        Lc3:
            oh5.f0 r14 = oh5.f0.f319900a
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: bg2.h0.invoke(java.lang.Object):java.lang.Object");
    }
}
