package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.database.Cursor;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mmkv.MMKV;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes4.dex */
public final class nc extends jj4.a {

    /* renamed from: d, reason: collision with root package name */
    public static final nc f176276d = new nc();

    @Override // gj4.q2
    public boolean a(gj4.j env, gj4.y2 msg) {
        androidx.lifecycle.c1 c1VarA;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiSnsPostSafeVerify", "handleMsg", null);
        ((q90.t4) ((r90.p4) bv4.n0.c(r90.p4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("changePostSecurityPass", "com.tencent.mm.feature.sns.SnsFeatureService");
        SnsMethodCalculate.markStartTimeMs("changePostSecurityPassStatus", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        StringBuilder sb6 = new StringBuilder("changePostSecurityPassStatus >> ");
        SnsInfo snsInfo = az3.c.f10472b;
        sb6.append(snsInfo != null ? snsInfo.getLocalid() : null);
        sb6.append(' ');
        SnsInfo snsInfo2 = az3.c.f10472b;
        sb6.append(snsInfo2 != null ? Integer.valueOf(snsInfo2.getCreateTime()) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", sb6.toString(), null);
        SnsInfo snsInfo3 = az3.c.f10472b;
        int createTime = (snsInfo3 != null ? snsInfo3.getCreateTime() : (int) (System.currentTimeMillis() / 1000)) - MMKV.ExpireInMonth;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", "changePostSecurityPassStatus endTime: " + createTime, null);
        az3.c.f10474d = true;
        if (createTime > 0) {
            int i16 = com.tencent.mm.plugin.sns.model.s5.f154916d;
            SnsMethodCalculate.markStartTimeMs("getSnsInfoDieWithTimeLimit", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            ArrayList arrayList = new ArrayList();
            com.tencent.mm.plugin.sns.storage.a2 a2VarIc = com.tencent.mm.plugin.sns.model.l4.ic();
            a2VarIc.getClass();
            SnsMethodCalculate.markStartTimeMs("getTimeLineErrorWithLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            StringBuilder sb7 = new StringBuilder("select *,rowid from SnsInfo  where  (sourceType & 2 != 0 )  AND ");
            a2VarIc.C3();
            sb7.append(com.tencent.mm.plugin.sns.storage.a2.f156206u);
            sb7.append(" AND  (snsId = 0  )  AND createTime >=  ");
            sb7.append(createTime);
            Cursor cursorJ = a2VarIc.f156212d.j(sb7.toString(), null);
            SnsMethodCalculate.markEndTimeMs("getTimeLineErrorWithLimit", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
            if (cursorJ.getCount() == 0) {
                cursorJ.close();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "getSnsInfoDieWithTimeLimit limitTime: %d size is 0", Integer.valueOf(createTime));
                SnsMethodCalculate.markEndTimeMs("getSnsInfoDieWithTimeLimit", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            } else {
                if (cursorJ.moveToFirst()) {
                    do {
                        SnsInfo snsInfo4 = new SnsInfo();
                        snsInfo4.convertFrom(cursorJ);
                        arrayList.add(snsInfo4);
                    } while (cursorJ.moveToNext());
                }
                cursorJ.close();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsInfoStorageLogic", "getSnsInfoDieWithTimeLimit limitTime: %d size is %d", Integer.valueOf(createTime), Integer.valueOf(arrayList.size()));
                SnsMethodCalculate.markEndTimeMs("getSnsInfoDieWithTimeLimit", "com.tencent.mm.plugin.sns.model.SnsInfoStorageLogic");
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", "changePostSecurityPassStatus >> dieListSize: %d", Integer.valueOf(arrayList.size()));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                SnsInfo snsInfo5 = (SnsInfo) it.next();
                boolean zIsSecurityNeedVerifyDieItem = snsInfo5.isSecurityNeedVerifyDieItem();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", "changePostSecurityPassStatus >> foreach: " + snsInfo5.getLocalid() + " isSecurityNeedVerify: " + zIsSecurityNeedVerifyDieItem, null);
                if (zIsSecurityNeedVerifyDieItem) {
                    snsInfo5.setSecurityVerifyPass();
                    com.tencent.mm.plugin.sns.model.l4.ic().Q4(snsInfo5.localid, snsInfo5);
                    synchronized (ug0.k.f372755i) {
                        rg0.j1.b().c();
                        if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                            throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                        }
                        c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
                    }
                    ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).V3(snsInfo5.localid, kt4.b.f294021d);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("changePostSecurityPassStatus", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        SnsMethodCalculate.markEndTimeMs("changePostSecurityPass", "com.tencent.mm.feature.sns.SnsFeatureService");
        env.f247399d.c(msg.f247558c, msg.f247564i + ":ok", null);
        return true;
    }

    @Override // gj4.q2
    public int b() {
        return 509;
    }

    @Override // gj4.q2
    public String c() {
        return "passSecurityVerification";
    }
}
