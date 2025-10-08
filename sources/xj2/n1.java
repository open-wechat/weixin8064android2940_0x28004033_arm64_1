package xj2;

import com.tencent.mm.plugin.finder.storage.f40;
import oe2.p4;
import wq4.ps;
import wq4.q04;
import wq4.vz1;

/* loaded from: classes3.dex */
public final class n1 {

    /* renamed from: a */
    public static final n1 f424198a = new n1();

    public final p4 a(String replayUrl, String str) {
        kotlin.jvm.internal.o.g(replayUrl, "replayUrl");
        q04 q04Var = new q04();
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        q04Var.set(0, replayUrl);
        if (str == null || str.length() == 0) {
            str = rj.k.e(q04Var.getString(0));
        }
        q04Var.set(9, str);
        return new p4(q04Var, f40.f119623g, "xV0", 0, 0, null, false, null, 248, null);
    }

    public final String b(int i16) {
        xi0.l lVar = xi0.m.f423963a;
        return i16 >= 3600 ? xi0.l.a(lVar, i16, ":", true, false, false, 24, null) : xi0.l.a(lVar, i16, ":", false, false, false, 24, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void c(xd2.m r13, int r14) {
        /*
            r12 = this;
            java.lang.String r0 = "liveData"
            kotlin.jvm.internal.o.g(r13, r0)
            cl2.k r0 = cl2.k.f24702a
            com.tencent.mm.live.api.LiveConfig r1 = r13.f422690d
            long r1 = r1.f64551s
            com.tencent.mm.plugin.finder.storage.FinderItem r0 = r0.h(r1)
            r1 = 0
            if (r0 == 0) goto L17
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.getFinderObject()
            goto L18
        L17:
            r0 = r1
        L18:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "#replay_data#finderObject from cache:"
            r2.<init>(r3)
            qd2.a r3 = qd2.a.f335566a
            r10 = -1
            java.lang.String r4 = r3.x(r0, r10)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            java.lang.String r11 = "recoverFromLiveConfig"
            com.tencent.mm.sdk.platformtools.m2.j(r11, r2, r1)
            if (r0 == 0) goto L54
            wq4.jp1 r5 = r0.getLiveInfo()
            if (r5 == 0) goto L45
            java.lang.String r6 = "recoverFromLiveConfig"
            r7 = 0
            r8 = 2
            r9 = 0
            r4 = r3
            java.lang.String r2 = qd2.a.i(r4, r5, r6, r7, r8, r9)
            goto L46
        L45:
            r2 = r1
        L46:
            if (r2 == 0) goto L51
            int r2 = r2.length()
            if (r2 != 0) goto L4f
            goto L51
        L4f:
            r2 = 0
            goto L52
        L51:
            r2 = 1
        L52:
            if (r2 == 0) goto L6f
        L54:
            xd2.l r0 = xd2.m.f422689r
            com.tencent.mm.protocal.protobuf.FinderObject r0 = r0.b(r13)
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "#replay_data#finderObject from static data:"
            r2.<init>(r4)
            java.lang.String r4 = r3.x(r0, r10)
            r2.append(r4)
            java.lang.String r2 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.j(r11, r2, r1)
        L6f:
            r3.v(r13, r0, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: xj2.n1.c(xd2.m, int):void");
    }

    public final String d(vz1 vz1Var, ps cdnInfo) {
        String strE;
        kotlin.jvm.internal.o.g(cdnInfo, "cdnInfo");
        if (vz1Var == null || vz1Var.getLong(3) == 0) {
            strE = rj.k.e(cdnInfo.f407593e);
        } else {
            strE = ah0.v.t(vz1Var.getLong(3)) + '_' + cdnInfo.f407598m + '_' + cdnInfo.f407595g;
        }
        return "finder_live_" + strE;
    }
}
