package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class g0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259644d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f259644d = liveRoomControllerStore;
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0028 A[SYNTHETIC] */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r7 = this;
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r0 = r7.f259644d
            java.util.HashSet r0 = r0.getControllers()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            java.util.Iterator r0 = r0.iterator()
        Lf:
            boolean r2 = r0.hasNext()
            if (r2 == 0) goto L24
            java.lang.Object r2 = r0.next()
            r3 = r2
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r3 = (com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController) r3
            boolean r3 = r3 instanceof h72.f0
            if (r3 == 0) goto Lf
            r1.add(r2)
            goto Lf
        L24:
            java.util.Iterator r0 = r1.iterator()
        L28:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lb7
            java.lang.Object r1 = r0.next()
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController r1 = (com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController) r1
            boolean r2 = r1 instanceof h72.f0
            r3 = 0
            if (r2 == 0) goto L3c
            h72.f0 r1 = (h72.f0) r1
            goto L3d
        L3c:
            r1 = r3
        L3d:
            if (r1 == 0) goto L28
            r82.o2 r1 = (r82.o2) r1
            java.lang.String r2 = "FinderLiveKTVSingController"
            java.lang.String r4 = "onCallOff"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r4, r3)
            kotlinx.coroutines.q2 r2 = r1.f343279y
            r4 = 1
            if (r2 == 0) goto L50
            kotlinx.coroutines.o2.a(r2, r3, r4, r3)
        L50:
            zd2.x0 r2 = r1.W3()
            boolean r2 = r2.N3()
            if (r2 != 0) goto L5b
            goto L28
        L5b:
            md2.k4 r2 = md2.k4.f304092a
            boolean r2 = r2.B1()
            r5 = 0
            if (r2 != 0) goto L76
            ei0.v0 r2 = r1.D3()
            if (r2 == 0) goto L72
            boolean r2 = r2.V()
            if (r2 != r4) goto L72
            r2 = r4
            goto L73
        L72:
            r2 = r5
        L73:
            if (r2 != 0) goto L76
            goto L28
        L76:
            ae2.g r2 = r1.e4()
            kotlinx.coroutines.flow.e3 r2 = r2.A
            kotlinx.coroutines.flow.g3 r2 = (kotlinx.coroutines.flow.g3) r2
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L28
            java.lang.Object r2 = ph5.n0.X(r2)
            wq4.sq1 r2 = (wq4.sq1) r2
            if (r2 == 0) goto L28
            ae2.g r6 = r1.e4()
            boolean r6 = r6.G3(r2)
            if (r6 == 0) goto L28
            ae2.g r6 = r1.e4()
            ae2.i r6 = r6.f2613n
            if (r6 == 0) goto Lae
            wq4.pz3 r6 = r6.f2629c
            if (r6 == 0) goto Laa
            boolean r6 = r6.f407825o
            if (r6 != r4) goto Laa
            r6 = r4
            goto Lab
        Laa:
            r6 = r5
        Lab:
            if (r6 != r4) goto Lae
            goto Laf
        Lae:
            r4 = r5
        Laf:
            if (r4 == 0) goto L28
            r4 = 2
            n92.a.D1(r1, r2, r3, r4, r3)
            goto L28
        Lb7:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h72.g0.invoke():java.lang.Object");
    }
}
