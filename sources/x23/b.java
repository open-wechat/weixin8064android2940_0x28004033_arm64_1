package x23;

import android.graphics.Bitmap;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.h0;
import l23.u;
import l23.x;
import oh5.f0;
import org.json.JSONObject;
import q23.b1;
import q23.p;
import tk0.d0;
import tk0.s;
import wk5.i0;
import wk5.n0;

/* loaded from: classes8.dex */
public final class b extends b0 {
    public static final Bitmap.CompressFormat t(b bVar, JSONObject jSONObject) {
        bVar.getClass();
        return i0.n("jpg", jSONObject.optString("fileType"), true) ? Bitmap.CompressFormat.JPEG : Bitmap.CompressFormat.PNG;
    }

    public static final int u(b bVar, JSONObject jSONObject) {
        bVar.getClass();
        float fOptDouble = (float) jSONObject.optDouble("quality", 1.0d);
        return (int) (fOptDouble >= 0.0f ? fOptDouble > 1.0f ? 100.0f : 100 * fOptDouble : 0.0f);
    }

    @Override // l23.c0
    public String f() {
        return "canvasToFilePath";
    }

    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        boolean zOptBoolean = data.optBoolean("isScreenCanvas", false);
        int iOptInt = data.optInt("canvasId", Integer.MIN_VALUE);
        int iOptInt2 = data.optInt("windowId", Integer.MIN_VALUE);
        String strOptString = data.optString("bizName");
        o.f(strOptString, "optString(...)");
        String strO0 = n0.o0(strOptString, "-", strOptString);
        f0 f0Var = null;
        if (zOptBoolean && iOptInt2 == Integer.MIN_VALUE) {
            m2.e("MicroMsg.MBJsApiCanvasToFilePath", "hy: invalid params: is screen canvas but bot providing windowId", null);
            r().invoke(i(u.f295354a));
            ((d0) ((s) bv4.n0.c(s.class))).da("canvasToFilePath", 600001, "fail:no window id provided when capture screen", strO0);
            return;
        }
        m2.j("MicroMsg.MBJsApiCanvasToFilePath", "invoke canvasToFilePath, canvasId:" + iOptInt + ", windowId: " + iOptInt2 + ", data:" + data, null);
        h0 h0Var = (h0) this.f295323a;
        if (h0Var != null) {
            b1 b1Var = (b1) h0Var;
            b1Var.P(new p(b1Var, new a(this, strO0, data, iOptInt), zOptBoolean, iOptInt2, iOptInt));
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            r().invoke(i(x.f295371e));
            ((d0) ((s) bv4.n0.c(s.class))).da("canvasToFilePath", 7, "fail:context lost", strO0);
        }
    }
}
