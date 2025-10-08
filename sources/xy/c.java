package xy;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.w0;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import org.json.JSONException;
import org.json.JSONObject;
import ox.y1;
import zx.u0;

/* loaded from: classes7.dex */
public abstract class c {

    /* renamed from: a, reason: collision with root package name */
    public final List f428241a;

    /* renamed from: b, reason: collision with root package name */
    public wy.p f428242b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f428243c;

    public c(List list, wy.p pVar) {
        this.f428241a = list;
        this.f428242b = pVar;
        Object objA = r3.a(null, 1, null);
        o0 o0Var = p1.f293214a;
        this.f428243c = y0.a(((b3) objA).plus(b0.f293133a).plus(new w0("EcsShareToContactLogic_WAAPPMsg")));
    }

    public final void a() {
        wy.p pVar = this.f428242b;
        if (pVar != null) {
            u0 u0Var = (u0) pVar;
            y1 y1Var = u0Var.f447865a;
            if (y1Var != null) {
                y1Var.onCancel();
            }
            u0Var.f447865a = null;
        }
        this.f428242b = null;
    }

    public final void b(String msg) {
        kotlin.jvm.internal.o.g(msg, "msg");
        m2.s("EcsShareToContactLogic_Base", "onFail\uff1a ".concat(msg), null);
        wy.p pVar = this.f428242b;
        if (pVar != null) {
            ((u0) pVar).a(msg);
        }
        this.f428242b = null;
    }

    public final void c(boolean z16) throws JSONException {
        wy.p pVar = this.f428242b;
        if (pVar != null) {
            u0 u0Var = (u0) pVar;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("isGroup", z16 ? "1" : "0");
            y1 y1Var = u0Var.f447865a;
            if (y1Var != null) {
                y1Var.c(jSONObject);
            }
            u0Var.f447865a = null;
        }
        this.f428242b = null;
    }
}
