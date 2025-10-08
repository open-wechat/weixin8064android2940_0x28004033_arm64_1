package com.tencent.mm.pluginsdk.model.app;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.e9;
import wq4.f9;
import wq4.x03;
import wq4.y03;

/* loaded from: classes4.dex */
public class s3 extends p3 {

    /* renamed from: e, reason: collision with root package name */
    public final List f178839e;

    public s3(List list) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new x03();
        lVar.f66575b = new y03();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getappsetting";
        lVar.f66577d = gd.d.CTRL_INDEX;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f178777d = lVar.a();
        this.f178839e = list;
        list.size();
        LinkedList linkedList = new LinkedList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (str != null && str.length() > 0) {
                f9 f9Var = new f9();
                f9Var.f398881d = str;
                linkedList.add(f9Var);
            }
        }
        if (linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppSetting", "doScene fail, reqList is empty", null);
        }
        x03 x03Var = (x03) this.f178777d.f66620a.f66594a;
        x03Var.f413889e = linkedList;
        x03Var.f413888d = linkedList.size();
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public void a(byte[] bArr) {
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppSetting", "buf is null", null);
            return;
        }
        try {
            this.f178777d.f66621b.fromProtoBuf(bArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppSetting", "bufToResp error: " + e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetAppSetting", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public int b() {
        return 1;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public byte[] c() {
        try {
            return ((com.tencent.mm.modelbase.m) this.f178777d.getReqObj()).toProtoBuf();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppSetting", "toProtBuf error: " + e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetAppSetting", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppSetting", "onGYNetEnd, errType = " + i17 + ", errCode = " + i18, null);
            return;
        }
        y03 y03Var = (y03) this.f178777d.f66621b.f66604a;
        int i19 = y03Var.f414816d;
        LinkedList linkedList = y03Var.f414817e;
        if (linkedList == null || linkedList.size() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppSetting", "onGYNetEnd, settingList is empty", null);
            return;
        }
        z zVarSa = qd3.p.sa();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            e9 e9Var = (e9) it.next();
            m mVarI = w.i(e9Var.f398043d, false, false);
            if (mVarI != null) {
                mVarI.field_authFlag = e9Var.f398044e;
                mVarI.field_openId = e9Var.f398045f;
                zVarSa.update(mVarI, new String[0]);
            }
        }
    }
}
