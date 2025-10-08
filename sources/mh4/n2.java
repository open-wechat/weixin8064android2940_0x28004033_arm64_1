package mh4;

import android.content.SharedPreferences;
import android.util.Base64;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.util.Collections;
import wq4.ef4;
import wq4.ff4;

/* loaded from: classes8.dex */
public abstract class n2 {

    /* renamed from: a, reason: collision with root package name */
    public static ff4 f305243a;

    public static void a(String str) {
        ef4 ef4Var = null;
        if (!cv0.c.f((String) rg0.j1.u().d().l(274436, null)) && nt0.b2.E(str)) {
            if (f305243a == null) {
                c();
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int i16 = 0;
            while (i16 < f305243a.f399022d.size()) {
                ef4 ef4Var2 = (ef4) f305243a.f399022d.get(i16);
                long j16 = (jCurrentTimeMillis - ef4Var2.f398168f) / 86400000;
                int i17 = i16;
                ef4Var2.f398167e *= Math.pow(0.98d, j16);
                ef4Var2.f398168f += j16 * 86400000;
                if (ef4Var2.f398166d.equals(str)) {
                    ef4Var = ef4Var2;
                }
                i16 = i17 + 1;
            }
            if (ef4Var == null) {
                ef4 ef4Var3 = new ef4();
                ef4Var3.f398167e = 1.0d;
                ef4Var3.f398168f = jCurrentTimeMillis;
                ef4Var3.f398166d = str;
                f305243a.f399022d.add(ef4Var3);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchMostSearchBizLogic", "add new use %s", str);
            } else {
                double d16 = ef4Var.f398167e + 1.0d;
                ef4Var.f398167e = d16;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchMostSearchBizLogic", "update use %s %.2f", str, Double.valueOf(d16));
            }
            Collections.sort(f305243a.f399022d, new m2());
            for (int size = f305243a.f399022d.size() - 1; size < f305243a.f399022d.size() && f305243a.f399022d.size() > 8; size++) {
                if (((ef4) f305243a.f399022d.get(size)).f398167e < 0.5d) {
                    f305243a.f399022d.remove(size);
                }
            }
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fts_recent_biz_sp", 0);
            try {
                String strB = b();
                String strEncodeToString = Base64.encodeToString(f305243a.toByteArray(), 0);
                sharedPreferences.edit().putString(strB, strEncodeToString).commit();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearch.WebSearchMostSearchBizLogic", "useBiz pbListString %s", strEncodeToString);
            } catch (IOException unused) {
            }
        }
    }

    public static String b() {
        return "key_pb_most_search_biz_list" + nt0.w1.s();
    }

    public static ff4 c() {
        if (f305243a == null) {
            String strB = b();
            f305243a = new ff4();
            try {
                String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("fts_recent_biz_sp", 0).getString(strB, "");
                if (!x8.K0(string)) {
                    f305243a.parseFrom(Base64.decode(string.getBytes(), 0));
                }
            } catch (Exception unused) {
            }
        }
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            f305243a.f399022d.clear();
        }
        return f305243a;
    }
}
