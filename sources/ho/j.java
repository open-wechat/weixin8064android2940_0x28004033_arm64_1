package ho;

import com.tencent.mm.autogen.events.DynamicConfigUpdatedEvent;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import java.util.Map;
import rg0.j1;

/* loaded from: classes7.dex */
public class j {

    /* renamed from: a */
    public final HashMap f263484a = new HashMap();

    /* renamed from: b */
    public volatile boolean f263485b = false;

    public final void a(Map map, boolean z16) {
        String string;
        if (map == null) {
            return;
        }
        HashMap map2 = this.f263484a;
        if (!z16) {
            map2.clear();
        }
        int i16 = 0;
        while (i16 < 10000) {
            String str = "";
            if (z16) {
                StringBuilder sb6 = new StringBuilder(".sysmsg.dynacfg_split.Item");
                sb6.append(i16 == 0 ? "" : Integer.valueOf(i16));
                string = sb6.toString();
            } else {
                StringBuilder sb7 = new StringBuilder(".sysmsg.dynacfg.Item");
                sb7.append(i16 == 0 ? "" : Integer.valueOf(i16));
                string = sb7.toString();
            }
            Object obj = string + ".$key";
            String str2 = (String) map.get(string);
            String str3 = (String) map.get(obj);
            if (str3 == null || x8.K0(str3.trim())) {
                break;
            }
            String strTrim = str3.trim();
            if (str2 != null) {
                str = str2;
            }
            map2.put(strTrim, str);
            i16++;
        }
        map2.toString();
    }

    public int b(String str, int i16) {
        try {
            return Integer.parseInt(d(str));
        } catch (Exception unused) {
            m2.e("MicroMsg.DynamicConfig", "parseInt failed, val:%s, defVal:%d", str, Integer.valueOf(i16));
            return i16;
        }
    }

    public synchronized int c(ur4.d dVar) {
        String str = z.f182616a;
        return b(dVar.i(), ((Integer) dVar.h()).intValue());
    }

    public synchronized String d(String str) {
        if (!this.f263485b) {
            m2.e("MicroMsg.DynamicConfig", "DynamicConfig hadnot load", null);
            f();
        }
        str.trim();
        this.f263484a.get(str);
        return (String) this.f263484a.get(str);
    }

    public synchronized String e(ur4.d dVar) {
        String strD;
        String str = z.f182616a;
        strD = d(dVar.i());
        if (strD == null) {
            strD = (String) dVar.h();
        }
        return strD;
    }

    public final synchronized void f() {
        if (this.f263485b) {
            return;
        }
        j1.i();
        if (j1.u() != null) {
            j1.i();
            if (j1.u().d() != null) {
                j1.i();
                a(da.c((String) j1.u().d().l(278529, null), "sysmsg", null), false);
                j1.i();
                a(da.c((String) j1.u().d().l(278530, null), "sysmsg", null), true);
                this.f263485b = true;
            }
        }
    }

    public synchronized void g(String str, String str2) {
        if (str != null && str2 != null) {
            this.f263484a.put(str, str2);
        }
    }

    public synchronized void h(String str, Map map, boolean z16) {
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.DynamicConfig", "update dynacfg. increment:%b, md5:%s", Boolean.valueOf(z16), w6.q(str));
        if (z16) {
            j1.i();
            j1.u().d().w(278530, str);
        } else {
            j1.i();
            j1.u().d().w(278529, str);
            j1.i();
            j1.u().d().w(278530, "");
        }
        if (map != null) {
            a(map, z16);
        } else {
            a(da.c(str, "sysmsg", null), z16);
        }
        new DynamicConfigUpdatedEvent().e();
    }
}
