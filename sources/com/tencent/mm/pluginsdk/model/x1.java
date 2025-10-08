package com.tencent.mm.pluginsdk.model;

import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.plugin.fav.ui.q5;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.q9;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import dl.ba;
import dl.d4;
import dl.hq;
import dl.iq;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.s9;
import org.json.JSONException;
import org.json.JSONObject;
import vz1.g4;
import wq4.al0;
import wq4.bl0;
import wq4.bm0;
import wq4.em0;
import wq4.hl0;
import wq4.il0;
import wq4.km0;
import wq4.lm0;
import wq4.om2;
import wq4.s95;
import wq4.sl0;
import wq4.tl0;
import wq4.um2;
import wq4.wk0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class x1 {
    public static zk0 a(zk0 zk0Var, boolean z16) {
        zk0 zk0Var2 = new zk0();
        al0 al0Var = new al0();
        bl0 bl0Var = new bl0();
        bl0 bl0Var2 = zk0Var.A1.f394860d;
        if (bl0Var2.f395665g) {
            bl0Var.i(bl0Var2.f395664f);
        }
        if (bl0Var2.f395667i) {
            bl0Var.o(bl0Var2.f395666h);
        }
        if (bl0Var2.f395671p) {
            bl0Var.k(bl0Var2.f395670o);
        }
        if (bl0Var2.f395679x) {
            bl0Var.f(bl0Var2.f395678w);
        }
        if (bl0Var2.E) {
            bl0Var.D = bl0Var2.D;
            bl0Var.E = true;
        }
        bl0Var.m(1);
        boolean z17 = x8.f182599a;
        bl0Var.f395672q = System.currentTimeMillis();
        bl0Var.f395673r = true;
        al0Var.f394860d = bl0Var;
        al0Var.f394876w = zk0Var.A1.f394876w;
        zk0Var2.A1 = al0Var;
        zk0Var2.n0(zk0Var.B1);
        zk0Var2.o0(zk0Var.D1);
        zk0Var2.J0(zk0Var.Z1);
        zk0Var2.f416075b2 = zk0Var.f416075b2;
        zk0Var2.f416076c2 = true;
        zk0Var2.W1 = zk0Var.W1;
        zk0Var2.V1 = zk0Var.V1;
        zk0Var2.X1 = zk0Var.X1;
        zk0Var2.Y1 = zk0Var.Y1;
        zk0Var2.U1 = zk0Var.U1;
        zk0Var2.B0(true);
        zk0Var2.A0(true);
        zk0Var2.d0(zk0Var.f416111u);
        zk0Var2.e0(zk0Var.f416107s);
        zk0Var2.s0(zk0Var.G);
        zk0Var2.w0(zk0Var.G1);
        zk0Var2.m0(zk0Var.O1);
        zk0Var2.t0(zk0Var.M);
        zk0Var2.v0(zk0Var.P);
        zk0Var2.u0(zk0Var.R);
        zk0Var2.Q0(zk0Var.X);
        zk0Var2.P0(zk0Var.Z);
        zk0Var2.O0(zk0Var.f416118x0);
        zk0Var2.r0(zk0Var.f416120y);
        if (z16) {
            zk0Var2.h0(zk0Var.T);
        }
        return zk0Var2;
    }

    public static zk0 b(zk0 zk0Var, int i16, boolean z16) {
        zk0 zk0VarA = a(zk0Var, z16);
        zk0VarA.k0(i16);
        al0 al0Var = zk0Var.A1;
        if (al0Var != null && al0Var.f394863g != null) {
            sl0 sl0Var = new sl0();
            sl0Var.g(zk0Var.A1.f394863g.f409983d);
            sl0Var.d(zk0Var.A1.f394863g.f409985f);
            sl0Var.i(zk0Var.A1.f394863g.f409991o);
            sl0Var.e(zk0Var.A1.f394863g.f409989m);
            sl0Var.f(zk0Var.A1.f394863g.f409987h);
            zk0VarA.A1.f394863g = sl0Var;
        }
        return zk0VarA;
    }

    public static void c(zk0 zk0Var, zk0 zk0Var2) {
        zk0Var.L0(zk0Var2.C);
        zk0Var.M0(zk0Var2.E);
        zk0Var.N0(zk0Var2.A);
        zk0Var.R0(zk0Var2.f416077d);
        zk0Var.p0(zk0Var2.f416081f);
    }

    public static boolean d(DoFavoriteEvent doFavoriteEvent, i8 i8Var) {
        String str;
        tl0 tl0Var = new tl0();
        tl0Var.o(n(i8Var));
        String strJ = i8Var.j();
        if (strJ == null) {
            doFavoriteEvent.f51437g.f212568l = R.string.cam;
            return false;
        }
        rn0.q qVarU = rn0.q.u(strJ);
        if (qVarU == null) {
            doFavoriteEvent.f51437g.f212568l = R.string.cam;
            return false;
        }
        doFavoriteEvent.f51437g.f212557a = tl0Var;
        bm0 bm0Var = tl0Var.f410836d;
        bm0Var.b(qVarU.f347415d);
        bm0Var.B = qVarU.f347487v;
        bm0Var.C = true;
        int i16 = qVarU.f347435i;
        d4 d4Var = doFavoriteEvent.f51437g;
        if (i16 == 19) {
            d4Var.f212558b = new km0();
            return f(doFavoriteEvent, qVarU, tl0Var, i8Var, false);
        }
        if (i16 == 20) {
            em0 em0Var = new em0();
            em0Var.g(qVarU.f347423f);
            em0Var.d(qVarU.f347427g);
            em0Var.e(qVarU.f347424f0);
            em0Var.f(qVarU.f347499y);
            d4Var.f212560d = qVarU.f347423f;
            d4Var.f212561e = qVarU.f347427g;
            d4Var.f212559c = 15;
            tl0Var.r(em0Var);
            return true;
        }
        if (i16 == 92) {
            e(32, 32, i8Var, qVarU, doFavoriteEvent, tl0Var);
            return true;
        }
        if (i16 == 93) {
            zk0 zk0VarO = o(i8Var, qVarU, 33);
            x74.a aVar = (x74.a) qVarU.x(x74.a.class);
            if (aVar != null && !x8.K0(aVar.f421285d)) {
                tl0Var.f410836d.i(aVar.f421285d);
            }
            tl0Var.f410838f.add(zk0VarO);
            d4Var.f212559c = 33;
            return true;
        }
        switch (i16) {
            case 1:
                break;
            case 2:
                if (!rg0.j1.u().l()) {
                    d4Var.f212568l = R.string.cas;
                    return false;
                }
                com.tencent.mm.pluginsdk.model.app.d dVarO0 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(qVarU.f347459o);
                zk0 zk0Var = new zk0();
                p(zk0Var, i8Var);
                zk0Var.x0(i8Var.P0());
                if (dVarO0 != null) {
                    zk0Var.V = dVarO0.field_fileFullPath;
                }
                String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
                if (w6.k(strPa)) {
                    zk0Var.W = strPa;
                }
                zk0Var.k0(2);
                zk0Var.R0(qVarU.f347423f);
                zk0Var.p0(qVarU.f347427g);
                zk0Var.y0(s9.u(i8Var.G));
                tl0Var.f410838f.add(zk0Var);
                d4Var.f212559c = 2;
                return true;
            case 3:
                e(7, 7, i8Var, qVarU, doFavoriteEvent, tl0Var);
                return true;
            case 4:
                zk0 zk0VarO2 = o(i8Var, qVarU, 4);
                tl0Var.p(zk0VarO2.f416077d);
                tl0Var.e(zk0VarO2.f416081f);
                zk0VarO2.y0(s9.u(i8Var.G));
                tl0Var.f410838f.add(zk0VarO2);
                d4Var.f212559c = 4;
                return true;
            case 5:
                String str2 = qVarU.f347439j;
                if (str2 == null || str2.equals("")) {
                    d4Var.f212568l = R.string.cag;
                    return false;
                }
                tl0Var.f410836d.f(qVarU.f347439j);
                tl0Var.f410836d.i("");
                lm0 lm0Var = new lm0();
                lm0Var.p(qVarU.f347499y);
                lm0Var.m(qVarU.B2);
                mh4.f2 f2Var = (mh4.f2) qVarU.x(mh4.f2.class);
                if (f2Var != null && !x8.K0(f2Var.f305129b)) {
                    StringBuilder sb6 = new StringBuilder();
                    f2Var.c(sb6, null, null, null, 0, 0);
                    lm0Var.s(sb6.toString());
                }
                tl0Var.s(lm0Var);
                tl0Var.j(rn0.f0.e(i8Var, lm0Var));
                zk0 zk0VarO3 = o(i8Var, qVarU, 5);
                tl0Var.f410838f.add(zk0VarO3);
                tl0Var.p(zk0VarO3.f416077d);
                tl0Var.e(zk0VarO3.f416081f);
                d4Var.f212559c = 5;
                return true;
            case 6:
                if (!rg0.j1.u().l()) {
                    d4Var.f212568l = R.string.cas;
                    return false;
                }
                com.tencent.mm.pluginsdk.model.app.d dVarO02 = ((com.tencent.mm.pluginsdk.model.app.e) ((cs.q0) ((ds.q0) bv4.n0.c(ds.q0.class))).aa()).O0(qVarU.f347459o);
                zk0 zk0Var2 = new zk0();
                if (dVarO02 != null) {
                    ((if3.k) ((q70.l) bv4.n0.c(q70.l.class))).Ka(i8Var.getMsgId(), i8Var.V0());
                    zk0Var2.V = dVarO02.field_fileFullPath;
                }
                p(zk0Var2, i8Var);
                zk0Var2.x0(i8Var.P0());
                zk0Var2.k0(8);
                zk0Var2.l0(qVarU.f347455n);
                String strPa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
                if (w6.k(strPa2)) {
                    zk0Var2.W = strPa2;
                } else {
                    zk0Var2.B0(true);
                }
                zk0Var2.R0(qVarU.f347423f);
                zk0Var2.p0(qVarU.f347427g);
                tl0Var.f410838f.add(zk0Var2);
                d4Var.f212561e = qVarU.f347423f;
                d4Var.f212559c = 8;
                return true;
            case 7:
                String str3 = qVarU.f347459o;
                if (str3 == null || str3.length() == 0) {
                    d4Var.f212568l = R.string.cad;
                } else if (!rg0.j1.u().l()) {
                    d4Var.f212568l = R.string.cas;
                    return false;
                }
                d4Var.f212568l = R.string.cak;
                return false;
            default:
                switch (i16) {
                    case 10:
                        sl0 sl0Var = new sl0();
                        sl0Var.g(qVarU.f347423f);
                        sl0Var.d(qVarU.f347427g);
                        sl0Var.i(qVarU.f347408b0);
                        sl0Var.e(qVarU.f347412c0);
                        sl0Var.f(qVarU.f347499y);
                        d4Var.f212560d = qVarU.f347423f;
                        d4Var.f212561e = qVarU.f347427g;
                        d4Var.f212559c = 10;
                        tl0Var.m(sl0Var);
                        break;
                    case 13:
                        sl0 sl0Var2 = new sl0();
                        sl0Var2.g(qVarU.f347423f);
                        sl0Var2.d(qVarU.f347427g);
                        sl0Var2.i(qVarU.f347432h0);
                        sl0Var2.e(qVarU.f347436i0);
                        sl0Var2.f(qVarU.f347499y);
                        d4Var.f212560d = qVarU.f347423f;
                        d4Var.f212561e = qVarU.f347427g;
                        d4Var.f212559c = 11;
                        tl0Var.m(sl0Var2);
                        break;
                    case 24:
                        d4Var.f212558b = new km0();
                        break;
                    case 33:
                    case 36:
                        wk0 wk0Var = new wk0();
                        wk0Var.f413500d = qVarU.f347430g2;
                        wk0Var.f413501e = qVarU.f347434h2;
                        wk0Var.f413502f = qVarU.f347494w2;
                        wk0Var.f413503g = qVarU.f347502y2;
                        wk0Var.f413505i = qVarU.f347426f2;
                        wk0Var.f413506m = qVarU.f347491w;
                        wk0Var.f413508o = qVarU.f347462o2;
                        wk0Var.f413504h = qVarU.f347438i2;
                        rn0.a aVar2 = (rn0.a) qVarU.x(rn0.a.class);
                        if (aVar2 != null) {
                            wk0Var.f413512s = aVar2.f347176p;
                            wk0Var.f413510q = aVar2.f347181u;
                            wk0Var.f413511r = aVar2.f347182v;
                        }
                        wk0Var.f413507n = qVarU.f347498x2;
                        zk0 zk0Var3 = new zk0();
                        p(zk0Var3, i8Var);
                        zk0Var3.x0(i8Var.P0());
                        zk0Var3.k0(19);
                        String strPa3 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
                        if (x8.K0(strPa3)) {
                            zk0Var3.B0(true);
                        }
                        if (w6.k(strPa3)) {
                            zk0Var3.W = strPa3;
                        }
                        zk0Var3.R0(qVarU.f347423f);
                        zk0Var3.p0(qVarU.f347427g);
                        tl0Var.f410838f.add(zk0Var3);
                        tl0Var.p(qVarU.f347423f);
                        bm0Var.g(com.tencent.mm.storage.d3.E4(i8Var.V0()) ? 22 : 21);
                        d4Var.f212560d = qVarU.f347423f;
                        d4Var.f212561e = qVarU.f347427g;
                        d4Var.f212559c = 19;
                        tl0Var.b(wk0Var);
                        break;
                    case 51:
                    case 106:
                    case 129:
                        pp2.i iVar = (pp2.i) qVarU.x(pp2.i.class);
                        if (iVar != null) {
                            um2 um2Var = iVar.f329481b;
                            tl0Var.p(iVar.g() + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cd7));
                            tl0Var.e(um2Var.getString(4));
                            tl0Var.g(um2Var);
                            d4Var.f212559c = 20;
                            break;
                        }
                        break;
                    case 53:
                    case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                    case 60:
                        break;
                    case 68:
                        com.tencent.mm.pluginsdk.ui.tools.h0 h0Var = (com.tencent.mm.pluginsdk.ui.tools.h0) qVarU.x(com.tencent.mm.pluginsdk.ui.tools.h0.class);
                        if (q9.b(h0Var)) {
                            hk.k kVar = new hk.k();
                            try {
                                hk.g gVarB = kVar.B(h0Var.f181205b, new JSONObject(h0Var.f181207d).getJSONObject("favOptions"));
                                if (gVarB != null) {
                                    kVar.z(gVarB, null, doFavoriteEvent, tl0Var, bm0Var, new hl0());
                                    break;
                                }
                            } catch (JSONException e16) {
                                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.GetFavDataSource", e16, "doFillAppMsgFavEventInfo liteApp err", new Object[0]);
                                return false;
                            }
                        }
                        break;
                    case WXMediaMessage.IMediaObject.TYPE_MUSIC_VIDEO /* 76 */:
                        e(21, 29, i8Var, qVarU, doFavoriteEvent, tl0Var);
                        break;
                    case 120:
                        pp2.g gVar = (pp2.g) qVarU.x(pp2.g.class);
                        if (gVar != null) {
                            om2 om2Var = gVar.f329451b;
                            tl0Var.p(om2Var.getString(1) + com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.nd8));
                            tl0Var.e(om2Var.getString(2));
                            tl0Var.Q = om2Var;
                            bm0 bm0Var2 = tl0Var.f410836d;
                            if (bm0Var2 != null) {
                                long j16 = om2Var.getLong(0);
                                if (j16 == 0) {
                                    str = "0";
                                } else if (j16 > 0) {
                                    str = Long.toString(j16, 10);
                                } else {
                                    char[] cArr = new char[64];
                                    long j17 = (j16 >>> 1) / 5;
                                    long j18 = 10;
                                    int i17 = 63;
                                    cArr[63] = Character.forDigit((int) (j16 - (j17 * j18)), 10);
                                    for (long j19 = 0; j17 > j19; j19 = 0) {
                                        i17--;
                                        cArr[i17] = Character.forDigit((int) (j17 % j18), 10);
                                        j17 /= j18;
                                    }
                                    str = new String(cArr, i17, 64 - i17);
                                }
                                bm0Var2.i(str);
                            }
                            d4Var.f212559c = 34;
                            break;
                        }
                        break;
                    default:
                        d4Var.f212568l = R.string.cak;
                        break;
                }
                return false;
        }
        d4Var.f212557a = tl0Var;
        d4Var.f212561e = qVarU.f347423f;
        d4Var.f212559c = 1;
        return true;
    }

    public static void e(int i16, int i17, i8 i8Var, rn0.q qVar, DoFavoriteEvent doFavoriteEvent, tl0 tl0Var) {
        zk0 zk0VarO = o(i8Var, qVar, i17);
        com.tencent.mm.pluginsdk.ui.tools.i0 i0Var = (com.tencent.mm.pluginsdk.ui.tools.i0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.i0.class);
        if (i0Var != null && !x8.K0(i0Var.f181246t)) {
            tl0Var.f410836d.i(i0Var.f181246t);
        }
        tl0Var.f410838f.add(zk0VarO);
        doFavoriteEvent.f51437g.f212559c = i16;
    }

    public static boolean f(DoFavoriteEvent doFavoriteEvent, rn0.q qVar, tl0 tl0Var, i8 i8Var, boolean z16) {
        Iterator it;
        zk0 zk0Var;
        zk0 zk0VarA;
        int i16;
        zk0 zk0VarB;
        int i17;
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        hq hqVar = recordOperationEvent.f52012g;
        int i18 = 0;
        hqVar.f213060a = 0;
        hqVar.f213061b = qVar.f347428g0;
        recordOperationEvent.e();
        s95 s95Var = recordOperationEvent.f52013h.f213178a;
        zk0 zk0Var2 = null;
        if (s95Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, parse record msg null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cam;
            return false;
        }
        if (TextUtils.isEmpty(s95Var.f409733d)) {
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                s95Var.f409733d = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.hsy);
            } else {
                String strM = nt0.w1.m();
                p53.u0 u0Var = (p53.u0) bv4.n0.c(p53.u0.class);
                String strG0 = i8Var.G0();
                ((o53.a) u0Var).getClass();
                String strF = nt0.x1.f(strG0);
                if (strM.equals(strF)) {
                    s95Var.f409733d = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cc6, strM);
                } else {
                    s95Var.f409733d = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.cc5, strM, strF);
                }
            }
        }
        String str = s95Var.f409733d;
        String str2 = qVar.f347423f;
        boolean z17 = x8.f182599a;
        if (str == null) {
            str = str2;
        }
        tl0Var.p(str);
        LinkedList linkedList = s95Var.f409735f;
        Iterator it5 = linkedList.iterator();
        int i19 = 0;
        while (it5.hasNext()) {
            zk0 zk0Var3 = (zk0) it5.next();
            int i26 = i19 + 1;
            String str3 = (i8Var.J0() != 1 || com.tencent.mm.storage.d3.E4(i8Var.V0()) || i8Var.V0().equals("filehelper")) ? String.format("%d$%d", Long.valueOf(i8Var.P0()), Integer.valueOf(i19)) : String.format("%s#%d$%d", i8Var.V0(), Long.valueOf(i8Var.P0()), Integer.valueOf(i19));
            int i27 = zk0Var3.I;
            switch (i27) {
                case 1:
                    it = it5;
                    zk0Var = zk0Var2;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(1);
                    zk0VarA.p0(zk0Var3.f416081f);
                    doFavoriteEvent.f51437g.f212558b.f403240d++;
                    break;
                case 2:
                    it = it5;
                    String strV0 = i8Var.V0();
                    long msgId = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(2);
                    RecordOperationEvent recordOperationEvent2 = new RecordOperationEvent();
                    hq hqVar2 = recordOperationEvent2.f52012g;
                    hqVar2.f213060a = 1;
                    hqVar2.f213062c = zk0Var3;
                    hqVar2.f213063d = msgId;
                    hqVar2.f213064e = strV0;
                    recordOperationEvent2.e();
                    iq iqVar = recordOperationEvent2.f52013h;
                    if (x8.K0(iqVar.f213179b) && x8.K0(iqVar.f213180c)) {
                        zk0Var = null;
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneImgItem:not record plugin ? get paths error", null);
                    } else {
                        zk0Var = null;
                    }
                    zk0VarA.V = iqVar.f213179b;
                    zk0VarA.W = iqVar.f213180c;
                    zk0VarA.B0(false);
                    zk0VarA.A0(false);
                    doFavoriteEvent.f51437g.f212558b.f403241e++;
                    break;
                case 3:
                    it = it5;
                    String strV02 = i8Var.V0();
                    long msgId2 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(3);
                    if (x8.K0(zk0Var3.G1)) {
                        i16 = 1;
                    } else {
                        RecordOperationEvent recordOperationEvent3 = new RecordOperationEvent();
                        hq hqVar3 = recordOperationEvent3.f52012g;
                        hqVar3.f213060a = 1;
                        hqVar3.f213062c = zk0Var3;
                        hqVar3.f213063d = msgId2;
                        hqVar3.f213064e = strV02;
                        recordOperationEvent3.e();
                        iq iqVar2 = recordOperationEvent3.f52013h;
                        if (x8.K0(iqVar2.f213179b) && x8.K0(iqVar2.f213180c)) {
                            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneImgItem:not record plugin ? get paths error", null);
                        }
                        zk0VarA.V = iqVar2.f213179b;
                        zk0VarA.r0(zk0Var3.f416120y);
                        i16 = 1;
                        zk0VarA.B0(true);
                        zk0VarA.A0(false);
                        zk0VarA.l0(zk0Var3.K);
                    }
                    doFavoriteEvent.f51437g.f212558b.f403242f += i16;
                    zk0Var = null;
                    break;
                case 4:
                case 15:
                    it = it5;
                    String strV03 = i8Var.V0();
                    long msgId3 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    c(zk0VarA, zk0Var3);
                    if (zk0Var3.I == 15) {
                        zk0VarA.k0(15);
                    } else {
                        zk0VarA.k0(4);
                    }
                    RecordOperationEvent recordOperationEvent4 = new RecordOperationEvent();
                    hq hqVar4 = recordOperationEvent4.f52012g;
                    hqVar4.f213060a = 1;
                    hqVar4.f213062c = zk0Var3;
                    hqVar4.f213063d = msgId3;
                    hqVar4.f213064e = strV03;
                    recordOperationEvent4.e();
                    iq iqVar3 = recordOperationEvent4.f52013h;
                    if (x8.K0(iqVar3.f213179b) && x8.K0(iqVar3.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneVideoItem:not record plugin ? get paths error", null);
                    }
                    zk0VarA.A0(false);
                    zk0VarA.V = iqVar3.f213179b;
                    zk0VarA.A1 = zk0Var3.A1;
                    zk0VarA.B0(false);
                    zk0VarA.W = iqVar3.f213180c;
                    zk0VarA.r0(zk0Var3.f416120y);
                    doFavoriteEvent.f51437g.f212558b.f403243g++;
                    zk0Var = null;
                    break;
                case 5:
                    it = it5;
                    String strV04 = i8Var.V0();
                    long msgId4 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    c(zk0VarA, zk0Var3);
                    zk0VarA.k0(5);
                    RecordOperationEvent recordOperationEvent5 = new RecordOperationEvent();
                    hq hqVar5 = recordOperationEvent5.f52012g;
                    hqVar5.f213060a = 1;
                    hqVar5.f213062c = zk0Var3;
                    hqVar5.f213063d = msgId4;
                    hqVar5.f213064e = strV04;
                    recordOperationEvent5.e();
                    iq iqVar4 = recordOperationEvent5.f52013h;
                    if (x8.K0(iqVar4.f213179b) && x8.K0(iqVar4.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneUrlItem:not record plugin ? get paths error", null);
                    }
                    if ((x8.K0(iqVar4.f213180c) || !w6.k(iqVar4.f213180c)) && (x8.K0(zk0Var3.f416085h) || x8.K0(zk0Var3.f416093m))) {
                        zk0VarA.B0(true);
                    } else {
                        zk0VarA.W = iqVar4.f213180c;
                        zk0VarA.B0(false);
                    }
                    al0 al0Var = zk0Var3.A1;
                    if (al0Var != null && al0Var.f394862f != null) {
                        lm0 lm0Var = new lm0();
                        lm0Var.r(zk0Var3.A1.f394862f.f404218d);
                        lm0Var.j(zk0Var3.A1.f394862f.f404220f);
                        lm0Var.p(zk0Var3.A1.f394862f.f404224m);
                        lm0Var.o(zk0Var3.A1.f394862f.f404226o);
                        lm0Var.i(zk0Var3.A1.f394862f.f404222h);
                        lm0Var.m(zk0Var3.A1.f394862f.f404234w);
                        lm0Var.k(zk0Var3.A1.f394862f.A);
                        zk0VarA.A1.f394862f = lm0Var;
                    }
                    doFavoriteEvent.f51437g.f212558b.f403244h++;
                    zk0Var = null;
                    break;
                case 6:
                    it = it5;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(6);
                    al0 al0Var2 = zk0Var3.A1;
                    if (al0Var2 != null && al0Var2.f394861e != null) {
                        il0 il0Var = new il0();
                        il0Var.w(zk0Var3.A1.f394861e.f401693m);
                        il0Var.x(zk0Var3.A1.f394861e.f401689f);
                        il0Var.y(zk0Var3.A1.f394861e.f401687d);
                        il0Var.G(zk0Var3.A1.f394861e.f401691h);
                        il0Var.E(zk0Var3.A1.f394861e.f401695o);
                        il0Var.D(zk0Var3.A1.f394861e.f401697q);
                        il0Var.A(zk0Var3.A1.f394861e.f401699s);
                        il0Var.z(zk0Var3.A1.f394861e.f401701u);
                        il0Var.B(zk0Var3.A1.f394861e.f401703w);
                        il0Var.C(zk0Var3.A1.f394861e.f401705y);
                        il0Var.u(zk0Var3.A1.f394861e.A);
                        il0Var.s(zk0Var3.A1.f394861e.C);
                        il0Var.t(zk0Var3.A1.f394861e.E);
                        zk0VarA.A1.f394861e = il0Var;
                    }
                    doFavoriteEvent.f51437g.f212558b.f403245i++;
                    zk0Var = null;
                    break;
                case 7:
                    it = it5;
                    String strV05 = i8Var.V0();
                    long msgId5 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    c(zk0VarA, zk0Var3);
                    zk0VarA.G0(zk0Var3.f416078d2);
                    zk0VarA.H0(zk0Var3.f416082f2);
                    zk0VarA.k0(7);
                    RecordOperationEvent recordOperationEvent6 = new RecordOperationEvent();
                    hq hqVar6 = recordOperationEvent6.f52012g;
                    hqVar6.f213060a = 1;
                    hqVar6.f213062c = zk0Var3;
                    hqVar6.f213063d = msgId5;
                    hqVar6.f213064e = strV05;
                    recordOperationEvent6.e();
                    iq iqVar5 = recordOperationEvent6.f52013h;
                    if (x8.K0(iqVar5.f213179b) && x8.K0(iqVar5.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneMusicItem:not record plugin ? get paths error", null);
                    }
                    zk0VarA.W = iqVar5.f213180c;
                    zk0VarA.B0(false);
                    doFavoriteEvent.f51437g.f212558b.f403246m++;
                    zk0Var = null;
                    break;
                case 8:
                    it = it5;
                    String strV06 = i8Var.V0();
                    long msgId6 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    c(zk0VarA, zk0Var3);
                    zk0VarA.k0(8);
                    RecordOperationEvent recordOperationEvent7 = new RecordOperationEvent();
                    hq hqVar7 = recordOperationEvent7.f52012g;
                    hqVar7.f213060a = 1;
                    hqVar7.f213062c = zk0Var3;
                    hqVar7.f213063d = msgId6;
                    hqVar7.f213064e = strV06;
                    recordOperationEvent7.e();
                    iq iqVar6 = recordOperationEvent7.f52013h;
                    if (x8.K0(iqVar6.f213179b) && x8.K0(iqVar6.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneFileItem:not record plugin ? get paths error", null);
                    }
                    zk0VarA.V = iqVar6.f213179b;
                    zk0VarA.W = iqVar6.f213180c;
                    zk0VarA.A0(false);
                    zk0VarA.l0(zk0Var3.K);
                    doFavoriteEvent.f51437g.f212558b.f403247n++;
                    zk0Var = null;
                    break;
                case 9:
                case 13:
                case 18:
                case 21:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 30:
                case 34:
                default:
                    it = it5;
                    zk0Var = zk0Var2;
                    i26--;
                    zk0VarA = zk0Var;
                    break;
                case 10:
                    it = it5;
                    zk0VarB = b(zk0Var3, i27, z16);
                    doFavoriteEvent.f51437g.f212558b.f403249p++;
                    zk0VarA = zk0VarB;
                    zk0Var = null;
                    break;
                case 11:
                    it = it5;
                    zk0VarB = b(zk0Var3, i27, z16);
                    doFavoriteEvent.f51437g.f212558b.f403250q++;
                    zk0VarA = zk0VarB;
                    zk0Var = null;
                    break;
                case 12:
                case 14:
                    it = it5;
                    zk0VarB = a(zk0Var3, z16);
                    zk0VarB.k0(14);
                    al0 al0Var3 = zk0Var3.A1;
                    if (al0Var3 != null && al0Var3.f394864h != null) {
                        em0 em0Var = new em0();
                        em0Var.g(zk0Var3.A1.f394864h.f398288d);
                        em0Var.d(zk0Var3.A1.f394864h.f398290f);
                        em0Var.e(zk0Var3.A1.f394864h.f398294m);
                        em0Var.f(zk0Var3.A1.f394864h.f398292h);
                        zk0VarB.A1.f394864h = em0Var;
                    }
                    doFavoriteEvent.f51437g.f212558b.f403253t++;
                    zk0VarA = zk0VarB;
                    zk0Var = null;
                    break;
                case 16:
                    it = it5;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(16);
                    zk0VarA.p0(zk0Var3.f416081f);
                    doFavoriteEvent.f51437g.f212558b.f403254u++;
                    zk0Var = null;
                    break;
                case 17:
                    it = it5;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.R0(zk0Var3.f416077d);
                    zk0VarA.p0(zk0Var3.f416081f);
                    zk0VarA.A0(false);
                    zk0VarA.k0(17);
                    zk0VarA.E0(zk0Var3.Q1);
                    zk0VarA.f416102p2 = v1.b(zk0Var3.Q1, str3, i8Var.V0(), i8Var.getMsgId());
                    zk0Var = null;
                    break;
                case 19:
                    it = it5;
                    String strV07 = i8Var.V0();
                    long msgId7 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.R0(zk0Var3.f416077d);
                    zk0VarA.p0(zk0Var3.f416081f);
                    zk0VarA.k0(19);
                    RecordOperationEvent recordOperationEvent8 = new RecordOperationEvent();
                    hq hqVar8 = recordOperationEvent8.f52012g;
                    hqVar8.f213060a = 1;
                    hqVar8.f213062c = zk0Var3;
                    hqVar8.f213063d = msgId7;
                    hqVar8.f213064e = strV07;
                    recordOperationEvent8.e();
                    iq iqVar7 = recordOperationEvent8.f52013h;
                    if (x8.K0(iqVar7.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneAppBrandItem:not record plugin ? get paths error", null);
                    } else {
                        zk0VarA.B0(false);
                        zk0VarA.W = iqVar7.f213180c;
                    }
                    al0 al0Var4 = zk0Var3.A1;
                    if (al0Var4 != null && al0Var4.f394875v != null) {
                        wk0 wk0Var = new wk0();
                        wk0 wk0Var2 = zk0Var3.A1.f394875v;
                        wk0Var.f413500d = wk0Var2.f413500d;
                        wk0Var.f413501e = wk0Var2.f413501e;
                        wk0Var.f413502f = wk0Var2.f413502f;
                        wk0Var.f413503g = wk0Var2.f413503g;
                        wk0Var.f413504h = wk0Var2.f413504h;
                        wk0Var.f413505i = wk0Var2.f413505i;
                        wk0Var.f413506m = wk0Var2.f413506m;
                        wk0Var.f413507n = wk0Var2.f413507n;
                        wk0Var.f413512s = wk0Var2.f413512s;
                        wk0Var.f413508o = wk0Var2.f413508o;
                        wk0Var.f413510q = wk0Var2.f413510q;
                        zk0VarA.A1.f394875v = wk0Var;
                    }
                    zk0Var = null;
                    break;
                case 20:
                    it = it5;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(20);
                    zk0VarA.r0(zk0Var3.f416120y);
                    zk0Var = null;
                    break;
                case 22:
                    it = it5;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.R0(zk0Var3.f416077d);
                    zk0VarA.p0(zk0Var3.f416081f);
                    zk0VarA.A1.f394878y = zk0Var3.A1.f394878y;
                    zk0VarA.k0(22);
                    zk0Var = null;
                    break;
                case 29:
                case 32:
                    it = it5;
                    String strV08 = i8Var.V0();
                    long msgId8 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    c(zk0VarA, zk0Var3);
                    al0 al0Var5 = zk0Var3.A1;
                    if (al0Var5 != null) {
                        zk0VarA.A1.C = al0Var5.C;
                    }
                    zk0VarA.G0(zk0Var3.f416078d2);
                    zk0VarA.H0(zk0Var3.f416082f2);
                    zk0VarA.k0(zk0Var3.I);
                    RecordOperationEvent recordOperationEvent9 = new RecordOperationEvent();
                    hq hqVar9 = recordOperationEvent9.f52012g;
                    hqVar9.f213060a = 1;
                    hqVar9.f213062c = zk0Var3;
                    hqVar9.f213063d = msgId8;
                    hqVar9.f213064e = strV08;
                    recordOperationEvent9.e();
                    iq iqVar8 = recordOperationEvent9.f52013h;
                    if (x8.K0(iqVar8.f213179b) && x8.K0(iqVar8.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneMusicItem:not record plugin ? get paths error", null);
                    }
                    zk0VarA.W = iqVar8.f213180c;
                    if (x8.K0(zk0Var3.f416085h) || x8.K0(zk0Var3.f416093m)) {
                        i17 = 1;
                        zk0VarA.B0(true);
                    } else {
                        zk0VarA.B0(false);
                        i17 = 1;
                    }
                    doFavoriteEvent.f51437g.f212558b.f403246m += i17;
                    zk0Var = null;
                    break;
                case 31:
                    it = it5;
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.k0(31);
                    zk0VarA.p0(zk0Var3.f416081f);
                    zk0Var = null;
                    break;
                case 33:
                    String strV09 = i8Var.V0();
                    long msgId9 = i8Var.getMsgId();
                    zk0VarA = a(zk0Var3, z16);
                    c(zk0VarA, zk0Var3);
                    al0 al0Var6 = zk0Var3.A1;
                    if (al0Var6 != null) {
                        zk0VarA.A1.G = al0Var6.G;
                    }
                    zk0VarA.k0(zk0Var3.I);
                    RecordOperationEvent recordOperationEvent10 = new RecordOperationEvent();
                    hq hqVar10 = recordOperationEvent10.f52012g;
                    it = it5;
                    hqVar10.f213060a = 1;
                    hqVar10.f213062c = zk0Var3;
                    hqVar10.f213063d = msgId9;
                    hqVar10.f213064e = strV09;
                    recordOperationEvent10.e();
                    iq iqVar9 = recordOperationEvent10.f52013h;
                    if (x8.K0(iqVar9.f213179b) && x8.K0(iqVar9.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneMusicItem:not record plugin ? get paths error", null);
                    }
                    zk0VarA.W = iqVar9.f213180c;
                    if (x8.K0(zk0Var3.f416085h) || x8.K0(zk0Var3.f416093m)) {
                        zk0VarA.B0(true);
                    } else {
                        zk0VarA.B0(false);
                    }
                    zk0Var = null;
                    break;
                case 35:
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.R0(zk0Var3.f416077d);
                    zk0VarA.p0(zk0Var3.f416081f);
                    zk0VarA.k0(35);
                    zk0VarA.E0(zk0Var3.Q1);
                    zk0VarA.f416102p2 = v1.b(zk0Var3.Q1, str3, i8Var.V0(), i8Var.getMsgId());
                    it = it5;
                    zk0Var = null;
                    break;
                case 36:
                    zk0VarA = a(zk0Var3, z16);
                    zk0VarA.R0(zk0Var3.f416077d);
                    String str4 = zk0Var3.f416081f;
                    if (x8.K0(str4)) {
                        str4 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.za) + zk0Var3.f416077d;
                    }
                    zk0VarA.p0(str4);
                    RecordOperationEvent recordOperationEvent11 = new RecordOperationEvent();
                    hq hqVar11 = recordOperationEvent11.f52012g;
                    hqVar11.f213060a = 1;
                    hqVar11.f213062c = zk0Var3;
                    hqVar11.f213063d = i8Var.getMsgId();
                    hqVar11.f213064e = i8Var.V0();
                    recordOperationEvent11.e();
                    iq iqVar10 = recordOperationEvent11.f52013h;
                    if (x8.K0(iqVar10.f213179b) && x8.K0(iqVar10.f213180c)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.GetFavDataSource", "cloneLiteAppItem:not record plugin ? get paths error", null);
                    }
                    zk0VarA.W = iqVar10.f213180c;
                    hl0 hl0Var = zk0Var3.A1.H;
                    hl0 hl0Var2 = new hl0();
                    hl0Var2.f400874q = hl0Var.f400874q;
                    hl0Var2.f400873p = hl0Var.f400873p;
                    hl0Var2.f400872o = hl0Var.f400872o;
                    hl0Var2.f400875r = hl0Var.f400875r;
                    hl0Var2.f400877t = hl0Var.f400877t;
                    zk0VarA.A1.H = hl0Var2;
                    zk0VarA.k0(36);
                    it = it5;
                    zk0Var = null;
                    break;
            }
            if (zk0VarA != null) {
                zk0VarA.j0(str3);
                zk0VarA.y0(zk0Var3.f416086h2);
                tl0Var.f410838f.add(zk0VarA);
            }
            zk0Var2 = zk0Var;
            i19 = i26;
            it5 = it;
            i18 = 0;
        }
        if (q5.e((zk0) linkedList.get(i18))) {
            doFavoriteEvent.f51437g.f212559c = 18;
            return true;
        }
        doFavoriteEvent.f51437g.f212559c = 14;
        return true;
    }

    public static boolean g(DoFavoriteEvent doFavoriteEvent, int i16, String str) {
        if (doFavoriteEvent == null || x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or image path is empty", null);
            if (doFavoriteEvent == null) {
                return false;
            }
            doFavoriteEvent.f51437g.f212568l = R.string.cac;
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.GetFavDataSource", "do fill event info(fav simple image), path %s sourceType %d", str, Integer.valueOf(i16));
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        zk0Var.k0(2);
        zk0Var.V = str;
        zk0Var.h0(rj.k.g((zk0Var.toString() + 2 + System.currentTimeMillis()).getBytes()));
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 27;
        baVar.f212395f = zk0Var;
        favoriteOperationEvent.e();
        String str2 = favoriteOperationEvent.f51592h.f212475d;
        com.tencent.mm.sdk.platformtools.x.u(str, 150, 150, Bitmap.CompressFormat.JPEG, 90, str2, true);
        zk0Var.W = str2;
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(i16);
        bm0Var.c(System.currentTimeMillis());
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = zk0Var.f416077d;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 2;
        return true;
    }

    public static boolean h(DoFavoriteEvent doFavoriteEvent, int i16, String str, String str2, int i17, String str3, String str4, boolean z16) {
        com.tencent.mm.vfs.x1 x1VarM;
        if (doFavoriteEvent == null || x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or image path is empty", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            return false;
        }
        z7 z7VarA = z7.a(str);
        String str5 = z7VarA.f199965f;
        if (str5 != null) {
            String strK = e8.k(str5, false, false);
            if (!str5.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        long j16 = 0;
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        if (j16 > ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Qb()) {
            doFavoriteEvent.f51437g.f212568l = R.string.cds;
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        zk0Var.V = str;
        zk0Var.k0(4);
        zk0Var.l0(w6.o(str));
        zk0Var.W = str2;
        zk0Var.r0(i17);
        zk0Var.R0(str3);
        zk0Var.p0(str4);
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(i16);
        bm0Var.c(System.currentTimeMillis());
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        String str6 = zk0Var.f416077d;
        d4Var.f212560d = str6;
        d4Var.f212561e = str6;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 4;
        return true;
    }

    public static boolean i(DoFavoriteEvent doFavoriteEvent, int i16, String str, String str2, String str3, boolean z16) {
        com.tencent.mm.vfs.x1 x1VarM;
        if (doFavoriteEvent == null || x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or image path is empty", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            return false;
        }
        z7 z7VarA = z7.a(str);
        String str4 = z7VarA.f199965f;
        if (str4 != null) {
            String strK = e8.k(str4, false, false);
            if (!str4.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
        long j16 = 0;
        if (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) {
            j16 = x1VarM.f199919c;
        }
        ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).getClass();
        if (j16 > ho.c.g()) {
            doFavoriteEvent.f51437g.f212568l = R.string.cds;
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        zk0Var.V = str;
        zk0Var.k0(8);
        zk0Var.l0(w6.o(str));
        zk0Var.B0(true);
        zk0Var.R0(str2);
        zk0Var.p0(str3);
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(i16);
        bm0Var.c(System.currentTimeMillis());
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        String str5 = zk0Var.f416077d;
        d4Var.f212560d = str5;
        d4Var.f212561e = str5;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 8;
        return true;
    }

    public static boolean j(DoFavoriteEvent doFavoriteEvent, long j16, String str) {
        return k(doFavoriteEvent, sn0.g0.ch(str, j16));
    }

    /* JADX WARN: Removed duplicated region for block: B:316:0x0583  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean k(com.tencent.mm.autogen.events.DoFavoriteEvent r20, com.tencent.mm.storage.i8 r21) {
        /*
            Method dump skipped, instructions count: 1935
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.pluginsdk.model.x1.k(com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.storage.i8):boolean");
    }

    public static boolean l(DoFavoriteEvent doFavoriteEvent, Intent intent) {
        if (doFavoriteEvent == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null", null);
            return false;
        }
        double doubleExtra = intent.getDoubleExtra("kwebmap_slat", 0.0d);
        double doubleExtra2 = intent.getDoubleExtra("kwebmap_lng", 0.0d);
        int intExtra = intent.getIntExtra("kwebmap_scale", 0);
        String stringExtra = intent.getStringExtra("Kwebmap_locaion");
        boolean z16 = x8.f182599a;
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = intent.getStringExtra("kPoiName");
        intent.getCharSequenceExtra("kRemark");
        intent.getStringArrayListExtra("kTags");
        String stringExtra3 = intent.getStringExtra("kPoiid");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        boolean booleanExtra = intent.getBooleanExtra("KIsFromPoiList", false);
        String stringExtra4 = intent.getStringExtra("KPoiCategoryTips");
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = intent.getStringExtra("kPoiBusinessHour");
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        String stringExtra6 = intent.getStringExtra("KPoiPhone");
        String str = stringExtra6 != null ? stringExtra6 : "";
        float floatExtra = intent.getFloatExtra("KPoiPriceTips", 0.0f);
        String stringExtra7 = intent.getStringExtra("kBuildingID");
        String stringExtra8 = intent.getStringExtra("kFloorName");
        il0 il0Var = new il0();
        il0Var.w(stringExtra);
        il0Var.x(doubleExtra);
        il0Var.y(doubleExtra2);
        il0Var.G(intExtra);
        il0Var.E(stringExtra2);
        il0Var.D(stringExtra3);
        il0Var.u(booleanExtra);
        il0Var.A(stringExtra4);
        il0Var.z(stringExtra5);
        il0Var.B(str);
        il0Var.C(floatExtra);
        il0Var.s(stringExtra7);
        il0Var.t(stringExtra8);
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        String strS = nt0.w1.s();
        bm0Var.e(strS);
        bm0Var.j(strS);
        bm0Var.g(6);
        bm0Var.c(System.currentTimeMillis());
        tl0Var.i(il0Var);
        tl0Var.o(bm0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 6;
        return true;
    }

    public static boolean m(DoFavoriteEvent doFavoriteEvent, String str, int i16) {
        if (doFavoriteEvent == null || x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.GetFavDataSource", "fill favorite event fail, event is null or image path is empty", null);
            if (doFavoriteEvent == null) {
                return false;
            }
            doFavoriteEvent.f51437g.f212568l = R.string.cac;
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(nt0.w1.s());
        bm0Var.j(nt0.w1.s());
        bm0Var.g(i16);
        bm0Var.c(System.currentTimeMillis());
        tl0Var.o(bm0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212561e = str;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 1;
        return true;
    }

    public static bm0 n(i8 i8Var) {
        bm0 bm0Var = new bm0();
        if (i8Var.J0() == 1) {
            bm0Var.e(nt0.w1.s());
            bm0Var.j(i8Var.V0());
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                bm0Var.f395711o = bm0Var.f395705f;
                bm0Var.f395712p = true;
            }
        } else {
            bm0Var.e(i8Var.V0());
            bm0Var.j(nt0.w1.s());
            if (com.tencent.mm.storage.d3.E4(i8Var.V0())) {
                String strSubstring = i8Var.j() != null ? i8Var.j().substring(0, Math.max(0, i8Var.j().indexOf(58))) : "";
                bm0Var.f395711o = strSubstring;
                bm0Var.f395712p = true;
                if (!x8.K0(strSubstring) && !i8Var.e3()) {
                    i8Var.g1(i8Var.j().substring(bm0Var.f395711o.length() + 1));
                    if (i8Var.j().length() > 0 && '\n' == i8Var.j().charAt(0)) {
                        i8Var.g1(i8Var.j().substring(1));
                    }
                    if (i8Var.l2()) {
                        if (!x8.K0(i8Var.c1()) && i8Var.c1().startsWith(bm0Var.f395711o)) {
                            i8Var.K1(i8Var.c1().substring(bm0Var.f395711o.length() + 1));
                        }
                        if (i8Var.c1().length() > 0 && '\n' == i8Var.c1().charAt(0)) {
                            i8Var.K1(i8Var.c1().substring(1));
                        }
                    }
                }
            }
        }
        bm0Var.g(1);
        bm0Var.c(i8Var.getCreateTime());
        bm0Var.f395715s = i8Var.P0() + "";
        bm0Var.f395716t = true;
        if (i8Var.P0() > 0) {
            bm0Var.i(i8Var.P0() + "");
        }
        return bm0Var;
    }

    public static zk0 o(i8 i8Var, rn0.q qVar, int i16) {
        com.tencent.mm.pluginsdk.ui.tools.i0 i0Var;
        x74.a aVar;
        zk0 zk0Var = new zk0();
        p(zk0Var, i8Var);
        zk0Var.L0(qVar.U);
        zk0Var.M0(qVar.V);
        zk0Var.N0(qVar.f347439j);
        zk0Var.A0(true);
        zk0Var.x0(i8Var.P0());
        String strPa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Pa(i8Var, i8Var.I0(), true);
        boolean z16 = x8.f182599a;
        r6 r6Var = new r6(z7.a(strPa));
        if (r6Var.m()) {
            zk0Var.W = r6Var.o();
        } else {
            zk0Var.B0(true);
            if (i16 == 32 && (i0Var = (com.tencent.mm.pluginsdk.ui.tools.i0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.i0.class)) != null) {
                zk0Var.s0(i0Var.f181228b);
            }
        }
        zk0Var.R0(qVar.f347423f);
        zk0Var.p0(qVar.f347427g);
        zk0Var.c0(qVar.f347506z2);
        zk0Var.k0(i16);
        zk0Var.K0(qVar.V1);
        com.tencent.mm.pluginsdk.ui.tools.i0 i0Var2 = (com.tencent.mm.pluginsdk.ui.tools.i0) qVar.x(com.tencent.mm.pluginsdk.ui.tools.i0.class);
        if (i0Var2 != null) {
            zk0Var.G0(i0Var2.f181228b);
            zk0Var.H0(i0Var2.f181229c);
            if (i16 == 29 || i16 == 32) {
                al0 al0Var = new al0();
                al0Var.C = com.tencent.mm.pluginsdk.ui.tools.i0.f(i0Var2);
                zk0Var.A1 = al0Var;
            }
        }
        if (i16 == 33 && (aVar = (x74.a) qVar.x(x74.a.class)) != null) {
            al0 al0Var2 = new al0();
            al0Var2.G = x74.a.f(aVar);
            zk0Var.A1 = al0Var2;
        }
        return zk0Var;
    }

    public static void p(zk0 zk0Var, i8 i8Var) {
        if (i8Var.J0() != 1) {
            zk0Var.j0(String.valueOf(i8Var.P0()));
            return;
        }
        if (com.tencent.mm.storage.d3.E4(i8Var.V0()) || i8Var.V0().equals("filehelper")) {
            zk0Var.j0(String.valueOf(i8Var.P0()));
            return;
        }
        zk0Var.j0(i8Var.V0() + "#" + String.valueOf(i8Var.P0()));
    }
}
