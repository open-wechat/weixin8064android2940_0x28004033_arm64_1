package mf4;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import kotlin.jvm.internal.o;
import rg0.j1;
import vn.w0;
import wq4.cc4;
import wq4.dc4;

/* loaded from: classes6.dex */
public final class a extends i {
    public a(String str, String str2) {
        cc4 cc4Var = new cc4();
        dc4 dc4Var = new dc4();
        cc4Var.f396310f = w0.n();
        String strJ = j1.b().j();
        o.f(strJ, "getUinString(...)");
        cc4Var.f396309e = Long.parseLong(strJ);
        cc4Var.f396311g = System.currentTimeMillis();
        cc4Var.f396313i = str;
        if (str2 != null) {
            if (str2.length() > 15360) {
                String strSubstring = str2.substring(0, 15360);
                o.f(strSubstring, "substring(...)");
                cc4Var.f396312h = strSubstring;
            } else {
                cc4Var.f396312h = str2;
            }
        }
        l lVar = new l();
        lVar.f66574a = cc4Var;
        lVar.f66575b = dc4Var;
        lVar.f66576c = "/cgi-bin/mmpay-bin/sec/report_mmpaysecreport";
        lVar.f66577d = 28828;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}
