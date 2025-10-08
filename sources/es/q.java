package es;

import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.pluginsdk.model.app.o5;
import com.tencent.mm.pluginsdk.model.app.t3;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.pluginsdk.model.app.z;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.thumbplayer.core.player.ITPNativePlayerMessageCallback;
import ht4.e0;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.w1;
import wq4.q34;
import wq4.r34;

/* loaded from: classes9.dex */
public class q implements j1 {
    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        com.tencent.mm.protobuf.f fVar;
        o5 o5VarC = o5.c();
        o5VarC.getClass();
        boolean zA = rg0.j1.a();
        List list = o5VarC.f178764d;
        int i18 = 0;
        if (!zA) {
            m2.e("MicroMsg.SuggestionAppListLogic", "getServiceAppList onSceneEnd account not ready", null);
            o5VarC.f178766f = 0;
            ((LinkedList) list).clear();
            return;
        }
        o5VarC.f178762b = false;
        if (n1Var == null) {
            m2.e("MicroMsg.SuggestionAppListLogic", "scene == null", null);
            o5VarC.f178766f = 0;
            ((LinkedList) list).clear();
            return;
        }
        if (i16 != 0 || i17 != 0) {
            m2.e("MicroMsg.SuggestionAppListLogic", "getServiceAppList onSceneEnd : errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
            o5VarC.f178766f = 0;
            ((LinkedList) list).clear();
            return;
        }
        m2.j("MicroMsg.SuggestionAppListLogic", "getServiceAppList onSceneEnd : errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        com.tencent.mm.modelbase.o oVar = ((t3) n1Var).f178855e;
        q34 q34Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (q34) fVar;
        if (q34Var == null) {
            m2.e("MicroMsg.SuggestionAppListLogic", "resp == null", null);
            o5VarC.f178766f = 0;
            ((LinkedList) list).clear();
            return;
        }
        LinkedList linkedList = q34Var.f407977d;
        if (linkedList == null || linkedList.size() <= 0) {
            m2.e("MicroMsg.SuggestionAppListLogic", "Service_appinfo empty", null);
            ((cs.a) rd3.e.a()).getClass();
            o5VarC.f(qd3.p.sa(), list);
            o5VarC.f178766f = 0;
            ((LinkedList) list).clear();
            rg0.j1.i();
            rg0.j1.u().d().A(352276, System.currentTimeMillis());
            o5VarC.f178768h = System.currentTimeMillis();
            return;
        }
        m2.j("MicroMsg.SuggestionAppListLogic", "offset = %d, count = %s", Integer.valueOf(o5VarC.f178766f), Integer.valueOf(linkedList.size()));
        ((cs.a) rd3.e.a()).getClass();
        z zVarSa = qd3.p.sa();
        LinkedList linkedList2 = new LinkedList();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            r34 r34Var = (r34) it.next();
            m2.j("MicroMsg.SuggestionAppListLogic", "service info: %s, %s, %s, %s, %s, %s", r34Var.f408691i, Integer.valueOf(r34Var.f408692m), Integer.valueOf(r34Var.f408696q), Integer.valueOf(r34Var.f408695p), Integer.valueOf(r34Var.f408693n), r34Var.f408686d);
            if (!x8.K0(r34Var.f408686d) && !x8.K0(r34Var.f408691i)) {
                int iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, Integer.valueOf(i18))).intValue();
                e0 e0Var = com.tencent.mm.pluginsdk.model.app.m.Y1;
                int i19 = 1;
                if ("wx3cc22b542de028d4".equals(r34Var.f408686d)) {
                    r34Var.f408693n = ~(r34Var.f408693n ^ ITPNativePlayerMessageCallback.INFO_LONG1_DRM_FATAL_ERROR);
                } else if ("wx6fa7e3bab7e15415".equals(r34Var.f408686d)) {
                    if (r34Var.f408696q <= 0) {
                        if (w1.H() && w1.n() == 0 && iIntValue == 1) {
                            g0.INSTANCE.y(965, 33);
                        } else {
                            g0.INSTANCE.y(965, 35);
                        }
                    }
                } else if ("wxce6f23b478a3a2a2".equals(r34Var.f408686d) && r34Var.f408696q <= 0) {
                    if (w1.H() && w1.n() == 0 && iIntValue == 1) {
                        g0.INSTANCE.y(965, 32);
                    } else {
                        g0.INSTANCE.y(965, 34);
                    }
                }
                ((LinkedList) list).add(r34Var.f408686d);
                com.tencent.mm.pluginsdk.model.app.m mVarG = w.g(r34Var.f408686d);
                if (mVarG != null) {
                    if (mVarG.field_serviceAppInfoFlag == r34Var.f408693n && mVarG.field_serviceAppType == r34Var.f408692m && mVarG.f250673q1 == r34Var.f408695p && mVarG.field_serviceShowFlag == r34Var.f408696q) {
                        String str2 = mVarG.field_appName;
                        if (str2 == null) {
                            str2 = "";
                        }
                        String str3 = r34Var.f408691i;
                        if (str3 == null) {
                            str3 = "";
                        }
                        if (str2.equals(str3)) {
                            String str4 = mVarG.field_appName_en;
                            if (str4 == null) {
                                str4 = "";
                            }
                            String str5 = r34Var.f408687e;
                            if (str5 == null) {
                                str5 = "";
                            }
                            if (str4.equals(str5)) {
                                String str6 = mVarG.field_appName_tw;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                String str7 = r34Var.f408688f;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                if (str6.equals(str7)) {
                                    String str8 = mVarG.field_appName_hk;
                                    if (str8 == null) {
                                        str8 = "";
                                    }
                                    String str9 = r34Var.f408700u;
                                    if (str9 == null) {
                                        str9 = "";
                                    }
                                    if (str8.equals(str9)) {
                                        String str10 = mVarG.f250665l1;
                                        if (str10 == null) {
                                            str10 = "";
                                        }
                                        String str11 = r34Var.f408690h;
                                        if (str11 == null) {
                                            str11 = "";
                                        }
                                        if (str10.equals(str11)) {
                                            String str12 = mVarG.f250683y0;
                                            if (str12 == null) {
                                                str12 = "";
                                            }
                                            String str13 = r34Var.f408689g;
                                            if (str13 == null) {
                                                str13 = "";
                                            }
                                            if (str12.equals(str13)) {
                                                String str14 = mVarG.f250671p1;
                                                if (str14 == null) {
                                                    str14 = "";
                                                }
                                                String str15 = r34Var.f408694o;
                                                if (str15 == null) {
                                                    str15 = "";
                                                }
                                                if (str14.equals(str15)) {
                                                    i19 = i18;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    if (i19 != 0) {
                        String str16 = mVarG.f250665l1;
                        String str17 = mVarG.f250683y0;
                        o5VarC.a(mVarG, r34Var);
                        boolean zUpdate = zVarSa.update(mVarG, new String[i18]);
                        if (str16 == null) {
                            str16 = "";
                        }
                        String str18 = r34Var.f408690h;
                        if (str18 == null) {
                            str18 = "";
                        }
                        if (!str16.equals(str18)) {
                            String str19 = r34Var.f408690h;
                            if (str19 == null) {
                                str19 = "";
                            }
                            m2.j("MicroMsg.SuggestionAppListLogic", "update serviceApp.app_icon_url_list".concat(str19), null);
                            qd3.p.ga().a(mVarG.field_appId, 5);
                        }
                        if (str17 == null) {
                            str17 = "";
                        }
                        String str20 = r34Var.f408689g;
                        if (str20 == null) {
                            str20 = "";
                        }
                        if (!str17.equals(str20)) {
                            String str21 = r34Var.f408689g;
                            m2.j("MicroMsg.SuggestionAppListLogic", "update serviceApp.app_icon_url_panel".concat(str21 != null ? str21 : ""), null);
                            qd3.p.ga().a(mVarG.field_appId, 4);
                        }
                        m2.j("MicroMsg.SuggestionAppListLogic", "update app: AppID = %s, ret = %s", r34Var.f408686d, Boolean.valueOf(zUpdate));
                    }
                } else {
                    mVarG = new com.tencent.mm.pluginsdk.model.app.m();
                    mVarG.field_appId = r34Var.f408686d;
                    o5VarC.a(mVarG, r34Var);
                    m2.j("MicroMsg.SuggestionAppListLogic", "insert app: AppID = %s, ret = %s", r34Var.f408686d, Boolean.valueOf(zVarSa.insert(mVarG)));
                }
                if (x8.K0(mVarG.field_openId)) {
                    linkedList2.add(r34Var.f408686d);
                }
            }
            i18 = 0;
        }
        if (linkedList2.size() > 0) {
            m2.j("MicroMsg.SuggestionAppListLogic", "needGetOpenIdList %d", Integer.valueOf(linkedList2.size()));
            qd3.p.ya().c(linkedList2);
        }
        if (linkedList.size() == 20) {
            int i26 = o5VarC.f178766f + 20;
            o5VarC.f178766f = i26;
            o5VarC.b(o5VarC.f178763c, i26);
        } else {
            o5VarC.f(zVarSa, list);
            o5VarC.f178766f = 0;
            ((LinkedList) list).clear();
        }
        rg0.j1.i();
        rg0.j1.u().d().A(352276, System.currentTimeMillis());
        o5VarC.f178768h = System.currentTimeMillis();
    }
}
