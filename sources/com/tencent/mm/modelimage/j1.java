package com.tencent.mm.modelimage;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import hu0.c3;
import java.util.Map;
import org.json.JSONObject;
import wq4.kh6;

/* loaded from: classes7.dex */
public class j1 implements ap4.f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f66952a;

    public j1(r1 r1Var) {
        this.f66952a = r1Var;
    }

    @Override // ap4.f
    public void a(int i16, String str) throws Throwable {
        r1 r1Var = this.f66952a;
        com.tencent.mm.sdk.platformtools.m2.e(r1Var.f67049d, "onUploadFailure, errCode:%s, uploadID:%s", Integer.valueOf(i16), str);
        Map map = g73.b.f236582a;
        g73.c cVar = new g73.c();
        cVar.f236583a = 3;
        cVar.f236584b = new JSONObject().put("errCode", i16).toString();
        long j16 = r1Var.f67053h;
        r0.c(j16, cVar);
        r0.a(j16);
        r1Var.f67051f.onSceneEnd(3, i16, "", r1Var);
        q1 q1Var = r1Var.B;
        if (q1Var != null) {
            q1Var.a();
        }
    }

    @Override // ap4.f
    public void b(float f16, long j16) throws Throwable {
        r1 r1Var = this.f66952a;
        e0 e0VarQ = r1Var.Q();
        if (e0VarQ != null && e0VarQ.f66876a == r1Var.f67054i) {
            r1Var.V(e0VarQ, (int) j16, 0L, 0, null, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e(r1Var.f67049d, "onUploadFailure, getImg fail, progress:%s, finishedLen:%s", Float.valueOf(f16), Long.valueOf(j16));
        Map map = g73.b.f236582a;
        g73.c cVar = new g73.c();
        cVar.f236583a = 3;
        cVar.f236584b = new JSONObject().put("errCode", -999).toString();
        long j17 = r1Var.f67053h;
        r0.c(j17, cVar);
        r0.a(j17);
        r1Var.f67051f.onSceneEnd(3, -5, "", r1Var);
        q1 q1Var = r1Var.B;
        if (q1Var != null) {
            q1Var.a();
        }
    }

    @Override // ap4.f
    public void c(ap4.k kVar) {
        com.tencent.mm.modelbase.o oVar;
        e0 e0Var;
        String string;
        r1 r1Var;
        String string2;
        r1 r1Var2 = this.f66952a;
        com.tencent.mm.sdk.platformtools.m2.j(r1Var2.f67049d, "upload success, field_aesKey:%s, fileId:%s, fileLen:%s", kVar.f8669b, kVar.f8668a, Long.valueOf(kVar.f8671d));
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        dm.g gVar = new dm.g();
        gVar.field_aesKey = kVar.f8669b;
        gVar.field_fileId = kVar.f8668a;
        gVar.field_filemd5 = kVar.f8670c;
        e0 e0VarQ = r1Var2.Q();
        e0 e0VarU = r1Var2.U();
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var2.f67066w, v55.t.f378974a.d(e0VarQ.l()), e0VarQ.f66880e, "", "");
        if (e0VarU != null) {
            i8 i8VarCh = sn0.g0.ch(e0VarU.f66889n, e0VarU.f66891p);
            if (i8VarCh.getMsgId() > 0) {
                strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Fa(i8VarCh, v55.w.f378982g, null, strBa, false);
            }
        }
        String strBa2 = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var2.f67066w, v55.w.f378983h, e0VarQ.f66881f, "", "");
        gVar.field_thumbimgLength = (int) w6.l(((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(r1Var2.f67066w, v55.w.f378984i, e0VarQ.f66882g, "", ""));
        gVar.field_midimgLength = (int) w6.l(strBa2);
        gVar.field_fileLength = kVar.f8671d;
        c3.Ka().getClass();
        gVar.field_filecrc = CdnLogic.calcFileCrc32(w6.i(strBa, false));
        String str = r1Var2.C;
        a aVarC = a.c(str);
        String strA = (aVarC == null || x8.K0(aVarC.f66809a)) ? "" : a.a(aVarC);
        boolean zK0 = x8.K0(str);
        com.tencent.mm.modelbase.o oVar2 = r1Var2.f67052g;
        String str2 = r1Var2.f67049d;
        if (zK0) {
            String str3 = ("<msg><img aeskey=\"" + gVar.field_aesKey + "\" cdnmidimgurl=\"" + gVar.field_fileId + "\" cdnbigimgurl=\"" + gVar.field_fileId + "\" ") + "cdnthumburl=\"" + gVar.field_fileId + "\" cdnthumbaeskey=\"" + gVar.field_aesKey + "\" cdnthumblength=\"" + gVar.field_thumbimgLength + "\" ";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(str3);
            sb6.append("length=\"");
            int i16 = gVar.field_midimgLength;
            sb6.append(i16 == 0 ? gVar.field_fileLength : i16);
            sb6.append("\" hdlength=\"");
            sb6.append(gVar.field_fileLength);
            sb6.append("\" md5=\"");
            sb6.append(gVar.field_filemd5);
            sb6.append("\" originsourcemd5=\"");
            sb6.append(e0VarQ.f66887l);
            sb6.append("\"/>");
            sb6.append(strA);
            sb6.append("</msg>");
            string = sb6.toString();
            com.tencent.mm.sdk.platformtools.m2.j(str2, "cdn callback new build cdnInfo:%s", string);
            e0Var = e0VarQ;
            r1Var = r1Var2;
            oVar = oVar2;
        } else {
            String str4 = strA;
            Map mapC = da.c(str, "msg", null);
            if (mapC != null) {
                String str5 = x8.K0((String) mapC.get(".msg.img.$originsourcemd5")) ? e0VarQ.f66887l : (String) mapC.get(".msg.img.$originsourcemd5");
                ((kh6) oVar2.f66620a.f66594a).W = str5;
                String str6 = str5;
                if (e0VarQ.f66883h == 0) {
                    StringBuilder sb7 = new StringBuilder("<msg><img aeskey=\"");
                    String str7 = (String) mapC.get(".msg.img.$aeskey");
                    String str8 = gVar.field_aesKey;
                    if (str7 == null) {
                        str7 = str8;
                    }
                    sb7.append(str7);
                    sb7.append("\" cdnmidimgurl=\"");
                    sb7.append(gVar.field_fileId);
                    sb7.append("\" cdnbigimgurl=\"");
                    String str9 = (String) mapC.get(".msg.img.$cdnbigimgurl");
                    String str10 = gVar.field_fileId;
                    if (str9 == null) {
                        str9 = str10;
                    }
                    sb7.append(str9);
                    sb7.append("\" ");
                    String string3 = sb7.toString();
                    StringBuilder sb8 = new StringBuilder();
                    sb8.append(string3);
                    sb8.append("cdnthumburl=\"");
                    String str11 = (String) mapC.get(".msg.img.$cdnthumburl");
                    String str12 = gVar.field_fileId;
                    if (str11 == null) {
                        str11 = str12;
                    }
                    sb8.append(str11);
                    sb8.append("\" cdnthumbaeskey=\"");
                    String str13 = (String) mapC.get(".msg.img.$cdnthumbaeskey");
                    String str14 = gVar.field_aesKey;
                    if (str13 == null) {
                        str13 = str14;
                    }
                    sb8.append(str13);
                    sb8.append("\" cdnthumblength=\"");
                    String str15 = (String) mapC.get(".msg.img.cdnthumblength");
                    String str16 = "" + gVar.field_thumbimgLength;
                    if (str15 == null) {
                        str15 = str16;
                    }
                    sb8.append(str15);
                    sb8.append("\" ");
                    String string4 = sb8.toString();
                    StringBuilder sb9 = new StringBuilder();
                    sb9.append(string4);
                    sb9.append("length=\"");
                    int i17 = gVar.field_midimgLength;
                    sb9.append(i17 == 0 ? gVar.field_fileLength : i17);
                    sb9.append("\" hdlength=\"");
                    String str17 = (String) mapC.get(".msg.img.$hdlength");
                    String str18 = "" + gVar.field_thumbimgLength;
                    if (str17 == null) {
                        str17 = str18;
                    }
                    sb9.append(str17);
                    sb9.append("\" md5=\"");
                    sb9.append(gVar.field_filemd5);
                    sb9.append("\" originsourcemd5=\"");
                    sb9.append(str6);
                    sb9.append("\"/>");
                    sb9.append(str4);
                    sb9.append("</msg>");
                    string2 = sb9.toString();
                } else {
                    StringBuilder sb10 = new StringBuilder("<msg><img aeskey=\"");
                    String str19 = (String) mapC.get(".msg.img.$aeskey");
                    String str20 = gVar.field_aesKey;
                    if (str19 == null) {
                        str19 = str20;
                    }
                    sb10.append(str19);
                    sb10.append("\" cdnmidimgurl=\"");
                    String str21 = (String) mapC.get(".msg.img.$cdnmidimgurl");
                    String str22 = gVar.field_fileId;
                    if (str21 == null) {
                        str21 = str22;
                    }
                    sb10.append(str21);
                    sb10.append("\" cdnbigimgurl=\"");
                    String str23 = (String) mapC.get(".msg.img.$cdnbigimgurl");
                    String str24 = gVar.field_fileId;
                    if (str23 == null) {
                        str23 = str24;
                    }
                    sb10.append(str23);
                    sb10.append("\" ");
                    String string5 = sb10.toString();
                    StringBuilder sb11 = new StringBuilder();
                    sb11.append(string5);
                    sb11.append("cdnthumburl=\"");
                    String str25 = (String) mapC.get(".msg.img.$cdnthumburl");
                    String str26 = gVar.field_fileId;
                    if (str25 == null) {
                        str25 = str26;
                    }
                    sb11.append(str25);
                    sb11.append("\" cdnthumbaeskey=\"");
                    String str27 = (String) mapC.get(".msg.img.$cdnthumbaeskey");
                    String str28 = gVar.field_aesKey;
                    if (str27 == null) {
                        str27 = str28;
                    }
                    sb11.append(str27);
                    sb11.append("\" cdnthumblength=\"");
                    String str29 = (String) mapC.get(".msg.img.cdnthumblength");
                    String str30 = "" + gVar.field_thumbimgLength;
                    if (str29 == null) {
                        str29 = str30;
                    }
                    sb11.append(str29);
                    sb11.append("\" ");
                    string2 = sb11.toString() + "length=\"" + ((String) mapC.get(".msg.img.$length")) + "\" hdlength=\"" + gVar.field_fileLength + "\" md5=\"" + gVar.field_filemd5 + "\" originsourcemd5=\"" + str6 + "\"/>" + str4 + "</msg>";
                }
                string = string2;
                com.tencent.mm.sdk.platformtools.m2.j(str2, "cdn callback rebuild cdnInfo:%s", string);
                r1Var = r1Var2;
                oVar = oVar2;
                e0Var = e0VarQ;
            } else {
                oVar = oVar2;
                e0Var = e0VarQ;
                string = str;
                r1Var = r1Var2;
            }
        }
        r1.L(r1Var, e0Var);
        e0Var.n(string);
        if (r1Var.f67053h != r1Var.f67054i) {
            r1Var.S().n(string);
        }
        g gVar2 = new g();
        gVar2.f216441l = dv0.r1.f216410g;
        gVar2.f216439j = r1Var.L;
        gVar2.f66911o = (kh6) oVar.f66620a.f66594a;
        i8 i8Var = r1Var.f67066w;
        gVar2.f66913q = i8Var;
        gVar2.f66914r = e0Var;
        gVar2.f66915s = kVar.f8672e;
        gVar2.f66912p = gVar;
        gVar2.f66917u = new i1(this, e0Var, gVar);
        gVar2.h(i8Var.V0());
        gVar2.g(i8Var.V0());
        gVar2.f216436g = r1Var.f67055m;
        gVar2.a().a();
    }
}
