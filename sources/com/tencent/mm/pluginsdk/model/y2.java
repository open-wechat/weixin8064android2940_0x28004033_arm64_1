package com.tencent.mm.pluginsdk.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.vg3;
import wq4.wg3;

/* loaded from: classes4.dex */
public class y2 extends com.tencent.mm.pluginsdk.model.app.p3 {

    /* renamed from: e, reason: collision with root package name */
    public final String f179181e;

    public y2(String str, LinkedList linkedList) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetUserInfoInApp", "appID: %s", str);
        this.f179181e = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new vg3();
        lVar.f66575b = new wg3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getuserinfoinapp";
        lVar.f66577d = 452;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178777d = oVarA;
        vg3 vg3Var = (vg3) oVarA.f66620a.f66594a;
        vg3Var.f412496d = str;
        LinkedList linkedList2 = new LinkedList();
        if (linkedList != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                String str2 = (String) it.next();
                if (!x8.K0(str2)) {
                    linkedList2.add(yy0.j1.i(str2));
                }
            }
        }
        vg3Var.f412498f = linkedList2;
        vg3Var.f412497e = linkedList != null ? linkedList.size() : 0;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public void a(byte[] bArr) {
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetUserInfoInApp", "buf is null", null);
            return;
        }
        try {
            this.f178777d.f66621b.fromProtoBuf(bArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetUserInfoInApp", e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetUserInfoInApp", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public int b() {
        return 14;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public byte[] c() {
        try {
            return ((com.tencent.mm.modelbase.m) this.f178777d.getReqObj()).toProtoBuf();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetUserInfoInApp", e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetUserInfoInApp", e16, "", new Object[0]);
            return null;
        }
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetUserInfoInApp", "errType = " + i17 + ", errCode = " + i18, null);
        if (i17 == 0 && i18 == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetUserInfoInApp", "errType = " + i17 + ", errCode = " + i18, null);
    }
}
