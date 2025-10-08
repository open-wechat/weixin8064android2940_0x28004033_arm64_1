package com.tencent.mm.storage;

import java.util.Map;

/* loaded from: classes10.dex */
public class k4 {
    public String A;
    public String B;
    public String C;
    public String D;
    public String E;

    /* renamed from: a, reason: collision with root package name */
    public String f183541a;

    /* renamed from: b, reason: collision with root package name */
    public String f183542b;

    /* renamed from: c, reason: collision with root package name */
    public String f183543c;

    /* renamed from: d, reason: collision with root package name */
    public String f183544d;

    /* renamed from: e, reason: collision with root package name */
    public int f183545e;

    /* renamed from: f, reason: collision with root package name */
    public int f183546f;

    /* renamed from: g, reason: collision with root package name */
    public String f183547g;

    /* renamed from: h, reason: collision with root package name */
    public long f183548h;

    /* renamed from: k, reason: collision with root package name */
    public String f183551k;

    /* renamed from: l, reason: collision with root package name */
    public String f183552l;

    /* renamed from: m, reason: collision with root package name */
    public String f183553m;

    /* renamed from: n, reason: collision with root package name */
    public String f183554n;

    /* renamed from: o, reason: collision with root package name */
    public String f183555o;

    /* renamed from: p, reason: collision with root package name */
    public String f183556p;

    /* renamed from: q, reason: collision with root package name */
    public String f183557q;

    /* renamed from: s, reason: collision with root package name */
    public int f183559s;

    /* renamed from: t, reason: collision with root package name */
    public int f183560t;

    /* renamed from: u, reason: collision with root package name */
    public long f183561u;

    /* renamed from: v, reason: collision with root package name */
    public int f183562v;

    /* renamed from: w, reason: collision with root package name */
    public int f183563w;

    /* renamed from: x, reason: collision with root package name */
    public String f183564x;

    /* renamed from: y, reason: collision with root package name */
    public String f183565y;

    /* renamed from: z, reason: collision with root package name */
    public String f183566z;

    /* renamed from: i, reason: collision with root package name */
    public String f183549i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f183550j = "";

    /* renamed from: r, reason: collision with root package name */
    public boolean f183558r = true;

    public static k4 a(Map map, String str, String str2, String str3) {
        if (map == null) {
            return null;
        }
        k4 k4Var = new k4();
        k4Var.f183549i = str2;
        k4Var.f183541a = str;
        k4Var.f183543c = (String) map.get(".msg.emoji.$idbuffer");
        k4Var.f183542b = (String) map.get(".msg.emoji.$fromusername");
        String str4 = (String) map.get(".msg.emoji.$androidmd5");
        k4Var.f183544d = str4;
        if (str4 == null) {
            k4Var.f183544d = (String) map.get(".msg.emoji.$md5");
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(k4Var.f183544d)) {
            k4Var.f183544d = k4Var.f183544d.toLowerCase();
        }
        try {
            k4Var.f183545e = Integer.valueOf((String) map.get(".msg.emoji.$type")).intValue();
            if (map.get(".msg.emoji.$androidlen") != null) {
                k4Var.f183546f = Integer.valueOf((String) map.get(".msg.emoji.$androidlen")).intValue();
            } else if (map.get(".msg.emoji.$len") != null) {
                k4Var.f183546f = Integer.valueOf((String) map.get(".msg.emoji.$len")).intValue();
            }
            if (map.get(".msg.gameext.$type") != null) {
                Integer.valueOf((String) map.get(".msg.gameext.$type")).intValue();
            }
            if (map.get(".msg.gameext.$content") != null) {
                Integer.valueOf((String) map.get(".msg.gameext.$content")).intValue();
            }
            if (map.get(".msg.emoji.$productid") != null) {
                k4Var.f183547g = (String) map.get(".msg.emoji.$productid");
            }
            if (map.get(".msg.emoji.$cdnurl") != null) {
                k4Var.f183551k = (String) map.get(".msg.emoji.$cdnurl");
            }
            if (map.get(".msg.emoji.$tpurl") != null) {
                k4Var.f183564x = (String) map.get(".msg.emoji.$tpurl");
            }
            if (map.get(".msg.emoji.$tpauthkey") != null) {
                k4Var.f183565y = (String) map.get(".msg.emoji.$tpauthkey");
            }
            if (map.get(".msg.emoji.$designerid") != null) {
                k4Var.f183552l = (String) map.get(".msg.emoji.$designerid");
            }
            if (map.get(".msg.emoji.$thumburl") != null) {
                k4Var.f183553m = (String) map.get(".msg.emoji.$thumburl");
            }
            if (map.get(".msg.emoji.$encrypturl") != null) {
                k4Var.f183554n = (String) map.get(".msg.emoji.$encrypturl");
            }
            if (map.get(".msg.emoji.$aeskey") != null) {
                k4Var.f183555o = (String) map.get(".msg.emoji.$aeskey");
            }
            if (map.get(".msg.emoji.$width") != null) {
                k4Var.f183562v = Integer.valueOf((String) map.get(".msg.emoji.$width")).intValue();
            }
            if (map.get(".msg.emoji.$height") != null) {
                k4Var.f183563w = Integer.valueOf((String) map.get(".msg.emoji.$height")).intValue();
            }
            if (map.get(".msg.emoji.$externurl") != null) {
                k4Var.f183556p = (String) map.get(".msg.emoji.$externurl");
            }
            if (map.get(".msg.emoji.$externmd5") != null) {
                k4Var.f183557q = (String) map.get(".msg.emoji.$externmd5");
            }
            if (map.get(".msg.emoji.$activityid") != null) {
                k4Var.f183566z = (String) map.get(".msg.emoji.$activityid");
            }
            if (map.get(".msg.emoji.$attachedtext") != null) {
                k4Var.B = (String) map.get(".msg.emoji.$attachedtext");
            }
            if (map.get(".msg.emoji.$attachedtextcolor") != null) {
                k4Var.D = (String) map.get(".msg.emoji.$attachedtextcolor");
            }
            if (map.get(".msg.emoji.$lensid") != null) {
                k4Var.C = (String) map.get(".msg.emoji.$lensid");
            }
            if (map.get(".msg.emoji.$linkid") != null) {
                k4Var.A = (String) map.get(".msg.emoji.$linkid");
            }
            if (map.get(".msg.emoji.$desc") != null) {
                k4Var.E = (String) map.get(".msg.emoji.$desc");
            }
            if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                k4Var.f183550j = str3;
            }
            return k4Var;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.emoji.EmojiMsgInfo", "exception:%s", com.tencent.mm.sdk.platformtools.c4.c(e16));
            return null;
        }
    }
}
