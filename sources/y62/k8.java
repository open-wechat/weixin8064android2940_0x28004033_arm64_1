package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class k8 extends d72.b implements p5 {

    /* renamed from: m */
    public final String f431092m;

    /* renamed from: n */
    public boolean f431093n;

    /* renamed from: o */
    public final String f431094o;

    /* renamed from: p */
    public final e8 f431095p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k8(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431092m = "Finder.InteractiveGiftController";
        this.f431094o = "GIFT_CNT_KEY";
        this.f431095p = new e8(this);
    }

    @Override // y62.p5
    public boolean K2(n5 event) {
        kotlin.jvm.internal.o.g(event, "event");
        ld2.g1 g1Var = event.f431318b;
        jo1 jo1Var = (jo1) g1Var.f297632g.getCustom(3);
        String strA = jo1Var != null ? k92.f.f287813a.a(jo1Var) : null;
        if (jo1Var == null || !g1Var.f297637o) {
            return false;
        }
        String string = jo1Var.getString(20);
        if (string == null || string.length() == 0) {
            return false;
        }
        return !(strA == null || strA.length() == 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N3(int r6, k92.b r7, long r8, kotlin.coroutines.Continuation r10) {
        /*
            r5 = this;
            boolean r0 = r10 instanceof y62.h8
            if (r0 == 0) goto L13
            r0 = r10
            y62.h8 r0 = (y62.h8) r0
            int r1 = r0.f430810g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f430810g = r1
            goto L18
        L13:
            y62.h8 r0 = new y62.h8
            r0.<init>(r5, r10)
        L18:
            java.lang.Object r10 = r0.f430808e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f430810g
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2c
            java.lang.Object r6 = r0.f430807d
            y62.k8 r6 = (y62.k8) r6
            kotlin.ResultKt.throwOnFailure(r10)
            goto L48
        L2c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L34:
            kotlin.ResultKt.throwOnFailure(r10)
            y62.j8 r10 = new y62.j8
            r10.<init>(r5, r6, r7, r3)
            r0.f430807d = r5
            r0.f430810g = r4
            java.lang.Object r6 = kotlinx.coroutines.y3.c(r8, r10, r0)
            if (r6 != r1) goto L47
            return r1
        L47:
            r6 = r5
        L48:
            qb2.nc r7 = qb2.nc.f334681a
            ei0.v0 r7 = qb2.nc.f334685c
            if (r7 == 0) goto L51
            r7.l0()
        L51:
            java.lang.String r7 = r6.f431092m
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            int r6 = r6.hashCode()
            r8.append(r6)
            java.lang.String r6 = ", playOnce finally finish!"
            r8.append(r6)
            java.lang.String r6 = r8.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r3)
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.k8.N3(int, k92.b, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:156:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0019  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:168:0x028f -> B:170:0x0292). Please report as a decompilation issue!!! */
    @Override // y62.p5
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object S(y62.n5 r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 662
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.k8.S(y62.n5, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        ((ld2.e1) ((zd2.v0) business(zd2.v0.class)).f444149g).l(this.f431095p);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        ((ld2.e1) ((zd2.v0) business(zd2.v0.class)).f444149g).n(this.f431095p);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLivePause() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431092m, "clear interactiveGiftQueue", null);
        qb2.nc ncVar = qb2.nc.f334681a;
        ei0.v0 v0Var = qb2.nc.f334685c;
        if (v0Var != null) {
            v0Var.l0();
        }
    }

    @Override // y62.p5
    public void s3() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f431092m, "[onQueueWithoutType]", null);
        qb2.nc ncVar = qb2.nc.f334681a;
        ei0.v0 v0Var = qb2.nc.f334685c;
        if (v0Var != null) {
            v0Var.l0();
        }
    }
}
