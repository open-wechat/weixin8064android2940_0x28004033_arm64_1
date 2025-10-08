package y62;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import kotlin.coroutines.Continuation;
import wq4.jo1;
import wq4.oo1;
import wq4.v61;

/* loaded from: classes3.dex */
public final class m1 extends d72.b implements p5 {

    /* renamed from: p */
    public static final String f431228p = com.tencent.mm.plugin.finder.assist.j9.f96803d + "FallingGift/";

    /* renamed from: m */
    public final String f431229m;

    /* renamed from: n */
    public boolean f431230n;

    /* renamed from: o */
    public final g1 f431231o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m1(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f431229m = "Finder.FallingGiftAnimController";
        this.f431231o = new g1(this);
    }

    @Override // y62.p5
    public boolean K2(n5 event) {
        kotlin.jvm.internal.o.g(event, "event");
        ld2.g1 g1Var = event.f431318b;
        jo1 jo1Var = (jo1) g1Var.f297632g.getCustom(3);
        if (jo1Var == null || !g1Var.f297642t) {
            return false;
        }
        oo1 oo1Var = (oo1) jo1Var.getCustom(23);
        return (oo1Var != null ? oo1Var.getInteger(1) : 0) > 0;
    }

    public final com.tencent.mm.sdk.platformtools.r4 N3() {
        return com.tencent.mm.sdk.platformtools.r4.H("FallingGift");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x001f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object O3(java.lang.String r21, java.lang.String r22, kotlin.coroutines.Continuation r23) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.m1.O3(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0131  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object P3(wq4.jo1 r18, int r19, kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instructions count: 324
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.m1.P3(wq4.jo1, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object Q3(java.lang.String r14, int r15, long r16, kotlin.coroutines.Continuation r18) {
        /*
            r13 = this;
            r6 = r13
            r0 = r18
            boolean r1 = r0 instanceof y62.j1
            if (r1 == 0) goto L16
            r1 = r0
            y62.j1 r1 = (y62.j1) r1
            int r2 = r1.f430954h
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L16
            int r2 = r2 - r3
            r1.f430954h = r2
            goto L1b
        L16:
            y62.j1 r1 = new y62.j1
            r1.<init>(r13, r0)
        L1b:
            r7 = r1
            java.lang.Object r0 = r7.f430952f
            uh5.a r8 = uh5.a.f373049d
            int r1 = r7.f430954h
            r9 = 0
            r10 = 1
            if (r1 == 0) goto L3c
            if (r1 != r10) goto L34
            java.lang.Object r1 = r7.f430951e
            th0.q r1 = (th0.q) r1
            java.lang.Object r2 = r7.f430950d
            y62.m1 r2 = (y62.m1) r2
            kotlin.ResultKt.throwOnFailure(r0)
            goto L83
        L34:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3c:
            kotlin.ResultKt.throwOnFailure(r0)
            ei0.v0 r0 = qb2.nc.f334685c
            boolean r1 = r0 instanceof th0.q
            if (r1 == 0) goto L49
            th0.q r0 = (th0.q) r0
            r11 = r0
            goto L4a
        L49:
            r11 = r9
        L4a:
            if (r11 == 0) goto Lb1
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "[playOnce] giftImgPath:"
            r0.<init>(r1)
            r4 = r14
            r0.append(r14)
            java.lang.String r1 = ", cnt:"
            r0.append(r1)
            r3 = r15
            r0.append(r15)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = r6.f431229m
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r9)
            y62.l1 r12 = new y62.l1
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r7.f430950d = r6
            r7.f430951e = r11
            r7.f430954h = r10
            r0 = r16
            java.lang.Object r0 = kotlinx.coroutines.y3.c(r0, r12, r7)
            if (r0 != r8) goto L81
            return r8
        L81:
            r2 = r6
            r1 = r11
        L83:
            r1.getClass()
            java.lang.String r0 = "MicroMsg.LiveCore"
            java.lang.String r3 = "removeFallingGiftEffectRes"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r3, r9)
            th0.h r0 = new th0.h
            r0.<init>(r1)
            ri0.j0 r1 = r1.f221499r
            r1.t(r0)
            java.lang.String r0 = r2.f431229m
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            int r2 = r2.hashCode()
            r1.append(r2)
            java.lang.String r2 = ", playOnce finally finish!"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r0, r1, r9)
        Lb1:
            oh5.f0 r0 = oh5.f0.f319900a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.m1.Q3(java.lang.String, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // y62.p5
    public Object S(n5 n5Var, Continuation continuation) {
        Object objP3;
        oo1 oo1Var;
        jo1 jo1Var = (jo1) n5Var.f431318b.f297632g.getCustom(3);
        int integer = (jo1Var == null || (oo1Var = (oo1) jo1Var.getCustom(23)) == null) ? 0 : oo1Var.getInteger(1);
        int integer2 = n5Var.f431318b.f297632g.getInteger(1);
        StringBuilder sb6 = new StringBuilder("[playGiftEffect] giftId = ");
        sb6.append(jo1Var != null ? jo1Var.getString(0) : null);
        sb6.append(", dropBatchSize = ");
        sb6.append(integer);
        sb6.append(", comboSumSize = ");
        sb6.append(integer2);
        com.tencent.mm.sdk.platformtools.m2.j(this.f431229m, sb6.toString(), null);
        return (jo1Var == null || integer <= 0 || (objP3 = P3(jo1Var, (int) (((float) integer2) / ((float) integer)), continuation)) != uh5.a.f373049d) ? oh5.f0.f319900a : objP3;
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
        super.onLiveActivate();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
        ((ld2.e1) ((zd2.v0) business(zd2.v0.class)).f444149g).n(this.f431231o);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) {
        super.onLiveStart(v61Var);
        ((ld2.e1) ((zd2.v0) business(zd2.v0.class)).f444149g).l(this.f431231o);
    }

    @Override // y62.p5
    public void s3() {
        ei0.v0 v0Var = qb2.nc.f334685c;
        th0.q qVar = v0Var instanceof th0.q ? (th0.q) v0Var : null;
        if (qVar != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiveCore", "removeFallingGiftEffectRes", null);
            qVar.f221499r.t(new th0.h(qVar));
        }
    }
}
