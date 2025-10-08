package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.autogen.events.SnsNewSyncObjectEvent;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.sdk.platformtools.x8;
import wq4.b20;

/* loaded from: classes4.dex */
public class y2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ b20 f155028d;

    /* renamed from: e */
    public final /* synthetic */ a3 f155029e;

    public y2(a3 a3Var, b20 b20Var) {
        this.f155029e = a3Var;
        this.f155028d = b20Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        boolean z16;
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1$1");
        a3 a3Var = this.f155029e;
        b3 b3Var = a3Var.f154262a;
        c3 c3Var = b3Var.f154282c;
        b20 b20Var = this.f155028d;
        com.tencent.mm.sdk.platformtools.q3 q3Var = b3Var.f154281b;
        c3Var.getClass();
        SnsMethodCalculate.markStartTimeMs("processSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
        try {
            SnsObject snsObject = (SnsObject) new SnsObject().parseFrom(b20Var.f395257e.f405660f.g());
            String str = new String(snsObject.ObjectDesc.f405660f.g());
            boolean z17 = str.indexOf("<contentStyle><![CDATA[1]]></contentStyle>") >= 0 || str.indexOf("<contentStyle>1</contentStyle>") >= 0;
            StringBuilder sb6 = new StringBuilder("snsSync ");
            boolean z18 = z17;
            sb6.append(snsObject.Id);
            sb6.append(" ");
            sb6.append(pw3.x0.t0(snsObject.Id));
            sb6.append(" isPhoto ");
            sb6.append(z18);
            sb6.append(" wsFeedType ");
            sb6.append(snsObject.WeiShangFeedType);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", sb6.toString(), null);
            if (z18) {
                String strT0 = pw3.x0.t0(snsObject.Id);
                com.tencent.mm.plugin.sns.storage.y1 y1VarR0 = l4.hc().R0(snsObject.Username);
                if (x8.K0(y1VarR0.field_newerIds)) {
                    l4.hc().M1(snsObject.Username, strT0);
                } else {
                    String[] strArrSplit = y1VarR0.field_newerIds.split(",");
                    boolean z19 = true;
                    for (String str2 : strArrSplit) {
                        if (strT0.equals(str2)) {
                            z19 = false;
                        }
                    }
                    for (int i17 = 0; i17 < 2 && i17 < strArrSplit.length && z19; i17++) {
                        strT0 = strT0 + "," + strArrSplit[i17];
                    }
                    if (z19) {
                        l4.hc().M1(snsObject.Username, strT0);
                    }
                }
            }
            if (l4.ic().e4(snsObject.Id)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneNewSyncAlbum", "this item has in your sns pass it", null);
                SnsMethodCalculate.markEndTimeMs("processSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                i16 = 0;
                z16 = false;
            } else {
                new SnsNewSyncObjectEvent().e();
                l4.sd().post(new w2(c3Var, snsObject, q3Var));
                SnsMethodCalculate.markEndTimeMs("processSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
                i16 = 0;
                z16 = true;
            }
        } catch (Exception e16) {
            i16 = 0;
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneNewSyncAlbum", e16, "", new Object[0]);
            SnsMethodCalculate.markEndTimeMs("processSnsObject", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync");
            z16 = false;
        }
        if (!z16) {
            a3Var.f154262a.f154281b.sendEmptyMessage(i16);
        }
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.NetSceneSnsSync$RespHandler$1$1");
    }
}
