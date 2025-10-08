package com.tencent.mm.plugin.finder.extension.reddot;

import com.tencent.rtmp.TXLiveConstants;
import nt0.kc;
import wq4.kr2;
import wq4.lk2;

/* loaded from: classes9.dex */
public final class w9 implements pp2.g9 {

    /* renamed from: a */
    public final pp2.z8 f100192a;

    public w9(pp2.z8 manager) {
        kotlin.jvm.internal.o.g(manager, "manager");
        this.f100192a = manager;
    }

    public void a() {
        pp2.z8 z8Var = this.f100192a;
        if (z8Var.I0("NearbyPeopleFooterprintClear") != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "addNearbyFootRedDot: duplicate red dot", null);
            return;
        }
        lk2 lk2Var = new lk2();
        lk2Var.f404138h = String.valueOf(kc.c());
        lk2Var.f404134d = 300000;
        lk2Var.f404135e = 1014;
        kr2 kr2Var = new kr2();
        kr2Var.f403372d = 101;
        kr2Var.f403376h = 2;
        kr2Var.f403377i = "NearbyEntrance";
        lk2Var.f404137g.add(kr2Var);
        kr2 kr2Var2 = new kr2();
        kr2Var2.f403372d = 101;
        kr2Var2.f403376h = 2;
        kr2Var2.f403378m = "NearbyEntrance";
        kr2Var2.f403377i = "NearbyPeopleTab";
        lk2Var.f404137g.add(kr2Var2);
        kr2 kr2Var3 = new kr2();
        kr2Var3.f403372d = 101;
        kr2Var3.f403376h = 1;
        kr2Var3.f403378m = "NearbyPeopleTab";
        kr2Var3.f403377i = "NearbyPeopleFooterprintClear";
        lk2Var.f404137g.add(kr2Var3);
        z8Var.D0(lk2Var, "addNearByFootRedDot");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() {
        /*
            Method dump skipped, instructions count: 276
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.w9.b():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0039  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c() {
        /*
            r12 = this;
            k12.b r0 = k12.b.f285577e
            java.lang.String r0 = r0.m0()
            boolean r0 = com.tencent.mm.sdk.platformtools.x8.K0(r0)
            r1 = 1
            r0 = r0 ^ r1
            rg0.b0 r2 = rg0.j1.u()
            com.tencent.mm.storage.r2 r2 = r2.d()
            com.tencent.mm.storage.y2 r3 = com.tencent.mm.storage.y2.USERINFO_FINDER_LOCAL_RED_DOT_INT_SYNC
            int r4 = r12.d()
            int r2 = r2.r(r3, r4)
            java.lang.Class<dz0.w6> r4 = dz0.w6.class
            bv4.m r4 = bv4.n0.c(r4)
            dz0.w6 r4 = (dz0.w6) r4
            boolean r4 = r4.Dg()
            r5 = 0
            if (r4 == 0) goto L39
            r6 = r2 & 2
            if (r6 <= 0) goto L33
            r6 = r1
            goto L34
        L33:
            r6 = r5
        L34:
            if (r6 == 0) goto L39
            if (r0 != 0) goto L39
            goto L3a
        L39:
            r1 = r5
        L3a:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r6 = "[isShowLocalRedDot] ret="
            r5.<init>(r6)
            r5.append(r1)
            java.lang.String r6 = " hasPostEntry="
            r5.append(r6)
            r5.append(r4)
            java.lang.String r4 = " local="
            r5.append(r4)
            r5.append(r2)
            java.lang.String r2 = " hasCreatedIdentity="
            r5.append(r2)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            java.lang.String r2 = "Finder.RedDotTransform"
            r5 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
            if (r1 == 0) goto La7
            rg0.b0 r0 = rg0.j1.u()
            com.tencent.mm.storage.r2 r0 = r0.d()
            int r1 = r12.d()
            int r0 = r0.r(r3, r1)
            r1 = r0 & (-3)
            if (r1 == r0) goto L8b
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            java.lang.Integer r7 = java.lang.Integer.valueOf(r1)
            r6.x(r3, r7)
        L8b:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r6 = "[setLocalRedDot] flag=2 unset=true newLocal="
            r3.<init>(r6)
            r3.append(r1)
            r3.append(r4)
            r3.append(r0)
            java.lang.String r0 = r3.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
            java.lang.String r0 = "[transformPostRedDot] done"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
        La7:
            com.tencent.mm.plugin.finder.storage.a20 r0 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            oh5.g r0 = com.tencent.mm.plugin.finder.storage.a20.f119180q1
            oh5.n r0 = (oh5.n) r0
            java.lang.Object r0 = r0.getValue()
            o32.g r0 = (o32.g) r0
            java.lang.Object r0 = r0.p()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r0 == 0) goto Lce
            pp2.z8 r6 = r12.f100192a
            r7 = -1
            r8 = 0
            r9 = 0
            r10 = 6
            r11 = 0
            pp2.z8.y(r6, r7, r8, r9, r10, r11)
            java.lang.String r0 = "[checkPostRedDot] clear TIMELINE_CAMERA"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r5)
        Lce:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.w9.c():void");
    }

    public final int d() {
        int iR = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LOCAL_RED_DOT_INT_SYNC, -1);
        if (iR == -1) {
            return (!((dz0.w6) bv4.n0.c(dz0.w6.class)).Dg() || (com.tencent.mm.sdk.platformtools.x8.K0(k12.b.f285577e.m0()) ^ true)) ? 0 : 2;
        }
        return iR;
    }

    public final void e() {
        ra raVarI0 = this.f100192a.I0("FinderEntrance");
        if (raVarI0 != null && raVarI0.field_ctrInfo.f404135e == -1) {
            kr2 kr2VarP0 = raVarI0.P0("FinderEntrance");
            Integer numValueOf = kr2VarP0 != null ? Integer.valueOf(kr2VarP0.f403376h) : null;
            if (numValueOf != null && numValueOf.intValue() == 2) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "[checkPostRedDot] has old post red dot, ret=" + pp2.z8.y(this.f100192a, -1, null, null, 6, null), null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "[checkPostRedDot] has old fav red dot, ret=" + pp2.z8.y(this.f100192a, 1001, null, null, 6, null), null);
        pp2.z8 z8Var = this.f100192a;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_POSTER_CENTER_REDDOT_CLEAR_BOOLEAN_SYNC;
        Object objM = r2VarD.m(y2Var, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        if (((Boolean) objM).booleanValue()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTransform", "clearOldVersionRedDot " + pp2.z8.y(z8Var, 1000, null, null, 6, null) + ", " + pp2.z8.y(z8Var, TXLiveConstants.PUSH_EVT_ROOM_OUT, null, null, 6, null), null);
        rg0.j1.u().d().x(y2Var, Boolean.TRUE);
    }
}
