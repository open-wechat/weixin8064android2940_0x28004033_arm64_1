package com.tencent.mm.ui.chatting;

import android.app.Activity;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.repairer.config.fav.RepairerConfigFavAddByLongPressLiteAppCell;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.chatting.component.de;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.zk0;

/* loaded from: classes7.dex */
public class q9 {

    /* renamed from: a */
    public String f190067a = "";

    public static boolean a(com.tencent.mm.storage.i8 i8Var) {
        rn0.q qVarU;
        return i8Var == null || !i8Var.n2() || (qVarU = rn0.q.u(i8Var.j())) == null || qVarU.f347435i != 40;
    }

    public static boolean b(com.tencent.mm.pluginsdk.ui.tools.h0 h0Var) throws JSONException {
        JSONObject jSONObject;
        if (h0Var == null || com.tencent.mm.sdk.platformtools.x8.K0(h0Var.f181207d)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavMsgHandle", "checkLiteAppCanFav: null", null);
            return false;
        }
        if (!(qy1.d.g().c(new RepairerConfigFavAddByLongPressLiteAppCell()) == 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "checkLiteAppCanFav: expt skip", null);
            return false;
        }
        try {
            JSONObject jSONObject2 = new JSONObject(h0Var.f181207d);
            if (jSONObject2.has("favOptions") && (jSONObject = jSONObject2.getJSONObject("favOptions")) != null) {
                int i16 = jSONObject.getInt("bizId");
                if (i16 == 2 || i16 == 1) {
                    return true;
                }
            }
            return false;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavMsgHandle", e16, "checkLiteAppCanFav err", new Object[0]);
            return false;
        }
    }

    public static boolean c(com.tencent.mm.storage.i8 i8Var) {
        rn0.a aVar;
        if (i8Var == null) {
            return true;
        }
        if (!com.tencent.mm.storage.d3.d4(i8Var.V0()) && !com.tencent.mm.storage.d3.d4(nt0.g9.s(i8Var.j()))) {
            return true;
        }
        if (i8Var.n2() || i8Var.q2()) {
            rn0.q qVarU = rn0.q.u(i8Var.j());
            if (qVarU == null) {
                return true;
            }
            int i16 = qVarU.f347435i;
            if (i16 == 74) {
                return false;
            }
            if (i16 != 6 || com.tencent.mm.sdk.platformtools.x8.K0(qVarU.f347503z)) {
                int i17 = qVarU.f347435i;
                if (i17 == 19) {
                    Iterator it = oh3.g2.A(qVarU.f347428g0).f409735f.iterator();
                    while (it.hasNext()) {
                        zk0 zk0Var = (zk0) it.next();
                        String strT = oh3.g2.t(zk0Var, i8Var.V0(), i8Var.getMsgId(), 1);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.X1) && !com.tencent.mm.vfs.w6.k(strT)) {
                            return false;
                        }
                        String strH = oh3.g2.H(zk0Var, i8Var.V0(), i8Var.getMsgId(), 1);
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.U1) && !com.tencent.mm.vfs.w6.k(strH)) {
                            return false;
                        }
                    }
                } else if (i17 == 48 && ((aVar = (rn0.a) qVarU.x(rn0.a.class)) == null || com.tencent.mm.sdk.platformtools.x8.K0(aVar.G) || com.tencent.mm.sdk.platformtools.x8.K0(aVar.I))) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FavMsgHandle", "hy: can not fav or retransmit because of not having remote url", null);
                    return false;
                }
            } else {
                com.tencent.mm.pluginsdk.model.app.d dVarO = com.tencent.mm.pluginsdk.model.app.t0.o(i8Var, qVarU.f347459o);
                if (dVarO != null && (!com.tencent.mm.vfs.w6.k(dVarO.field_fileFullPath) || com.tencent.mm.vfs.w6.l(dVarO.field_fileFullPath) != dVarO.field_totalLen)) {
                    return false;
                }
            }
        }
        if (i8Var.L2()) {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            com.tencent.mm.modelimage.e0 e0VarN2 = com.tencent.mm.modelimage.c2.ya().N2(i8Var.V0(), i8Var.P0());
            int i18 = e0VarN2.f66878c;
            int i19 = e0VarN2.f66879d;
            if (!(i18 >= i19 && i19 != 0)) {
                return false;
            }
        }
        if (i8Var.isVideo() || i8Var.X2()) {
            hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
            String strI0 = i8Var.I0();
            ((gb0.i1) v0Var).getClass();
            aw0.t2 t2VarG = aw0.b3.g(strI0);
            if (!(t2VarG == null || t2VarG.f9972i == 199)) {
                return false;
            }
        }
        return true;
    }

    public final void d(Object obj, d02.b bVar, String str, String str2, String str3, String str4, String str5, com.tencent.mm.storage.i8 i8Var, HashSet hashSet) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "oreh downloadTpUrl msgId:%d, mediaId:%s, path:%s", Long.valueOf(i8Var.getMsgId()), str5, str4);
        hashSet.add(str5);
        dm.l lVar = new dm.l();
        lVar.f214947d = "task_FavMsgHandle_1";
        lVar.field_fileType = 19;
        lVar.field_authKey = str3;
        lVar.field_aesKey = str2;
        lVar.f214975z = str;
        lVar.field_fullpath = com.tencent.mm.vfs.w6.i(str4, false);
        lVar.field_mediaId = str5;
        lVar.f214949f = new j9(this, i8Var, str4, hashSet, obj, bVar);
        if (((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).aa(lVar)) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavMsgHandle", "recv openim record, add task failed", null);
    }

    public final void e(Object obj, d02.b bVar) {
        String strEncode = "";
        this.f190067a = "";
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        com.tencent.mm.pluginsdk.model.x1.k(doFavoriteEvent, bVar.f207338d);
        boolean z16 = obj instanceof MMFragment;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (z16) {
            d4Var.f212566j = (MMFragment) obj;
        } else if (obj instanceof Activity) {
            d4Var.f212565i = (Activity) obj;
        }
        d4Var.f212569m = 43;
        doFavoriteEvent.e();
        if (doFavoriteEvent.f51438h.f212683a == 0) {
            com.tencent.mm.storage.i8 i8Var = bVar.f207338d;
            if (i8Var.n2()) {
                j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
                int iA = rn0.u.a(i8Var);
                ((i50.a) vVar).getClass();
                com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
                if (hVar.b()) {
                    hVar.c(i8Var, com.tencent.mm.modelstat.g.fav, iA);
                }
            } else {
                ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).da(i8Var);
            }
            if (i8Var.n2() || i8Var.w2()) {
                String strA = nt0.k2.a("" + i8Var.P0());
                nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
                i2VarC.i("prePublishId", "msg_" + i8Var.P0());
                i2VarC.i("preUsername", com.tencent.mm.ui.chatting.viewitems.a0.r(i8Var, bVar.f207336b, bVar.f207335a));
                i2VarC.i("preChatName", bVar.f207337c);
                i2VarC.i("preMsgIndex", 0);
                i2VarC.i("sendAppMsgScene", 1);
                ((pq3.o4) ((cw3.k0) bv4.n0.c(cw3.k0.class))).aa("adExtStr", i2VarC, i8Var);
                d4Var.f212564h = strA;
            }
            String strJ = i8Var.j();
            boolean z17 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            rn0.q qVarU = rn0.q.u(strJ);
            if (qVarU != null && qVarU.f347435i == 5 && qVarU.f347439j != null) {
                long jI1 = com.tencent.mm.sdk.platformtools.x8.i1();
                try {
                    strEncode = URLEncoder.encode(qVarU.f347439j, rv.f32703b);
                } catch (UnsupportedEncodingException e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FavMsgHandle", e16, "", new Object[0]);
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.c(13378, strEncode, Long.valueOf(jI1), 2, 2, 1);
            }
            d02.a aVar = bVar.f207339e;
            if (aVar != null) {
                ((de) aVar).f187265a.f186947d.w();
            }
            e.c(c.Fav, d.Samll, i8Var, 0);
        }
    }
}
