package uj2;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.maas.camerafun.MJAuditCaptureSettings;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import iw1.d0;
import iw1.e0;
import kk3.h;
import kotlin.jvm.internal.o;
import oa.b;
import org.json.JSONObject;
import oy1.e;
import yf.c;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f373432a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final String f373433b;

    static {
        c cVar = c.DIMENSION_LEVEL_360;
        f373433b = "\n        {\n        \"level\":2,\n        \"interval\":1.0\n        }\n    ";
    }

    public static MJAuditCaptureSettings a(a aVar, String session, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = true;
        }
        aVar.getClass();
        o.g(session, "session");
        h hVar = h.f290933a;
        String strA = hVar.a("mj".concat(session));
        if (z16) {
            w6.f(strA);
            hVar.a("mj".concat(session));
        }
        String strFa = ((e) ((e0) n0.c(e0.class))).Fa(d0.clicfg_template_record_security_config, f373433b, true);
        if (TextUtils.isEmpty(strFa)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(strFa);
            c cVar = c.DIMENSION_LEVEL_360;
            c cVarA = c.a(jSONObject.optInt(b.LEVEL, 2));
            double dOptDouble = jSONObject.optDouble("interval", 1.0d);
            m2.j("MicroMsg.RecordTemplateConfig", "getMJAuditCaptureSettings level:" + cVarA + " interval:" + dOptDouble + " dir:" + strA, null);
            return new MJAuditCaptureSettings(cVarA, dOptDouble, qf.c.JPEGs, strA, "mjScy");
        } catch (Exception e16) {
            m2.n("MicroMsg.RecordTemplateConfig", e16, "getMJAuditCaptureSettings error", new Object[0]);
            return null;
        }
    }
}
