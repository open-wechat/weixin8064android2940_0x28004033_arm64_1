package com.tencent.mm.storage;

import java.util.Map;

/* loaded from: classes7.dex */
public final class e8 {

    /* renamed from: a */
    public String f183340a = "";

    /* renamed from: b */
    public double f183341b = 0.0d;

    /* renamed from: c */
    public double f183342c = 0.0d;

    /* renamed from: d */
    public int f183343d = 0;

    /* renamed from: e */
    public String f183344e = "";

    /* renamed from: f */
    public String f183345f = "";

    /* renamed from: g */
    public String f183346g = "";

    /* renamed from: h */
    public String f183347h = null;

    /* renamed from: i */
    public String f183348i = null;

    /* renamed from: j */
    public String f183349j = null;

    /* renamed from: k */
    public String f183350k = "";

    /* renamed from: l */
    public String f183351l = "";

    /* renamed from: m */
    public boolean f183352m = false;

    /* renamed from: n */
    public String f183353n = "";

    /* renamed from: o */
    public String f183354o = "";

    /* renamed from: p */
    public String f183355p = "";

    /* renamed from: q */
    public float f183356q = 0.0f;

    /* renamed from: r */
    public String f183357r = "";

    /* renamed from: s */
    public String f183358s = "";

    public static e8 d(String str) {
        e8 e8Var = new e8();
        Map mapC = com.tencent.mm.sdk.platformtools.da.c(str, "msg", null);
        if (mapC != null) {
            String str2 = (String) mapC.get(".msg.location.$fromusername");
            boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (str2 == null) {
                str2 = "";
            }
            e8Var.f183340a = str2;
            e8Var.f183341b = com.tencent.mm.sdk.platformtools.x8.A1((String) mapC.get(".msg.location.$x"));
            e8Var.f183342c = com.tencent.mm.sdk.platformtools.x8.A1((String) mapC.get(".msg.location.$y"));
            String str3 = (String) mapC.get(".msg.location.$label");
            if (str3 == null) {
                str3 = "";
            }
            e8Var.f183344e = str3;
            String str4 = (String) mapC.get(".msg.location.$maptype");
            if (str4 == null) {
                str4 = "";
            }
            e8Var.f183346g = str4;
            e8Var.f183343d = com.tencent.mm.sdk.platformtools.x8.D1((String) mapC.get(".msg.location.$scale"), 0);
            String str5 = (String) mapC.get(".msg.location.$localLocationen");
            if (str5 == null) {
                str5 = "";
            }
            e8Var.f183349j = str5;
            String str6 = (String) mapC.get(".msg.location.$localLocationcn");
            if (str6 == null) {
                str6 = "";
            }
            e8Var.f183347h = str6;
            String str7 = (String) mapC.get(".msg.location.$localLocationtw");
            if (str7 == null) {
                str7 = "";
            }
            e8Var.f183348i = str7;
            String str8 = (String) mapC.get(".msg.location.$poiname");
            if (str8 == null) {
                str8 = "";
            }
            e8Var.f183345f = str8;
            String str9 = (String) mapC.get(".msg.location.$infourl");
            if (str9 == null) {
                str9 = "";
            }
            e8Var.f183350k = str9;
            String str10 = (String) mapC.get(".msg.location.$poiid");
            if (str10 == null) {
                str10 = "";
            }
            e8Var.f183351l = str10;
            e8Var.f183352m = com.tencent.mm.sdk.platformtools.x8.y((String) mapC.get(".msg.location.$isFromPoiList"), false);
            String str11 = (String) mapC.get(".msg.location.$poiCategoryTips");
            if (str11 == null) {
                str11 = "";
            }
            e8Var.f183353n = str11;
            String str12 = (String) mapC.get(".msg.location.$poiBusinessHour");
            if (str12 == null) {
                str12 = "";
            }
            e8Var.f183354o = str12;
            String str13 = (String) mapC.get(".msg.location.$poiPhone");
            if (str13 == null) {
                str13 = "";
            }
            e8Var.f183355p = str13;
            e8Var.f183356q = com.tencent.mm.sdk.platformtools.x8.B1((String) mapC.get(".msg.location.$poiPriceTips"));
            String str14 = (String) mapC.get(".msg.location.$buildingId");
            if (str14 == null) {
                str14 = "";
            }
            e8Var.f183357r = str14;
            String str15 = (String) mapC.get(".msg.location.$floorName");
            e8Var.f183358s = str15 != null ? str15 : "";
        }
        return e8Var;
    }

    public String a() {
        return this.f183345f;
    }

    public boolean b() {
        String str = this.f183345f;
        return (str == null || str.equals("") || this.f183345f.equals("[\u4f4d\u7f6e]")) ? false : true;
    }

    public boolean c() {
        return Math.abs(this.f183342c) <= 180.0d && Math.abs(this.f183341b) <= 90.0d;
    }

    public String toString() {
        return String.format("%d-%d-%d", Integer.valueOf((int) (this.f183341b * 1000000.0d)), Integer.valueOf((int) (this.f183342c * 1000000.0d)), Integer.valueOf(this.f183343d));
    }
}
