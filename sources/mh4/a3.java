package mh4;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes9.dex */
public class a3 {

    /* renamed from: d */
    public static final a3 f305013d = new a3();

    /* renamed from: a */
    public z2 f305014a;

    /* renamed from: b */
    public boolean f305015b;

    /* renamed from: c */
    public String f305016c = null;

    public a3() {
        String str = (String) rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FTS_DISCOVERY_RED_XML_STRING, "");
        z2 z2Var = new z2();
        this.f305014a = z2Var;
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            String[] strArrSplit = str.split("&");
            z2Var.f305336a = x8.z1(strArrSplit[0], new Object[0]);
            z2Var.f305337b = x8.D1(strArrSplit[1], 0);
            z2Var.f305338c = x8.D1(strArrSplit[2], 0);
            z2Var.f305339d = x8.E1(strArrSplit[3]);
            z2Var.f305340e = x8.D1(strArrSplit[4], 0);
            z2Var.f305341f = x8.D1(strArrSplit[5], 0);
            z2Var.f305342g = strArrSplit[6];
            z2Var.f305343h = strArrSplit[7];
            z2Var.f305344i = x8.E1(strArrSplit[8]);
            z2Var.f305345j = x8.D1(strArrSplit[9], 0);
            z2Var.f305346k = x8.E1(strArrSplit[10]);
            z2Var.f305347l = x8.D1(strArrSplit[11], 0);
            z2Var.f305348m = x8.D1(strArrSplit[12], 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", "parse %s", str);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearch.WebSearchRedPointMgr", e16, "", new Object[0]);
        }
    }

    public void a(int i16) {
        z2 z2Var = this.f305014a;
        if (z2Var != null) {
            boolean zA = z2Var.a();
            if (this.f305015b && i16 == 1 && !zA) {
                return;
            }
            String str = this.f305014a.f305336a;
            if (str == null || str.equals("null")) {
                str = "";
            }
            if (i16 == 1 && !str.trim().isEmpty()) {
                if (str.equals(this.f305016c)) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", "reportRed, duplicated, redDotId: ".concat(str), null);
                    return;
                }
                this.f305016c = str;
            }
            String str2 = String.format("%d,%d,%s,%d", Integer.valueOf(i16), Integer.valueOf(zA ? 1 : 0), str, Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchRedPointMgr", "report websearch reddot 17513: " + str2, null);
            ql3.f.INSTANCE.kvStat(17513, str2);
            if (i16 != 1 || zA) {
                return;
            }
            this.f305015b = true;
        }
    }

    public void b() {
        String str;
        z2 z2Var = this.f305014a;
        if (z2Var == null) {
            str = "";
        } else {
            str = z2Var.f305336a + "&" + z2Var.f305337b + "&" + z2Var.f305338c + "&" + z2Var.f305339d + "&" + z2Var.f305340e + "&" + z2Var.f305341f + "&" + z2Var.f305342g + "&" + z2Var.f305343h + "&" + z2Var.f305344i + "&" + z2Var.f305345j + "&" + z2Var.f305346k + "&" + z2Var.f305347l + "&" + z2Var.f305348m;
        }
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FTS_DISCOVERY_RED_XML_STRING, str);
    }
}
