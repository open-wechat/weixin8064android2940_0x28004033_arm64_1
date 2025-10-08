package com.tencent.mm.plugin.sns.model;

import android.util.Pair;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.io.ByteArrayOutputStream;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ck;

/* loaded from: classes4.dex */
public class j3 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f154558d;

    public j3(l3 l3Var) {
        this.f154558d = l3Var;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
        SnsMethodCalculate.markStartTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
        SnsMethodCalculate.markEndTimeMs("getCdnAuthInfo", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) throws Throwable {
        int i17;
        ck ckVar;
        boolean z17;
        SnsMethodCalculate.markStartTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
        l3 l3Var = this.f154558d;
        if (i16 == -21005) {
            String str2 = l3Var.f154634p;
            l3Var.f154633o.onSceneEnd(3, -1, "doScene failed", l3Var);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
            return 0;
        }
        if (gVar == null || gVar.field_retCode != 0) {
            if (gVar == null || gVar.field_retCode == 0) {
                if (i16 == 0) {
                    String str3 = l3Var.f154634p;
                    SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
                    return 0;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", l3Var.f154634p, Integer.valueOf(i16), fVar, gVar);
                SnsMethodCalculate.markStartTimeMs("access$700", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                l3Var.M(0);
                SnsMethodCalculate.markEndTimeMs("access$700", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                l3Var.f154633o.onSceneEnd(3, -1, "doScene failed", l3Var);
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
                return 0;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", l3Var.f154634p, Integer.valueOf(i16), fVar, gVar);
            SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            if (l3Var.f154640v == 21) {
                int i18 = gVar.field_retCode;
                if (i18 <= -10000 && i18 > -20000) {
                    uw3.b.a(10);
                } else if (i18 <= -20000 && i18 >= -22000) {
                    uw3.b.a(11);
                } else if (i18 > -5103000 || i18 < -5103087) {
                    uw3.b.a(15);
                } else {
                    uw3.b.a(9);
                }
            }
            int i19 = gVar.field_retCode;
            SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            SnsMethodCalculate.markStartTimeMs("processError", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            int i26 = 0;
            while (true) {
                if (i26 >= 8) {
                    l3Var.L();
                    SnsMethodCalculate.markEndTimeMs("processError", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                    break;
                }
                if (i19 == dm.a.f214919a[i26]) {
                    l3Var.M(0);
                    SnsMethodCalculate.markEndTimeMs("processError", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                    break;
                }
                i26++;
            }
            SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
            l3Var.f154633o.onSceneEnd(3, -1, "doScene failed", l3Var);
            SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
            return 0;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", "cdntra cdnCallback clientid:%s startRet:%d proginfo:[%s] res:[%s]", l3Var.f154634p, Integer.valueOf(i16), fVar, gVar);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        int i27 = l3.f154624z;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        String string = "";
        if (i27 < 5) {
            x7 x7VarVc = l4.Vc();
            String str4 = gVar.field_fileUrl;
            x7VarVc.getClass();
            SnsMethodCalculate.markStartTimeMs("checkUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
            Iterator it = x7VarVc.h().iterator();
            while (true) {
                if (!it.hasNext()) {
                    SnsMethodCalculate.markEndTimeMs("checkUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
                    z17 = false;
                    break;
                }
                if (((String) ((Pair) it.next()).first).equals(str4)) {
                    SnsMethodCalculate.markEndTimeMs("checkUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
                    z17 = true;
                    break;
                }
            }
            if (z17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneSnsUpload", "url error get another url. url:%s", gVar.field_fileUrl);
                SnsMethodCalculate.markStartTimeMs("access$008", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                l3.f154624z++;
                SnsMethodCalculate.markEndTimeMs("access$008", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markStartTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markEndTimeMs("access$100", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markStartTimeMs("access$300", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markEndTimeMs("access$300", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markStartTimeMs("access$400", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                SnsMethodCalculate.markEndTimeMs("access$400", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
                l3 l3Var2 = new l3(l3Var.f154631m, l3Var.f154632n, l3Var.f154636r, l3Var.f154640v);
                String str5 = gVar.field_fileUrl;
                l4.Vc().getClass();
                SnsMethodCalculate.markStartTimeMs("getRecentUploadUrlString", "com.tencent.mm.plugin.sns.model.UploadManager");
                String string2 = com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV").getString("SnsMMKVUploadUrl", "");
                SnsMethodCalculate.markEndTimeMs("getRecentUploadUrlString", "com.tencent.mm.plugin.sns.model.UploadManager");
                l4.xd().post(new i3(this, l3Var2, str5, string2));
                SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
                return 0;
            }
            i17 = 0;
        } else {
            i17 = 0;
        }
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        l3.f154624z = i17;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        x7 x7VarVc2 = l4.Vc();
        String str6 = gVar.field_fileUrl;
        x7VarVc2.getClass();
        SnsMethodCalculate.markStartTimeMs("insertRecentUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
        if (x7VarVc2.h().size() >= 10) {
            do {
                x7VarVc2.h().removeFirst();
            } while (x7VarVc2.h().size() >= 10);
        }
        x7VarVc2.h().addLast(new Pair(str6, Long.toString(System.currentTimeMillis())));
        com.tencent.mm.sdk.platformtools.r4 r4VarH = com.tencent.mm.sdk.platformtools.r4.H("SnsMMKV");
        LinkedList linkedListH = x7VarVc2.h();
        if (linkedListH != null) {
            StringBuilder sb6 = new StringBuilder("");
            for (int i28 = 0; i28 < linkedListH.size(); i28++) {
                if (i28 == linkedListH.size() - 1) {
                    sb6.append(((String) ((Pair) linkedListH.get(i28)).first).trim());
                    sb6.append(" ");
                    sb6.append(((String) ((Pair) linkedListH.get(i28)).second).trim());
                } else {
                    sb6.append(((String) ((Pair) linkedListH.get(i28)).first).trim());
                    sb6.append(" ");
                    sb6.append(((String) ((Pair) linkedListH.get(i28)).second).trim());
                    sb6.append(" ");
                }
            }
            string = sb6.toString();
        }
        r4VarH.A("SnsMMKVUploadUrl", string);
        SnsMethodCalculate.markEndTimeMs("insertRecentUploadUrl", "com.tencent.mm.plugin.sns.model.UploadManager");
        CdnLogic.C2CUploadResult c2CUploadResult = gVar.f214939q;
        if (c2CUploadResult == null || c2CUploadResult.bizRspPayLoad == null) {
            ckVar = null;
        } else {
            try {
                ck ckVar2 = new ck();
                ckVar2.parseFrom(gVar.f214939q.bizRspPayLoad);
                ckVar = ckVar2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneSnsUpload", e16, "parse cdn info error", new Object[0]);
            }
        }
        this.f154558d.N(gVar.field_fileUrl, 1, gVar.field_thumbUrl, 1, "upload_" + l3Var.f154634p, gVar.field_filemd5, ckVar);
        StringBuilder sb7 = new StringBuilder("uploadsns cdndone pass: ");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$500", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        SnsMethodCalculate.markEndTimeMs("access$500", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload");
        sb7.append(jCurrentTimeMillis - l3Var.f154637s);
        sb7.append(" ");
        sb7.append(gVar.field_filemd5);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneSnsUpload", sb7.toString(), null);
        l3Var.f154633o.onSceneEnd(0, 0, "doScene", l3Var);
        SnsMethodCalculate.markEndTimeMs("callback", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
        SnsMethodCalculate.markEndTimeMs("decodePrepareResponse", "com.tencent.mm.plugin.sns.model.NetSceneSnsUpload$1");
        return null;
    }
}
