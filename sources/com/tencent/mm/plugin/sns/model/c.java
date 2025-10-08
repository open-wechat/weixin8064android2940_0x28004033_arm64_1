package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import org.json.JSONObject;
import wq4.ag6;
import wq4.h83;
import wq4.m55;
import wq4.oc3;
import wq4.uj5;
import wq4.xv;

/* loaded from: classes4.dex */
public class c implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AdLandingPagesProxy f154322d;

    public c(AdLandingPagesProxy adLandingPagesProxy) {
        this.f154322d = adLandingPagesProxy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$1");
        StringBuilder sb6 = new StringBuilder("onSceneEnd, funcId=");
        sb6.append(n1Var == 0 ? 0 : n1Var.getType());
        sb6.append(", errType=");
        sb6.append(i16);
        sb6.append(", errCode=");
        sb6.append(i17);
        sb6.append(", errMsg=");
        sb6.append(str);
        com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", sb6.toString(), null);
        boolean z16 = n1Var instanceof vx3.l;
        String strL = "";
        AdLandingPagesProxy adLandingPagesProxy = this.f154322d;
        if (z16) {
            if (i16 == 0 && i17 == 0) {
                strL = ((vx3.l) n1Var).K();
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "the dynamic string is " + strL + ", sceneType is " + n1Var.getType(), null);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "the netscene is error ,error type is " + i16 + " error msg is " + str + " sceneType is " + n1Var.getType(), null);
            }
            if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                adLandingPagesProxy.CLIENT_CALL("onDynamicUpdateEnd", Long.valueOf(((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue()), strL);
                rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
            }
        } else if (n1Var instanceof vx3.b) {
            if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                try {
                    long jLongValue = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneAdChannelPkgInfo onSceneEnd, id %d", Long.valueOf(jLongValue));
                    xv xvVar = (xv) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onAdChannelEnd", Long.valueOf(jLongValue), Integer.valueOf(i16), Integer.valueOf(i17), (i16 == 0 && i17 == 0 && xvVar != null) ? xvVar.toByteArray() : null);
                    rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
                } catch (Exception e16) {
                    boolean z17 = x8.f182599a;
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", com.tencent.mm.sdk.platformtools.c4.c(e16), null);
                }
            }
        } else if (n1Var instanceof vx3.k) {
            if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                adLandingPagesProxy.CLIENT_CALL("onFavOfficialItemEnd", Long.valueOf(((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue()), ((vx3.k) n1Var).K(), Integer.valueOf(i16), Integer.valueOf(i17));
                rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
            }
        } else if (n1Var instanceof mt3.m0) {
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "real time report done.", null);
            rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
        } else if (n1Var instanceof vx3.e) {
            if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                try {
                    long jLongValue2 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneAdGetSmartPhoneNumber onSceneEnd, id %d", Long.valueOf(jLongValue2));
                    h83 h83Var = (h83) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onGetSmartPhoneScene", Long.valueOf(jLongValue2), Integer.valueOf(i16), Integer.valueOf(i17), (i16 == 0 && i17 == 0 && h83Var != null) ? h83Var.toByteArray() : null);
                    rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneAdGetSmartPhoneNumber onSceneEnd exp=" + e17.toString(), null);
                }
            }
        } else if (n1Var instanceof vx3.n) {
            if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                try {
                    long jLongValue3 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneUpdateUxInfo onSceneEnd, id %d", Long.valueOf(jLongValue3));
                    ag6 ag6Var = (ag6) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    if (i16 == 0 && i17 == 0 && ag6Var != null) {
                        strL = ag6Var.f394766d;
                    }
                    adLandingPagesProxy.CLIENT_CALL("onUpdateUxInfo", Long.valueOf(jLongValue3), Integer.valueOf(i16), Integer.valueOf(i17), strL);
                    rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
                } catch (Exception e18) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneUpdateUxInfo onSceneEnd exp=" + e18.toString(), null);
                }
            }
        } else if (n1Var instanceof vx3.d) {
            if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                long jLongValue4 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneAdGetHbCoverState onSceneEnd, id %d", Long.valueOf(jLongValue4));
                try {
                    m55 m55Var = (m55) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onGetHbCoverStateScene", Long.valueOf(jLongValue4), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf((i16 == 0 && i17 == 0 && m55Var != null) ? m55Var.f404682d : -1));
                    rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
                } catch (Exception e19) {
                    com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneAdGetHbCoverState onSceneEnd exp=" + e19.toString(), null);
                }
            }
        } else if (n1Var instanceof vx3.m) {
            try {
                if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                    long jLongValue5 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneUpdateQrUrl onSceneEnd, id %d", Long.valueOf(jLongValue5));
                    oc3 oc3Var = (oc3) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onAdUpdateQrUrlEnd", Long.valueOf(jLongValue5), Integer.valueOf(i16), Integer.valueOf(i17), (i16 == 0 && i17 == 0 && oc3Var != null) ? oc3Var.toByteArray() : null);
                    rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneUpdateQrUrl onSceneEnd exp=" + th6.toString(), null);
            }
        } else if ((n1Var instanceof o60.s) || (n1Var instanceof gr.l)) {
            try {
                if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                    long jLongValue6 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    if (n1Var.getType() != 30 && n1Var.getType() != 667) {
                        com.tencent.mm.sdk.platformtools.m2.s("AdLandingPagesProxy", "not expected scene,  type = " + n1Var.getType(), null);
                        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$1");
                        return;
                    }
                    if ((n1Var instanceof gr.l) && ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).f178571g != 1) {
                        com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "not opcode addcontact!", null);
                        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$1");
                        return;
                    }
                    JSONObject jSONObject = new JSONObject();
                    if (i16 == 0 && i17 == 0) {
                        if (n1Var.getType() == 30) {
                            strL = ((com.tencent.mm.pluginsdk.model.a3) ((gr.l) n1Var)).L();
                        } else if (n1Var.getType() == 667) {
                            strL = ((ox0.o) ((o60.s) n1Var)).f322932f;
                        }
                    }
                    jSONObject.put("errMsg", str);
                    jSONObject.put("respUsername", strL);
                    adLandingPagesProxy.CLIENT_CALL("onAddBrandSceneEnd", Long.valueOf(jLongValue6), Integer.valueOf(i16), Integer.valueOf(i17), jSONObject.toString());
                    y.b(AdLandingPagesProxy.e(adLandingPagesProxy));
                }
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneAddOpenIMContact or NetSceneVerifyUser onSceneEnd exp=" + th7.toString(), null);
            }
        } else if (n1Var instanceof z40.l) {
            try {
                if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                    long jLongValue7 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    uj5 uj5Var = (uj5) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onSearchContact", Long.valueOf(jLongValue7), Integer.valueOf(i16), Integer.valueOf(i17), (i16 == 0 && i17 == 0 && uj5Var != null) ? uj5Var.toByteArray() : null);
                }
            } catch (Throwable th8) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneSearchContact, onSceneEnd exp=" + th8.toString(), null);
            }
            rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
        } else if (n1Var instanceof vx3.a) {
            try {
                if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                    long jLongValue8 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    wq4.k2 k2Var = (wq4.k2) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onAdNativeAntiAbuse", Long.valueOf(jLongValue8), Integer.valueOf(i16), Integer.valueOf(i17), (i16 == 0 && i17 == 0 && k2Var != null) ? k2Var.toByteArray() : null);
                }
            } catch (Throwable th9) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneAdAntiAbuse, onSceneEnd exp = " + th9.toString(), null);
            }
            rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
        } else if (n1Var instanceof ot3.o) {
            try {
                if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                    long jLongValue9 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    int i18 = ((wq4.j0) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66620a.f66594a).f402002f;
                    String strValueOf = "-1";
                    if (i16 == 0 && i17 == 0) {
                        strValueOf = String.valueOf(((wq4.k0) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a).f402794d);
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("AdLandingPagesProxy", "NetSceneAdAppointment, errType=" + i16 + ", errCode=" + i17 + ", errMsg=" + str + ", opType=" + i18 + ", status=" + strValueOf, null);
                    adLandingPagesProxy.CLIENT_CALL("onSendAppointmentReq", Long.valueOf(jLongValue9), Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), strValueOf);
                }
            } catch (Throwable th10) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "NetSceneAdAppointment, onSceneEnd exp = " + th10.toString(), null);
            }
            rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
        } else if (n1Var != 0) {
            try {
                if (((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).containsKey(n1Var)) {
                    long jLongValue10 = ((Long) ((HashMap) AdLandingPagesProxy.d(adLandingPagesProxy)).remove(n1Var)).longValue();
                    com.tencent.mm.protobuf.f fVar = ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
                    adLandingPagesProxy.CLIENT_CALL("onRspCallbackCommon", Long.valueOf(jLongValue10), Integer.valueOf(i16), Integer.valueOf(i17), (i16 == 0 && i17 == 0 && fVar != null) ? fVar.toByteArray() : null);
                }
            } catch (Throwable th11) {
                com.tencent.mm.sdk.platformtools.m2.e("AdLandingPagesProxy", "default, onSceneEnd exp=" + th11.toString(), null);
            }
            rg0.j1.d().s(n1Var.getType(), AdLandingPagesProxy.e(adLandingPagesProxy));
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.model.AdLandingPagesProxy$1");
    }
}
