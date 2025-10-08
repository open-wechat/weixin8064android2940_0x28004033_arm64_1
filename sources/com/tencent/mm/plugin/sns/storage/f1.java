package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class f1 {

    /* renamed from: a */
    public static final f1 f156255a = new f1();

    public final q84 a(String str, Map map) {
        byte[] bytes;
        SnsMethodCalculate.markStartTimeMs("parseMedia", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
        if (str == null) {
            SnsMethodCalculate.markEndTimeMs("parseMedia", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
            return null;
        }
        if (map == null) {
            SnsMethodCalculate.markEndTimeMs("parseMedia", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
            return null;
        }
        String strConcat = str.concat(".id");
        String strConcat2 = str.concat(".type");
        String strConcat3 = str.concat(".title");
        String strConcat4 = str.concat(".description");
        String strConcat5 = str.concat(".url");
        String strConcat6 = str.concat(".url.$videomd5");
        String strConcat7 = str.concat(".thumb");
        String strConcat8 = str.concat(".url.$type");
        String strConcat9 = str.concat(".thumb.$type");
        String strConcat10 = str.concat(".private");
        String strConcat11 = str.concat(".subType");
        String strConcat12 = str.concat(".userData");
        String strConcat13 = str.concat(".lowBandUrl");
        String strConcat14 = str.concat(".lowBandUrl.$type");
        String strConcat15 = str.concat(".songalbumurl");
        String strConcat16 = str.concat(".songlyric");
        String strConcat17 = str.concat(".attachUrl");
        String strConcat18 = str.concat(".attachUrl.$md5");
        String strConcat19 = str.concat(".url.$md5");
        String strConcat20 = str.concat(".videosize.$attachTotalTime");
        String strConcat21 = str.concat(".attachThumbUrl");
        String strConcat22 = str.concat(".attachShareTitle");
        String strConcat23 = str.concat(".enc");
        String strConcat24 = str.concat(".enc.$key");
        String strConcat25 = str.concat(".url.$token");
        String strConcat26 = str.concat(".url.$enc_idx");
        String strConcat27 = str.concat(".url.$key");
        String strConcat28 = str.concat(".thumb.$token");
        String strConcat29 = str.concat(".thumb.$enc_idx");
        String strConcat30 = str.concat(".thumb.$key");
        String strConcat31 = str.concat(".videoDuration");
        SnsMethodCalculate.markStartTimeMs("fillContentMediaSize", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
        String strConcat32 = str.concat(".size.$width");
        String strConcat33 = str.concat(".size.$height");
        String strConcat34 = str.concat(".size.$totalSize");
        String str2 = (String) map.get(strConcat32);
        String str3 = (String) map.get(strConcat33);
        String str4 = (String) map.get(strConcat34);
        s84 s84Var = new s84();
        s84Var.f409682e = 0.0f;
        s84Var.f409681d = 0.0f;
        s84Var.f409683f = 0.0f;
        if (str2 != null) {
            s84Var.f409681d = tv0.y.o(str2);
        }
        if (str3 != null) {
            s84Var.f409682e = tv0.y.o(str3);
        }
        if (str4 != null) {
            s84Var.f409683f = tv0.y.o(str4);
        }
        SnsMethodCalculate.markEndTimeMs("fillContentMediaSize", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
        String str5 = (String) map.get(strConcat);
        String str6 = (String) map.get(strConcat2);
        String str7 = (String) map.get(strConcat3);
        String str8 = (String) map.get(strConcat4);
        String str9 = (String) map.get(strConcat5);
        String str10 = (String) map.get(strConcat31);
        String str11 = (String) map.get(strConcat10);
        String str12 = (String) map.get(strConcat7);
        String str13 = (String) map.get(strConcat6);
        String str14 = (String) map.get(strConcat8);
        String str15 = (String) map.get(strConcat9);
        String str16 = (String) map.get(strConcat13);
        String str17 = (String) map.get(strConcat14);
        String str18 = (String) map.get(strConcat15);
        String str19 = (String) map.get(strConcat16);
        String str20 = (String) map.get(strConcat11);
        String str21 = (String) map.get(strConcat12);
        String str22 = (String) map.get(strConcat17);
        String str23 = (String) map.get(strConcat18);
        String str24 = (String) map.get(strConcat19);
        String str25 = (String) map.get(strConcat20);
        String str26 = (String) map.get(strConcat21);
        String str27 = (String) map.get(strConcat22);
        String str28 = (String) map.get(strConcat23);
        String str29 = (String) map.get(strConcat24);
        String str30 = (String) map.get(strConcat25);
        String str31 = (String) map.get(strConcat26);
        String str32 = (String) map.get(strConcat27);
        String str33 = (String) map.get(strConcat28);
        String str34 = (String) map.get(strConcat29);
        String str35 = (String) map.get(strConcat30);
        if (str6 == null || x8.K0(str5)) {
            SnsMethodCalculate.markEndTimeMs("parseMedia", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
            return null;
        }
        q84 q84Var = new q84();
        q84Var.f408099d = tv0.y.s(str5);
        q84Var.f408100e = tv0.y.q(str6);
        q84Var.f408108o = tv0.y.s(str7);
        q84Var.f408101f = tv0.y.s(str8);
        q84Var.f408102g = tv0.y.s(str9);
        q84Var.f408103h = tv0.y.q(str14);
        q84Var.f408104i = tv0.y.s(str12);
        q84Var.f408106m = tv0.y.q(str15);
        q84Var.f408107n = tv0.y.q(str11);
        q84Var.f408109p = s84Var;
        q84Var.f408112q = tv0.y.s(str16);
        q84Var.f408114r = tv0.y.q(str17);
        q84Var.P = str18;
        q84Var.Q = str19;
        q84Var.f408120u = tv0.y.s(str21);
        q84Var.f408122v = tv0.y.q(str20);
        q84Var.f408126x = tv0.y.s(str22);
        q84Var.f408132z = tv0.y.s(str23);
        q84Var.f408129y = tv0.y.s(str24);
        q84Var.M = tv0.y.s(str13);
        q84Var.A = tv0.y.q(str25);
        q84Var.B = tv0.y.s(str26);
        q84Var.C = tv0.y.s(str27);
        q84Var.D = tv0.y.q(str28);
        q84Var.E = tv0.y.r(str29);
        String Url = q84Var.f408102g;
        if (Url == null) {
            bytes = "".getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        } else {
            kotlin.jvm.internal.o.f(Url, "Url");
            bytes = Url.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        }
        q84Var.F = rj.k.g(bytes);
        q84Var.G = str30;
        q84Var.H = tv0.y.q(str31);
        q84Var.I = str32;
        q84Var.f408098J = str33;
        q84Var.K = tv0.y.q(str34);
        q84Var.L = str35;
        q84Var.R = tv0.y.o(str10);
        SnsMethodCalculate.markEndTimeMs("parseMedia", "com.tencent.mm.plugin.sns.storage.MediaObjParser");
        return q84Var;
    }
}
