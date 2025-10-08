package nt0;

import wq4.ee4;
import wq4.oh5;

/* loaded from: classes7.dex */
public class na {

    /* renamed from: a */
    public int f314348a = 0;

    /* renamed from: b */
    public int f314349b = 0;

    /* renamed from: c */
    public String f314350c = "";

    /* renamed from: d */
    public String f314351d = "";

    /* renamed from: e */
    public String f314352e = "";

    /* renamed from: f */
    public String f314353f = "";

    /* renamed from: g */
    public String f314354g = "";

    /* renamed from: i */
    public String f314356i = "";

    /* renamed from: h */
    public String f314355h = "";

    public static na a() {
        na naVar = new na();
        naVar.f314348a = 1;
        naVar.f314349b = com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12290, null), 0);
        naVar.f314350c = (String) rg0.j1.u().d().l(12293, null);
        naVar.f314351d = (String) rg0.j1.u().d().l(12292, null);
        naVar.f314352e = (String) rg0.j1.u().d().l(12291, null);
        naVar.f314353f = (String) rg0.j1.u().d().l(12307, null);
        naVar.f314354g = (String) rg0.j1.u().d().l(12324, null);
        naVar.f314356i = (String) rg0.j1.u().d().l(12325, null);
        naVar.f314355h = (String) rg0.j1.u().d().l(12326, null);
        return naVar;
    }

    public static na b() {
        if (com.tencent.mm.sdk.platformtools.x8.j1((Integer) rg0.j1.u().d().l(12289, null), 0) == 0) {
            return null;
        }
        return a();
    }

    public static ee4 e(na naVar) {
        rg0.j1.u().d().w(12289, Integer.valueOf(naVar.f314348a));
        rg0.j1.u().d().w(12290, Integer.valueOf(naVar.f314349b));
        if (ma.a((String) rg0.j1.u().d().l(12293, null), naVar.d())) {
            rg0.j1.u().d().w(12293, naVar.d());
        }
        if (ma.a((String) rg0.j1.u().d().l(12292, null), naVar.c())) {
            rg0.j1.u().d().w(12292, naVar.c());
        }
        if (ma.a((String) rg0.j1.u().d().l(12291, null), naVar.f314352e)) {
            rg0.j1.u().d().w(12291, naVar.f314352e);
        }
        if (ma.a((String) rg0.j1.u().d().l(12307, null), naVar.f314353f)) {
            rg0.j1.u().d().w(12307, naVar.f314353f);
        }
        if (ma.a((String) rg0.j1.u().d().l(12324, null), naVar.f314354g)) {
            rg0.j1.u().d().w(12324, naVar.f314354g);
        }
        if (ma.a((String) rg0.j1.u().d().l(12325, null), naVar.f314356i)) {
            rg0.j1.u().d().w(12325, naVar.f314356i);
        }
        if (ma.a((String) rg0.j1.u().d().l(12326, null), naVar.f314355h)) {
            rg0.j1.u().d().w(12326, naVar.f314355h);
        }
        ee4 ee4Var = new ee4();
        ee4Var.f398123d = 128;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = "";
        oh5Var.f406578e = true;
        ee4Var.f398124e = oh5Var;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = "";
        oh5Var2.f406578e = true;
        ee4Var.f398125f = oh5Var2;
        ee4Var.f398126g = 0;
        oh5 oh5Var3 = new oh5();
        oh5Var3.f406577d = "";
        oh5Var3.f406578e = true;
        ee4Var.f398127h = oh5Var3;
        oh5 oh5Var4 = new oh5();
        oh5Var4.f406577d = "";
        oh5Var4.f406578e = true;
        ee4Var.f398128i = oh5Var4;
        ee4Var.f398129m = 0;
        byte[] bArrO = com.tencent.mm.vfs.w6.O("", 0, -1);
        byte[] bArr = bArrO == null ? new byte[0] : bArrO;
        ee4Var.f398131o = new com.tencent.mm.protobuf.g(bArr, 0, bArr.length);
        ee4Var.f398130n = bArrO == null ? 0 : bArrO.length;
        ee4Var.f398132p = naVar.f314349b;
        ee4Var.f398136t = naVar.f314348a;
        String str = naVar.f314352e;
        if (str == null) {
            str = "";
        }
        ee4Var.f398135s = str;
        String str2 = naVar.f314355h;
        if (str2 == null) {
            str2 = "";
        }
        ee4Var.f398134r = str2;
        String str3 = naVar.f314356i;
        if (str3 == null) {
            str3 = "";
        }
        ee4Var.f398133q = str3;
        ee4Var.f398138v = 0;
        String str4 = naVar.f314353f;
        if (str4 == null) {
            str4 = "";
        }
        ee4Var.D = str4;
        ee4Var.E = 0;
        ee4Var.G = "";
        ee4Var.I = 0;
        ee4Var.H = "";
        String str5 = naVar.f314354g;
        ee4Var.S = str5 != null ? str5 : "";
        return ee4Var;
    }

    public String c() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f314354g)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f314356i)) {
                this.f314351d = "";
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(this.f314355h)) {
                this.f314351d = com.tencent.mm.storage.e9.k().j(this.f314354g, this.f314356i);
            } else {
                this.f314351d = com.tencent.mm.storage.e9.k().h(this.f314354g, this.f314356i, this.f314355h);
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f314351d)) {
            return this.f314351d;
        }
        String str = this.f314355h;
        return str == null ? "" : str;
    }

    public String d() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f314354g)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(this.f314356i) || com.tencent.mm.sdk.platformtools.x8.K0(this.f314355h) || !com.tencent.mm.storage.e9.r(this.f314354g)) {
                this.f314350c = com.tencent.mm.storage.e9.k().i(this.f314354g);
            } else {
                this.f314350c = com.tencent.mm.storage.e9.k().j(this.f314354g, this.f314356i);
            }
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f314350c)) {
            return this.f314350c;
        }
        String str = this.f314356i;
        return str == null ? "" : str;
    }

    public String toString() {
        return "SelfPersonCard{personalCard=" + this.f314348a + ", sex=" + this.f314349b + ", oldProvince='" + this.f314350c + "', oldCity='" + this.f314351d + "', signature='" + this.f314352e + "', weibo='" + this.f314353f + "', countryCode='" + this.f314354g + "', cityCode='" + this.f314355h + "', provinceCode='" + this.f314356i + "'}";
    }
}
