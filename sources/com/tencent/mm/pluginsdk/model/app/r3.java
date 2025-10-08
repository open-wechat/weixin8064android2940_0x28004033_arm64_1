package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.e7;
import wq4.v03;
import wq4.w03;
import wq4.yh;

/* loaded from: classes9.dex */
public class r3 extends p3 {

    /* renamed from: e, reason: collision with root package name */
    public static final String[] f178833e = {"wxf109da3e26cf89f1", "wxc56bba830743541e", "wx41dd4f6ef137bd0b"};

    public r3(List list) {
        com.tencent.mm.sdk.platformtools.r4 r4VarM;
        List linkedList = new LinkedList(list);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new v03();
        lVar.f66575b = new w03();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getappinfolist";
        lVar.f66577d = 451;
        boolean z16 = false;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f178777d = oVarA;
        v03 v03Var = (v03) oVarA.f66620a.f66594a;
        LinkedList linkedListD = d(linkedList);
        v03Var.f412139e = linkedListD;
        v03Var.f412138d = linkedListD.size();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        if (!x8.L0(linkedList) && (r4VarM = com.tencent.mm.sdk.platformtools.r4.M("key_open_sdk_pkg")) != null) {
            Iterator it = linkedList.iterator();
            while (it.hasNext()) {
                linkedList2.add(r4VarM.t((String) it.next(), ""));
            }
            Iterator it5 = linkedList2.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                } else if (!x8.K0((String) it5.next())) {
                    z16 = true;
                    break;
                }
            }
            if (z16) {
                linkedList3 = d(linkedList2);
            }
        }
        v03Var.f412141g = linkedList3;
        v03Var.f412140f = linkedList3.size();
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public void a(byte[] bArr) {
        if (bArr == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "buf is null", null);
            return;
        }
        try {
            this.f178777d.f66621b.fromProtoBuf(bArr);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "parse error: " + e16.getMessage(), null);
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneGetAppInfoList", e16, "", new Object[0]);
        }
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public int b() {
        return 7;
    }

    @Override // com.tencent.mm.pluginsdk.model.app.p3
    public byte[] c() {
        try {
            return ((com.tencent.mm.modelbase.m) this.f178777d.getReqObj()).toProtoBuf();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "toProtBuf failed: " + e16.getMessage(), null);
            return null;
        }
    }

    public final LinkedList d(List list) {
        LinkedList linkedList = new LinkedList();
        if (list == null) {
            return linkedList;
        }
        int size = list.size();
        String[] strArr = new String[size];
        list.toArray(strArr);
        for (int i16 = 0; i16 < size; i16++) {
            String str = strArr[i16];
            if (!x8.K0(str)) {
                linkedList.add(yy0.j1.i(str));
            }
        }
        return linkedList;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) throws JSONException {
        m mVar;
        boolean z16;
        String strE;
        String string;
        boolean z17;
        boolean zUpdate;
        String strE2;
        if (i17 != 0 || i18 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "errType = " + i17 + ", errCode = " + i18, null);
            return;
        }
        LinkedList linkedList = ((w03) this.f178777d.f66621b.f66604a).f413040e;
        if (linkedList == null || linkedList.isEmpty()) {
            return;
        }
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            yh yhVar = (yh) it.next();
            if (yhVar != null) {
                m mVarI = w.i(yhVar.f415173d, false, false);
                if (mVarI == null) {
                    m mVar2 = new m();
                    mVar2.field_appId = yhVar.f415173d;
                    mVar = mVar2;
                    z16 = true;
                } else {
                    mVar = mVarI;
                    z16 = false;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "appid:[%s], appinfoflag:[%d] AppSupportContentType:%d", yhVar.f415173d, Integer.valueOf(yhVar.f415188v), Long.valueOf(yhVar.C));
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "appId=%s, appName=%s, status=%s, appInfoFlag=%s", mVar.field_appId, mVar.field_appName, Integer.valueOf(mVar.field_status), Integer.valueOf(mVar.field_appInfoFlag));
                if (!mVar.O0() || x8.K0(mVar.field_appName)) {
                    mVar.field_appName = yhVar.f415174e;
                }
                if (!mVar.O0() || x8.K0(mVar.field_appName_en)) {
                    mVar.field_appName_en = yhVar.f415176g;
                }
                if (!mVar.O0() || x8.K0(mVar.field_appName_tw)) {
                    mVar.field_appName_tw = yhVar.f415178i;
                }
                mVar.field_appDiscription = yhVar.f415175f;
                mVar.field_appDiscription_en = yhVar.f415177h;
                mVar.field_appDiscription_tw = yhVar.f415179m;
                mVar.field_appWatermarkUrl = yhVar.f415183q;
                mVar.field_packageName = yhVar.f415184r;
                String str2 = yhVar.f415185s;
                if (str2 == null || str2.length() == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppUtil", "getDbSignature, svrSign is null", null);
                    strE = null;
                } else {
                    strE = k1.e(str2);
                }
                mVar.field_signature = strE;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "get signature, server sig : %s, gen sig: %s pkd: %s", yhVar.f415185s, strE, yhVar.f415184r);
                String str3 = yhVar.f415186t;
                mVar.field_appType = str3;
                if (!x8.K0(str3) && (mVar.field_appType.startsWith("1") || mVar.field_appType.startsWith("6"))) {
                    mVar.field_appType = "," + mVar.field_appType;
                }
                mVar.field_appInfoFlag = yhVar.f415188v;
                mVar.field_appVersion = yhVar.f415189w;
                mVar.I = yhVar.f415187u;
                mVar.A = true;
                mVar.field_appWatermarkUrl = yhVar.f415183q;
                if (!x8.K0(yhVar.f415192z) && !x8.K0(yhVar.A)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "get app download url and download md5 : [%s], [%s], [%s]", mVar.field_appName, yhVar.f415192z, yhVar.A);
                    mVar.I0(yhVar.f415192z);
                    mVar.G0(yhVar.A);
                }
                mVar.J0(yhVar.B);
                mVar.field_svrAppSupportContentType = yhVar.C;
                int i19 = yhVar.f415190x;
                if (i19 > mVar.K) {
                    mVar.L = 1;
                    mVar.A = true;
                }
                mVar.K = i19;
                mVar.A = true;
                LinkedList<e7> linkedList2 = yhVar.E;
                if (linkedList2 == null || linkedList2.isEmpty()) {
                    string = "";
                } else {
                    JSONArray jSONArray = new JSONArray();
                    for (e7 e7Var : linkedList2) {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            String str4 = e7Var.f397989e;
                            if (str4 == null || str4.length() == 0) {
                                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppUtil", "getDbSignature, svrSign is null", null);
                                strE2 = null;
                            } else {
                                strE2 = k1.e(str4);
                            }
                            jSONObject.put("PackageName", e7Var.f397988d);
                            jSONObject.put("AndroidSignature", strE2);
                            jSONArray.put(jSONObject);
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "convertPackInfosToJson pgk: " + e7Var.f397988d + ", sig: " + e7Var.f397989e + ", dbSig: " + strE2, null);
                        } catch (Exception e16) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "convertPackInfosToJson failed:" + e16.getMessage(), null);
                        }
                    }
                    string = jSONArray.toString();
                }
                mVar.field_packageInfos = string;
                String str5 = yhVar.f415184r;
                boolean z18 = str5 == null || str5.length() == 0 || str5.length() == 0;
                if (z18) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "no android app, packageName = " + yhVar.f415184r + "appid: " + mVar.field_appId, null);
                }
                if (mVar.k()) {
                    com.tencent.mm.pluginsdk.ui.tools.n0.c(mVar.field_appId);
                }
                z zVarSa = qd3.p.sa();
                String[] strArr = f178833e;
                if (z16) {
                    mVar.field_status = z18 ? 3 : 4;
                    mVar.field_modifyTime = System.currentTimeMillis();
                    mVar.field_appIconUrl = yhVar.f415181o;
                    if (mVar.field_appId != null) {
                        int i26 = 0;
                        while (true) {
                            if (i26 >= 3) {
                                break;
                            }
                            if (mVar.field_appId.equals(strArr[i26])) {
                                mVar.field_status = -1;
                                break;
                            }
                            i26++;
                        }
                    }
                    if (zVarSa.insert(mVar)) {
                        qd3.p.ga().a(mVar.field_appId, 1);
                        qd3.p.ga().a(mVar.field_appId, 2);
                        qd3.p.ga().a(mVar.field_appId, 3);
                        qd3.p.ga().a(mVar.field_appId, 4);
                        qd3.p.ga().a(mVar.field_appId, 5);
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneGetAppInfoList", "onGYNetEnd : insert fail", null);
                    }
                } else {
                    mVar.field_status = z18 ? 3 : mVar.field_status;
                    if (mVar.field_appId != null) {
                        int i27 = 0;
                        while (true) {
                            if (i27 >= 3) {
                                break;
                            }
                            if (mVar.field_appId.equals(strArr[i27])) {
                                mVar.field_status = -1;
                                break;
                            }
                            i27++;
                        }
                    }
                    String str6 = mVar.field_appIconUrl;
                    if (str6 == null || str6.length() == 0) {
                        z17 = true;
                    } else {
                        String str7 = yhVar.f415191y;
                        z17 = (str7 == null || str7.length() == 0) ? false : !mVar.field_appIconUrl.equals(yhVar.f415181o);
                    }
                    if (z17) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "oldIcon = %s, newIcon = %s", mVar.field_appIconUrl, yhVar.f415181o);
                        mVar.field_appIconUrl = yhVar.f415181o;
                        zUpdate = zVarSa.update(mVar, new String[0]);
                        qd3.p.ga().a(mVar.field_appId, 1);
                        qd3.p.ga().a(mVar.field_appId, 2);
                        qd3.p.ga().a(mVar.field_appId, 3);
                        qd3.p.ga().a(mVar.field_appId, 4);
                        qd3.p.ga().a(mVar.field_appId, 5);
                    } else {
                        zUpdate = zVarSa.update(mVar, new String[0]);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneGetAppInfoList", "update appinfo " + zUpdate + ", appid = " + yhVar.f415173d, null);
                }
            }
        }
    }
}
