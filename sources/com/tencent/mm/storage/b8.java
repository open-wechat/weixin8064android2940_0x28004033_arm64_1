package com.tencent.mm.storage;

import android.text.TextUtils;
import android.util.Base64;
import java.util.Set;
import wq4.vj;
import wq4.wj;

/* loaded from: classes7.dex */
public final class b8 {

    /* renamed from: m */
    public String f183271m;

    /* renamed from: n */
    public String f183272n;

    /* renamed from: o */
    public int f183273o;

    /* renamed from: p */
    public String f183274p;

    /* renamed from: a */
    public String f183259a = "";

    /* renamed from: b */
    public String f183260b = "";

    /* renamed from: c */
    public String f183261c = "";

    /* renamed from: d */
    public String f183262d = "";

    /* renamed from: e */
    public String f183263e = "";

    /* renamed from: f */
    public int f183264f = 0;

    /* renamed from: g */
    public int f183265g = 0;

    /* renamed from: h */
    public String f183266h = "";

    /* renamed from: i */
    public String f183267i = "";

    /* renamed from: j */
    public long f183268j = 0;

    /* renamed from: k */
    public String f183269k = "";

    /* renamed from: l */
    public String f183270l = "";

    /* renamed from: q */
    public int f183275q = 0;

    /* renamed from: r */
    public String f183276r = "";

    /* renamed from: s */
    public String f183277s = "";

    /* renamed from: t */
    public int f183278t = 0;

    /* renamed from: u */
    public String f183279u = "";

    /* renamed from: v */
    public String f183280v = "";

    /* renamed from: w */
    public String f183281w = "";

    /* renamed from: x */
    public String f183282x = "";

    /* renamed from: y */
    public String f183283y = "";

    /* renamed from: z */
    public String f183284z = "";
    public String A = "";
    public String B = "";
    public String C = "";
    public String D = "";
    public String E = "";

    /* JADX WARN: Removed duplicated region for block: B:246:0x0271 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.tencent.mm.storage.b8 i(java.lang.String r16) {
        /*
            Method dump skipped, instructions count: 739
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.storage.b8.i(java.lang.String):com.tencent.mm.storage.b8");
    }

    public static void j(String str, b8 b8Var) {
        int i16 = b8Var.f183275q;
        Set set = nt0.b2.f314095a;
        if (d3.C3(i16)) {
            if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfo", "parseBizNameCard bizNameCardStr is null", null);
                b8Var.f183275q = b8Var.f183275q & (-17) & (-513);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfo", "parseBizNameCard bizNameCardStr size %d", Integer.valueOf(str.length()));
            vj vjVar = new vj();
            try {
                vjVar.parseFrom(Base64.decode(str, 2));
                if (com.tencent.mm.sdk.platformtools.x8.K0(vjVar.f412565d)) {
                    return;
                }
                wj wjVar = new wj();
                wjVar.parseFrom(Base64.decode(vjVar.f412565d, 2));
                if (!com.tencent.mm.sdk.platformtools.x8.K0(wjVar.f413470i)) {
                    b8Var.f183259a = wjVar.f413470i;
                }
                int i17 = wjVar.f413466e;
                if (i17 > 0) {
                    b8Var.f183275q = i17;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(wjVar.f413465d)) {
                    b8Var.f183260b = wjVar.f413465d;
                }
                if (!com.tencent.mm.sdk.platformtools.x8.K0(wjVar.f413467f)) {
                    b8Var.D = wjVar.f413467f;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgInfo", "parseBizNameCard user:[%s] nickname:[%s] verifyflag:[%d] verifyName:[%s]", b8Var.f183259a, b8Var.f183260b, Integer.valueOf(b8Var.f183275q), b8Var.D);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MsgInfo", "parseBizNameCard ex %s", e16.getMessage());
            }
        }
    }

    public int a() {
        return this.f183278t;
    }

    public String b() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f183279u)) {
            String[] strArrSplit = this.f183279u.split("_");
            if (strArrSplit.length > 0) {
                if (strArrSplit.length > 2) {
                    this.f183271m = e9.k().h(strArrSplit[0], strArrSplit[1], strArrSplit[2]);
                } else if (strArrSplit.length == 2) {
                    this.f183271m = e9.k().j(strArrSplit[0], strArrSplit[1]);
                } else {
                    this.f183271m = "";
                }
            }
        }
        return this.f183271m;
    }

    public String c() {
        if (!TextUtils.isEmpty(this.f183260b)) {
            return this.f183260b;
        }
        if (!TextUtils.isEmpty(this.f183261c)) {
            return this.f183261c;
        }
        com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.MsgInfo", "username is nullOrNil", null);
        String str = this.f183259a;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        return str == null ? "" : str;
    }

    public String d() {
        return this.f183259a;
    }

    public String e() {
        return this.f183284z;
    }

    public String f() {
        if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f183279u)) {
            String[] strArrSplit = this.f183279u.split("_");
            if (strArrSplit.length > 0) {
                if (strArrSplit.length <= 2 || !e9.r(strArrSplit[0])) {
                    this.f183272n = e9.k().i(strArrSplit[0]);
                } else {
                    this.f183272n = e9.k().j(strArrSplit[0], strArrSplit[1]);
                }
            }
        }
        return this.f183272n;
    }

    public String g() {
        String str = this.f183270l;
        if (str != null && str.length() > 0) {
            return this.f183270l;
        }
        String str2 = this.f183269k;
        return (str2 == null || str2.length() <= 0) ? Long.toString(this.f183268j) : this.f183269k;
    }

    public int h() {
        return this.f183275q;
    }
}
