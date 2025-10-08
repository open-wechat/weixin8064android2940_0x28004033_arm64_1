package rn0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes10.dex */
public class c extends h {
    public String A;
    public int B;
    public String C;
    public String D;
    public String E;
    public String F;
    public String G;
    public j H;

    /* renamed from: b */
    public String f347216b;

    /* renamed from: c */
    public String f347217c;

    /* renamed from: d */
    public String f347218d;

    /* renamed from: e */
    public String f347219e;

    /* renamed from: f */
    public String f347220f;

    /* renamed from: g */
    public String f347221g;

    /* renamed from: h */
    public String f347222h;

    /* renamed from: i */
    public String f347223i;

    /* renamed from: j */
    public String f347224j;

    /* renamed from: k */
    public String f347225k;

    /* renamed from: l */
    public String f347226l;

    /* renamed from: m */
    public int f347227m;

    /* renamed from: n */
    public String f347228n;

    /* renamed from: o */
    public String f347229o;

    /* renamed from: p */
    public String f347230p;

    /* renamed from: q */
    public String f347231q;

    /* renamed from: r */
    public String f347232r;

    /* renamed from: s */
    public String f347233s;

    /* renamed from: t */
    public String f347234t;

    /* renamed from: u */
    public int f347235u;

    /* renamed from: v */
    public String f347236v;

    /* renamed from: w */
    public String f347237w;

    /* renamed from: x */
    public String f347238x;

    /* renamed from: y */
    public String f347239y;

    /* renamed from: z */
    public String f347240z;

    @Override // rn0.h
    public h a() {
        return new c();
    }

    @Override // rn0.h
    public void c(StringBuilder sb6, q qVar, String str, dm.g gVar, int i16, int i17) {
    }

    @Override // rn0.h
    public void d(Map map, q qVar) {
        if (qVar.f347435i == 2001) {
            j jVar = new j();
            this.H = jVar;
            jVar.d(map, qVar);
            String str = (String) map.get(".msg.appmsg.wcpayinfo.locallogoicon");
            if (str == null) {
                str = "";
            }
            this.f347216b = str;
            String str2 = (String) map.get(".msg.appmsg.wcpayinfo.localbubbleicon");
            if (str2 == null) {
                str2 = "";
            }
            this.f347217c = str2;
            String str3 = (String) map.get(".msg.appmsg.wcpayinfo.effectresource");
            if (str3 == null) {
                str3 = "";
            }
            m2.j("MicroMsg.AppContentC2cMsgPiece", "locallogoicon: %s, localbubbleicon: %s, effectResource: %s", this.f347216b, this.f347217c, str3);
            String str4 = (String) map.get(".msg.appmsg.wcpayinfo.corpname");
            if (str4 == null) {
                str4 = "";
            }
            this.f347218d = str4;
            if (x8.K0(this.H.f347311b)) {
                String str5 = (String) map.get(".msg.appmsg.wcpayinfo.senderc2cshowsourceurl");
                if (str5 == null) {
                    str5 = "";
                }
                this.f347219e = str5;
            } else {
                this.f347219e = this.H.f347311b;
            }
            if (x8.K0(this.H.f347312c)) {
                String str6 = (String) map.get(".msg.appmsg.wcpayinfo.senderc2cshowsourcemd5");
                if (str6 == null) {
                    str6 = "";
                }
                this.f347220f = str6;
            } else {
                this.f347220f = this.H.f347312c;
            }
            if (x8.K0(this.H.f347313d)) {
                String str7 = (String) map.get(".msg.appmsg.wcpayinfo.receiverc2cshowsourceurl");
                if (str7 == null) {
                    str7 = "";
                }
                this.f347221g = str7;
            } else {
                this.f347221g = this.H.f347313d;
            }
            if (x8.K0(this.H.f347314e)) {
                String str8 = (String) map.get(".msg.appmsg.wcpayinfo.receiverc2cshowsourcemd5");
                if (str8 == null) {
                    str8 = "";
                }
                this.f347222h = str8;
            } else {
                this.f347222h = this.H.f347314e;
            }
            if (x8.K0(this.H.f347315f)) {
                String str9 = (String) map.get(".msg.appmsg.wcpayinfo.recshowsourceurl");
                if (str9 == null) {
                    str9 = "";
                }
                this.f347223i = str9;
            } else {
                this.f347223i = this.H.f347315f;
            }
            if (x8.K0(this.H.f347316g)) {
                String str10 = (String) map.get(".msg.appmsg.wcpayinfo.recshowsourcemd5");
                if (str10 == null) {
                    str10 = "";
                }
                this.f347224j = str10;
            } else {
                this.f347224j = this.H.f347316g;
            }
            if (x8.K0(this.H.f347317h)) {
                String str11 = (String) map.get(".msg.appmsg.wcpayinfo.detailshowsourceurl");
                if (str11 == null) {
                    str11 = "";
                }
                this.f347225k = str11;
            } else {
                this.f347225k = this.H.f347317h;
            }
            if (x8.K0(this.H.f347318i)) {
                String str12 = (String) map.get(".msg.appmsg.wcpayinfo.detailshowsourcemd5");
                if (str12 == null) {
                    str12 = "";
                }
                this.f347226l = str12;
            } else {
                this.f347226l = this.H.f347318i;
            }
            this.f347227m = x8.O((String) map.get(".msg.appmsg.wcpayinfo.subtype"), 0);
            String str13 = (String) map.get(".msg.appmsg.wcpayinfo.exclusive_recv_username");
            this.f347228n = str13 != null ? str13 : "";
            if (!x8.K0(this.H.f347326q)) {
                this.f347229o = this.H.f347326q;
            }
            if (!x8.K0(this.H.f347327r)) {
                this.f347230p = this.H.f347327r;
            }
            if (!x8.K0(this.H.f347328s)) {
                this.f347231q = this.H.f347328s;
            }
            if (!x8.K0(this.H.f347329t)) {
                this.f347232r = this.H.f347329t;
            }
            if (!x8.K0(this.H.f347330u)) {
                this.f347233s = this.H.f347330u;
            }
            if (!x8.K0(this.H.f347331v)) {
                this.f347234t = this.H.f347331v;
            }
            j jVar2 = this.H;
            this.f347235u = jVar2.f347332w;
            if (!x8.K0(jVar2.f347333x)) {
                this.f347236v = this.H.f347333x;
            }
            if (!x8.K0(this.H.f347334y)) {
                this.f347237w = this.H.f347334y;
            }
            if (!x8.K0(this.H.f347335z)) {
                this.f347238x = this.H.f347335z;
            }
            if (!x8.K0(this.H.A)) {
                this.f347239y = this.H.A;
            }
            if (!x8.K0(this.H.B)) {
                this.f347240z = this.H.B;
            }
            if (!x8.K0(this.H.C)) {
                this.A = this.H.C;
            }
            j jVar3 = this.H;
            this.B = jVar3.D;
            if (!x8.K0(jVar3.E)) {
                this.C = this.H.E;
            }
            if (!x8.K0(this.H.F)) {
                this.D = this.H.F;
            }
            if (!x8.K0(this.H.G)) {
                this.E = this.H.G;
            }
            if (!x8.K0(this.H.H)) {
                this.F = this.H.H;
            }
            if (x8.K0(this.H.I)) {
                return;
            }
            this.G = this.H.I;
        }
    }
}
