package aw0;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;

@cv4.b
/* loaded from: classes4.dex */
public class g2 extends bv4.w {

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f9761d = new HashMap();

    public static g2 aa() {
        return (g2) bv4.n0.c(g2.class);
    }

    public void da(int i16, dm.g gVar, int i17) {
        if (gVar == null) {
            return;
        }
        String str = gVar.field_fileUrl;
        String str2 = i16 + "";
        HashMap map = this.f9761d;
        f2 f2Var = (f2) map.get(str2);
        if (f2Var == null) {
            f2Var = new f2(this);
        }
        f2Var.f9750d = "";
        f2Var.f9749c = "";
        f2Var.f9747a = "";
        f2Var.f9754h = i17;
        f2Var.f9753g = 1;
        f2Var.f9752f = gVar;
        boolean z16 = x8.f182599a;
        f2Var.f9755i = System.currentTimeMillis();
        map.put(str2, f2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreMediaRpt", "note sns video sendScene %d snsKey[%s] url[%s]", Integer.valueOf(i17), str2, str);
    }

    public void fa(String str, String str2, String str3, String str4, String str5, int i16, int i17) {
        HashMap map = this.f9761d;
        f2 f2Var = (f2) map.get(str2);
        if (f2Var == null) {
            f2Var = new f2(this);
        }
        f2Var.f9747a = str;
        f2Var.f9748b = str2;
        f2Var.f9749c = str3;
        f2Var.f9750d = str4;
        f2Var.f9751e = str5;
        int i18 = f2Var.f9754h;
        if (i18 == 0) {
            i18 = i16;
        }
        f2Var.f9754h = i18;
        f2Var.f9753g = i17;
        boolean z16 = x8.f182599a;
        f2Var.f9755i = System.currentTimeMillis();
        map.put(str2, f2Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreMediaRpt", "note video upload path[%s, %s] toUser %s msgSource %s snsInfoId %s sendScene %d cpStatus %d", str, str2, str3, str4, str5, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    public void ga(int i16, String str, String str2, long j16) {
        if (x8.K0(str) || x8.K0(str2)) {
            return;
        }
        String str3 = i16 + "";
        f2 f2Var = (f2) this.f9761d.get(str3);
        if (f2Var != null) {
            f2Var.f9751e = j16 + "";
            f2Var.f9748b = str2;
            ma(f2Var.f9752f, str3, "", j16);
        }
    }

    public void ma(dm.g gVar, String str, String str2, long j16) {
        if (gVar == null || x8.K0(str)) {
            return;
        }
        rg0.j1.e().j(new d2(this, str, gVar, j16, str2));
    }
}
