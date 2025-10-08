package com.tencent.mm.plugin.offline;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mars.smc.IDKey;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tenpay.ndk.CertUtil;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes10.dex */
public class a0 implements u0 {

    /* renamed from: g */
    public y f143648g;

    /* renamed from: d */
    public boolean f143645d = false;

    /* renamed from: e */
    public int f143646e = 0;

    /* renamed from: f */
    public final q3 f143647f = new q3();

    /* renamed from: h */
    public final z f143649h = new z(this, null);

    /* renamed from: i */
    public final int f143650i = 14400000;

    /* renamed from: m */
    public final e4 f143651m = new e4(new w(this), false);

    public a0() {
        long j16;
        try {
            com.tencent.mm.wallet_core.model.g.c().f(a3.f181960a);
        } catch (Exception e16) {
            m2.e("MicroMsg.OfflineTokensMgr", "NO MPERMISSION for READ_PHONE_STATE:%s.", e16);
        }
        j1.i();
        j1.n().f345592b.a(385, this);
        String strMa = c0.da().ma(196649);
        if (TextUtils.isEmpty(strMa) || !pd3.l.j(strMa)) {
            m2.j("MicroMsg.OfflineTokensMgr", "genInitInterval: update_interval is empty or is not number,update token", null);
        } else {
            String strMa2 = c0.da().ma(196632);
            m2.j("MicroMsg.OfflineTokensMgr", "genInitInterval: token is not over update interval,lastUpdate is " + strMa2, null);
            long jLongValue = Long.valueOf(strMa).longValue();
            if (!TextUtils.isEmpty(strMa2)) {
                long jLongValue2 = Long.valueOf(strMa2).longValue();
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                m2.j("MicroMsg.OfflineTokensMgr", "genInitInterval token is not over update interval,curTime = " + jCurrentTimeMillis + ";", null);
                j16 = jLongValue - (jCurrentTimeMillis - jLongValue2);
                m2.j("MicroMsg.OfflineTokensMgr", "autoPusher startTimer interval=" + j16, null);
                long j17 = j16 * 1000;
                this.f143651m.c(j17, j17);
            }
            m2.j("MicroMsg.OfflineTokensMgr", "genInitInterval lastUpdate is empty, update token", null);
        }
        j16 = 1;
        m2.j("MicroMsg.OfflineTokensMgr", "autoPusher startTimer interval=" + j16, null);
        long j172 = j16 * 1000;
        this.f143651m.c(j172, j172);
    }

    public void a(int i16, int i17) {
        if (pd3.l.i()) {
            m2.j("MicroMsg.OfflineTokensMgr", "offline kinda enable, update offline token in kinda", null);
            ((mq4.p) n0.c(mq4.p.class)).updateOfflinePayTokenFromScene(i16);
        } else if (w4.s(a3.f181960a) && pd3.l.k()) {
            m2.j("MicroMsg.OfflineTokensMgr", "onNotify return false, token is invalid, do doNetSceneToken", null);
            b(i16, i17);
        }
    }

    public void b(int i16, int i17) {
        if (this.f143645d) {
            return;
        }
        if (nd3.b.f310273n) {
            m2.s("MicroMsg.OfflineTokensMgr", "is doing setofflinepayment", null);
            return;
        }
        this.f143645d = true;
        nd3.l lVar = new nd3.l("" + (System.currentTimeMillis() / 1000), i16, i17);
        j1.i();
        j1.n().f345592b.g(lVar);
        boolean z16 = com.tencent.mm.app.x.INSTANCE.f51246n;
        boolean zS = w4.s(a3.f181960a);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(14163, 4, Integer.valueOf(!z16 ? 1 : 0), Integer.valueOf(zS ? 1 : 0), 0, Integer.valueOf(i16), Integer.valueOf(c0.f143653m ? 1 : 0));
        ArrayList arrayList = new ArrayList();
        IDKey iDKey = new IDKey();
        iDKey.SetID(135);
        iDKey.SetValue(1L);
        iDKey.SetKey(zS ? 36 : 37);
        arrayList.add(iDKey);
        IDKey iDKey2 = new IDKey();
        iDKey2.SetID(135);
        iDKey2.SetValue(1L);
        iDKey2.SetKey(z16 ? 38 : 39);
        arrayList.add(iDKey2);
        IDKey iDKey3 = new IDKey();
        iDKey3.SetID(135);
        iDKey3.SetValue(1L);
        iDKey3.SetKey(c0.f143653m ? 40 : 41);
        arrayList.add(iDKey3);
        if (i16 == 2) {
            IDKey iDKey4 = new IDKey();
            iDKey4.SetID(135);
            iDKey4.SetValue(1L);
            iDKey4.SetKey(c0.f143653m ? 42 : 43);
            arrayList.add(iDKey4);
            IDKey iDKey5 = new IDKey();
            iDKey5.SetID(135);
            iDKey5.SetValue(1L);
            iDKey5.SetKey(z16 ? 44 : 45);
            arrayList.add(iDKey5);
            IDKey iDKey6 = new IDKey();
            iDKey6.SetID(135);
            iDKey6.SetValue(1L);
            iDKey6.SetKey(zS ? 46 : 47);
            arrayList.add(iDKey6);
        } else if (i16 == 6) {
            IDKey iDKey7 = new IDKey();
            iDKey7.SetID(135);
            iDKey7.SetValue(1L);
            iDKey7.SetKey(c0.f143653m ? 48 : 49);
            arrayList.add(iDKey7);
            IDKey iDKey8 = new IDKey();
            iDKey8.SetID(135);
            iDKey8.SetValue(1L);
            iDKey8.SetKey(z16 ? 50 : 51);
            arrayList.add(iDKey8);
            IDKey iDKey9 = new IDKey();
            iDKey9.SetID(135);
            iDKey9.SetValue(1L);
            iDKey9.SetKey(zS ? 52 : 53);
            arrayList.add(iDKey9);
        } else if (i16 == 6) {
            IDKey iDKey10 = new IDKey();
            iDKey10.SetID(135);
            iDKey10.SetValue(1L);
            iDKey10.SetKey(z16 ? 54 : 55);
            arrayList.add(iDKey10);
        }
        g0Var.j(arrayList, true, false);
    }

    public void c(int i16, int i17) {
        if (d(true) > 2) {
            this.f143647f.postDelayed(new x(this, i16, i17), 3000L);
        } else {
            b(i16, i17);
        }
    }

    public int d(boolean z16) {
        String strMa = c0.da().ma(196617);
        com.tencent.mm.wallet_core.model.g.c().getClass();
        int tokenCount = CertUtil.getInstance().getTokenCount(strMa);
        m2.j("MicroMsg.OfflineTokensMgr", "offline tokens count:" + tokenCount, null);
        return tokenCount;
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean e(boolean r17) {
        /*
            r16 = this;
            r0 = r16
            boolean r1 = pd3.l.i()
            r2 = 1
            r3 = 0
            java.lang.String r4 = "MicroMsg.OfflineTokensMgr"
            if (r1 == 0) goto L1d
            java.lang.String r1 = "enable kinda, check ifneed update token in kinda"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            java.lang.Class<mq4.p> r1 = mq4.p.class
            bv4.m r1 = bv4.n0.c(r1)
            mq4.p r1 = (mq4.p) r1
            r1.checkIfNeedUpdateOfflinePayToken()
            return r2
        L1d:
            boolean r1 = pd3.l.k()
            r5 = 0
            if (r1 != 0) goto L2a
            java.lang.String r1 = "offline is not create!"
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r3)
            return r5
        L2a:
            int r1 = r0.d(r2)
            int r6 = com.tencent.mm.plugin.offline.c0.fa()
            r7 = 9
            if (r1 >= r6) goto L78
            int r1 = com.tencent.mm.plugin.offline.c0.fa()
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            java.lang.Object[] r1 = new java.lang.Object[]{r1}
            java.lang.String r6 = "getTokenCount < %s, do doNetSceneToken"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r6, r1)
            com.tencent.mm.wallet_core.model.g r1 = com.tencent.mm.wallet_core.model.g.c()
            int r1 = r1.d()
            if (r1 == 0) goto L68
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "getTokenCount occurs error, the error is "
            r2.<init>(r6)
            r2.append(r1)
            java.lang.String r1 = ", don't  doNetSceneToken"
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r4, r1, r3)
            return r5
        L68:
            java.lang.String r1 = "getTokenCount is success! do doNetSceneToken"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            r1 = 2
            if (r17 == 0) goto L74
            r0.c(r1, r7)
            goto L77
        L74:
            r0.c(r1, r1)
        L77:
            return r2
        L78:
            com.tencent.mm.plugin.offline.c0 r1 = com.tencent.mm.plugin.offline.c0.da()
            r6 = 196632(0x30018, float:2.7554E-40)
            java.lang.String r1 = r1.ma(r6)
            boolean r6 = android.text.TextUtils.isEmpty(r1)
            if (r6 == 0) goto L8a
            goto La5
        L8a:
            int r6 = pd3.l.g()
            long r8 = (long) r6
            java.lang.Long r1 = java.lang.Long.valueOf(r1)
            long r10 = r1.longValue()
            long r12 = java.lang.System.currentTimeMillis()
            r14 = 1000(0x3e8, double:4.94E-321)
            long r12 = r12 / r14
            long r12 = r12 - r10
            int r1 = (r12 > r8 ? 1 : (r12 == r8 ? 0 : -1))
            if (r1 < 0) goto La5
            r1 = r2
            goto La6
        La5:
            r1 = r5
        La6:
            if (r1 == 0) goto Lb8
            java.lang.String r1 = "WalletOfflineUtil.isTokenOverUpdateInterval() return false, token is over update_interval, do doNetSceneToken"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r1, r3)
            r1 = 5
            if (r17 == 0) goto Lb4
            r0.b(r1, r7)
            goto Lb7
        Lb4:
            r0.b(r1, r1)
        Lb7:
            return r2
        Lb8:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.a0.e(boolean):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x00f0  */
    @Override // com.tencent.mm.modelbase.u0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onSceneEnd(int r18, int r19, java.lang.String r20, com.tencent.mm.modelbase.n1 r21) {
        /*
            Method dump skipped, instructions count: 323
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.offline.a0.onSceneEnd(int, int, java.lang.String, com.tencent.mm.modelbase.n1):void");
    }
}
