package h72;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;

/* loaded from: classes3.dex */
public final class h0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiveRoomControllerStore f259646d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(LiveRoomControllerStore liveRoomControllerStore) {
        super(0);
        this.f259646d = liveRoomControllerStore;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0062  */
    @Override // di5.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object invoke() {
        /*
            r10 = this;
            com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore r0 = r10.f259646d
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
            if (r1 == 0) goto L9d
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
            zd2.x0 r2 = r1.W3()
            boolean r2 = r2.N3()
            if (r2 != 0) goto L4c
            goto L28
        L4c:
            md2.k4 r2 = md2.k4.f304092a
            boolean r2 = r2.B1()
            if (r2 != 0) goto L66
            ei0.v0 r2 = r1.D3()
            if (r2 == 0) goto L62
            boolean r2 = r2.V()
            r4 = 1
            if (r2 != r4) goto L62
            goto L63
        L62:
            r4 = 0
        L63:
            if (r4 != 0) goto L66
            goto L28
        L66:
            ae2.g r2 = r1.e4()
            kotlinx.coroutines.flow.e3 r2 = r2.A
            kotlinx.coroutines.flow.g3 r2 = (kotlinx.coroutines.flow.g3) r2
            java.lang.Object r2 = r2.getValue()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L28
            java.lang.Object r2 = ph5.n0.X(r2)
            wq4.sq1 r2 = (wq4.sq1) r2
            if (r2 == 0) goto L28
            ae2.g r4 = r1.e4()
            boolean r4 = r4.G3(r2)
            if (r4 == 0) goto L8c
            r4 = 2
            n92.a.c0(r1, r2, r3, r4, r3)
        L8c:
            r5 = 0
            r6 = 0
            r82.h1 r7 = new r82.h1
            r7.<init>(r1, r2, r3)
            r8 = 3
            r9 = 0
            r4 = r1
            kotlinx.coroutines.q2 r2 = ld2.u.d(r4, r5, r6, r7, r8, r9)
            r1.f343279y = r2
            goto L28
        L9d:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: h72.h0.invoke():java.lang.Object");
    }
}
