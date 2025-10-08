package com.tencent.mm.app;

import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import tq4.lf;

/* loaded from: classes11.dex */
public final class PatchProfile extends xn.d {

    /* renamed from: b, reason: collision with root package name */
    public static final String f50623b = com.tencent.mm.sdk.platformtools.a3.f181961b + ":patch";

    @Override // xn.d
    public void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.booter.s sVarB = com.tencent.mm.booter.s.b(this.f425453a.getBaseContext());
        try {
            int iIntValue = Integer.decode(sVarB.d(".com.tencent.mm.debug.log.setversion")).intValue();
            lf.b(iIntValue);
            Integer.toHexString(iIntValue);
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PatchDebugger", "no debugger was got", null);
        }
        try {
            String strD = sVarB.d(".com.tencent.mm.debug.log.setapilevel");
            if (!x8.K0(strD)) {
                vn.q.f384892a = "android-" + strD;
                vn.q.f384896e = "android-" + strD;
                vn.q.f384897f = "" + strD;
                v9.f182559a = strD;
                int i16 = lf.f366620a;
            }
        } catch (Exception unused2) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PatchDebugger", "no debugger was got", null);
        }
        try {
            lf.f366625f = Integer.decode(sVarB.d(".com.tencent.mm.debug.log.setuin")).intValue();
        } catch (Exception unused3) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PatchDebugger", "no debugger was got", null);
        }
        try {
            boolean zM1 = x8.m1(sVarB.a(".com.tencent.mm.debug.report.debugmodel"), false);
            boolean zM12 = x8.m1(sVarB.a(".com.tencent.mm.debug.report.kvstat"), false);
            x8.m1(sVarB.a(".com.tencent.mm.debug.report.clientpref"), false);
            x8.m1(sVarB.a(".com.tencent.mm.debug.report.useraction"), false);
            rl3.a.f346852a = zM1;
            rl3.a.f346853b = zM12;
        } catch (Exception unused4) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PatchDebugger", "no debugger was got", null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PatchProfile", "patchsprofile try to init hotpatch plugin", null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PatchProfile", "start time check patchsprofile use time = " + (System.currentTimeMillis() - jCurrentTimeMillis), null);
    }

    public String toString() {
        return f50623b;
    }
}
