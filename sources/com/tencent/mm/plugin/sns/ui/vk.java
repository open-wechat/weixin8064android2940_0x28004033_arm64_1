package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import gf5.d10;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import java.util.Map;
import wq4.q84;
import wq4.r50;
import wq4.rh4;

/* loaded from: classes7.dex */
public abstract class vk {
    public static final String a(TimeLineObject tlObj) {
        SnsMethodCalculate.markStartTimeMs("getMusicId", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        kotlin.jvm.internal.o.g(tlObj, "tlObj");
        String str = tlObj.Id + "_sns";
        SnsMethodCalculate.markEndTimeMs("getMusicId", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        return str;
    }

    public static final boolean b(TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        if (timeLineObject == null) {
            SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            return false;
        }
        boolean zC = c(a(timeLineObject), d(timeLineObject).d().getListenId());
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        return zC;
    }

    public static final boolean c(String musicId, String str) {
        SnsMethodCalculate.markStartTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        kotlin.jvm.internal.o.g(musicId, "musicId");
        bv4.m mVarC = bv4.n0.c(vj.o6.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        boolean zFc = vj.o6.fc((vj.o6) mVarC, musicId, null, str, null, null, 26, null);
        SnsMethodCalculate.markEndTimeMs("isPlaying", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        return zFc;
    }

    public static final kb0 d(TimeLineObject tlObj) {
        SnsMethodCalculate.markStartTimeMs("parseListenItemFromTimeLineObject", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        kotlin.jvm.internal.o.g(tlObj, "tlObj");
        kb0 kb0Var = new kb0();
        kb0Var.j(new fz());
        kb0Var.g(a(tlObj));
        r50 r50Var = tlObj.ContentObj;
        rh4 rh4Var = r50Var != null ? r50Var.f408762w : null;
        if (!com.tencent.mm.sdk.platformtools.x8.K0(rh4Var != null ? rh4Var.getString(19) : null)) {
            fz fzVarB = f74.w4.b(rh4Var != null ? rh4Var.getString(19) : null);
            if (fzVarB != null) {
                kb0Var.j(fzVarB);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SnsMusicPlayHelper", "parseListenItemFromTimeLineObject failed", null);
            }
            SnsMethodCalculate.markEndTimeMs("parseListenItemFromTimeLineObject", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            return kb0Var;
        }
        r50 r50Var2 = tlObj.ContentObj;
        if ((r50Var2 != null ? r50Var2.f408750h : null) == null || r50Var2.f408750h.size() <= 0) {
            SnsMethodCalculate.markEndTimeMs("parseListenItemFromTimeLineObject", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            return kb0Var;
        }
        fz fzVar = new fz();
        fzVar.A(1);
        q84 q84Var = (q84) tlObj.ContentObj.f408750h.get(0);
        if (q84Var == null) {
            kb0Var.j(fzVar);
            SnsMethodCalculate.markEndTimeMs("parseListenItemFromTimeLineObject", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            return kb0Var;
        }
        d10 d10Var = new d10();
        String str = q84Var.f408108o;
        if (str == null) {
            str = "";
        }
        d10Var.D(str);
        String str2 = q84Var.f408101f;
        if (str2 == null) {
            str2 = "";
        }
        d10Var.C(str2);
        String str3 = tlObj.ContentObj.f408749g;
        if (str3 == null) {
            str3 = "";
        }
        d10Var.B(str3);
        String str4 = q84Var.f408102g;
        if (str4 == null) {
            str4 = "";
        }
        d10Var.z(str4);
        String str5 = tlObj.AppInfo.f397209d;
        if (str5 == null) {
            str5 = "";
        }
        d10Var.y(str5);
        SnsMethodCalculate.markStartTimeMs("getShowCoverUrl", "com.tencent.mm.modelsns.SnsMusicShareObjectUtils");
        String strA = tv0.s.a(tlObj, null);
        SnsMethodCalculate.markEndTimeMs("getShowCoverUrl", "com.tencent.mm.modelsns.SnsMusicShareObjectUtils");
        d10Var.t(strA);
        if (rh4Var != null) {
            String string = rh4Var.getString(15);
            if (string == null) {
                string = "";
            }
            d10Var.x(string);
            String string2 = rh4Var.getString(4);
            if (!(string2 == null || wk5.n0.K(string2))) {
                d10Var.C(rh4Var.getString(4));
            }
            String string3 = rh4Var.getString(11);
            if (string3 == null) {
                string3 = "";
            }
            d10Var.A(string3);
            String string4 = rh4Var.getString(9);
            if (string4 == null) {
                string4 = "";
            }
            d10Var.w(string4);
            String string5 = rh4Var.getString(6);
            if (string5 == null) {
                string5 = "";
            }
            d10Var.f239165s = string5;
            boolean[] zArr = d10Var.f239162p0;
            zArr[13] = true;
            String string6 = rh4Var.getString(5);
            if (string6 == null) {
                string6 = "";
            }
            d10Var.s(string6);
            d10Var.u(rh4Var.getInteger(10));
            String string7 = rh4Var.getString(7);
            if (string7 == null) {
                string7 = "";
            }
            d10Var.f239161p = string7;
            zArr[10] = true;
            d10Var.f239164r = rh4Var.getLong(8);
            zArr[12] = true;
        }
        fzVar.y(d10Var);
        String strM = fzVar.j().m();
        if (strM == null) {
            strM = "";
        }
        fzVar.r(strM);
        String strP = fzVar.j().p();
        if (strP == null) {
            strP = "";
        }
        fzVar.z(strP);
        String strC = fzVar.j().c();
        fzVar.s(strC != null ? strC : "");
        fzVar.t(fzVar.j().f239167u);
        fzVar.w(true);
        kb0Var.j(fzVar);
        SnsMethodCalculate.markEndTimeMs("parseListenItemFromTimeLineObject", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        return kb0Var;
    }

    public static final void e(TimeLineObject tlObj, Context context, int i16) {
        b94.l3 l3VarIa;
        b94.l3 l3VarIa2;
        SnsMethodCalculate.markStartTimeMs("playWithTing", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
        kotlin.jvm.internal.o.g(tlObj, "tlObj");
        kotlin.jvm.internal.o.g(context, "context");
        String strA = a(tlObj);
        kb0 kb0VarD = d(tlObj);
        kb0 kb0Var = new kb0();
        kb0Var.j(kb0VarD.d());
        kb0Var.g("ting_" + kb0VarD.d().e() + '_' + kb0VarD.d().getListenId());
        bv4.m mVarC = bv4.n0.c(vj.o6.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        if (vj.o6.fc((vj.o6) mVarC, strA, null, kb0VarD.d().getListenId(), null, null, 26, null)) {
            bv4.m mVarC2 = bv4.n0.c(vj.o6.class);
            kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
            if (vj.o6.d7((vj.o6) mVarC2, kb0VarD.d().getListenId(), null, null, 6, null) != vj.r9.f383294e && (l3VarIa2 = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ia()) != null) {
                ((b94.n3) l3VarIa2).o0(kb0Var, vc0.TingScene_Moment, 0, tk.f160654d);
            }
            bv4.m mVarC3 = bv4.n0.c(vj.o6.class);
            kotlin.jvm.internal.o.f(mVarC3, "getService(...)");
            vj.o6.V9((vj.o6) mVarC3, null, kb0VarD.d().getListenId(), null, null, 13, null);
            SnsMethodCalculate.markEndTimeMs("playWithTing", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
            return;
        }
        bv4.m mVarC4 = bv4.n0.c(vj.o6.class);
        kotlin.jvm.internal.o.f(mVarC4, "getService(...)");
        if (vj.o6.R7((vj.o6) mVarC4, strA, null, kb0VarD.d().getListenId(), null, null, 26, null)) {
            bv4.m mVarC5 = bv4.n0.c(vj.o6.class);
            kotlin.jvm.internal.o.f(mVarC5, "getService(...)");
            vj.o6.c5((vj.o6) mVarC5, null, kb0VarD.d().getListenId(), null, null, 13, null);
        } else if (!gp.b.C(context) && !gp.b.v(context) && !gp.b.e(context)) {
            vj.o6 o6Var = (vj.o6) bv4.n0.c(vj.o6.class);
            vc0 vc0Var = vc0.TingScene_UnDefined;
            boolean z16 = i16 == 0;
            String str = tlObj.Id;
            if (str == null) {
                str = "";
            }
            x74.e eVar = new x74.e(null, 0, dx0.j.CTRL_INDEX, false, null, null, 0, 0, false, z16, str, null, null, null, null, null, false, false, null, null, false, null, false, 8387067, null);
            Map map = eVar.f421313s.f421321d;
            String str2 = eVar.f421305k;
            if (str2 != null) {
                map.put("sns", str2);
            }
            String str3 = tlObj.UserName;
            if (str3 != null) {
                map.put("sourceuser", str3);
            }
            if (tlObj.ContentObj.f408747e != 47) {
                map.put("baseidissharedfrom3rd", 1);
            }
            ((f74.a) o6Var).Ba(strA, kb0VarD, eVar);
        }
        bv4.m mVarC6 = bv4.n0.c(vj.o6.class);
        kotlin.jvm.internal.o.f(mVarC6, "getService(...)");
        if (vj.o6.d7((vj.o6) mVarC6, kb0VarD.d().getListenId(), null, null, 6, null) != vj.r9.f383294e && (l3VarIa = ((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ia()) != null) {
            ((b94.n3) l3VarIa).o0(kb0Var, vc0.TingScene_Moment, 0, uk.f160703d);
        }
        SnsMethodCalculate.markEndTimeMs("playWithTing", "com.tencent.mm.plugin.sns.ui.SnsMusicPlayHelper");
    }
}
