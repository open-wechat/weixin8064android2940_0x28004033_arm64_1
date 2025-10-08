package cx1;

import com.eclipsesource.mmv8.V8Array;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.r4;
import kw1.i;
import ym5.l;

/* loaded from: classes8.dex */
public class a extends bx1.a {
    @Override // bx1.b
    public String a() {
        return "debug_alert";
    }

    @Override // bx1.b
    public Object b(V8Array v8Array) {
        r4 r4VarE;
        if (v8Array != null && v8Array.length() >= 1) {
            String string = v8Array.getString(0);
            if (l.e(string)) {
                return null;
            }
            i.a("EdgeComputingJsApiBase", "[EdgeComputingJsApiDebugAlert] logic, msg : " + string);
            if (!l.e(string) && (r4VarE = i.e()) != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                String str = "mmkv_key_log_last_report_time" + xw1.a.f427956b;
                if ((jCurrentTimeMillis - r4VarE.getLong(str, 0L) > 604800000 || i.g()) && xw1.a.a()) {
                    g0.INSTANCE.c(20176, xw1.a.f427956b, 12, 0, 0, string.replace(",", ";"));
                    r4VarE.putLong(str, jCurrentTimeMillis);
                }
            }
        }
        return null;
    }

    @Override // bx1.b
    public int getType() {
        return 1;
    }

    @Override // bx1.b
    public void release() {
    }
}
