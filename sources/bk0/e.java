package bk0;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.b0;
import l23.x;
import l23.z;
import org.json.JSONObject;
import s65.a1;

/* loaded from: classes8.dex */
public abstract class e extends b0 {
    @Override // l23.b0
    public void s(a0 data) {
        o.g(data, "data");
        m2.j("MicroMsg.BaseCoverViewOperator", "invoke, name: " + f() + ", data:" + data + ", biz:" + e().f302069a, null);
        int iU = u(data);
        if (iU != 0) {
            a1.f(new d(this, data, iU));
        } else {
            m2.e("MicroMsg.BaseCoverViewOperator", "hy: operating cover view without viewId is illegal", null);
            t(x.f295370d);
        }
    }

    public final void t(z errOrSuc) {
        o.g(errOrSuc, "errOrSuc");
        if (errOrSuc.f295377a == 0) {
            r().invoke(k());
        } else {
            r().invoke(i(errOrSuc));
        }
    }

    public final int u(JSONObject data) {
        o.g(data, "data");
        return data.optInt("viewId", 0);
    }

    public void v(JSONObject data, j23.i coverViewDelegate) {
        o.g(data, "data");
        o.g(coverViewDelegate, "coverViewDelegate");
    }

    public void w(JSONObject data, Object view, j23.i parent) {
        o.g(data, "data");
        o.g(view, "view");
        o.g(parent, "parent");
    }

    public final void x(Object view, JSONObject data, j23.i coverViewDelegate) {
        o.g(view, "view");
        o.g(data, "data");
        o.g(coverViewDelegate, "coverViewDelegate");
        j23.h hVarC = coverViewDelegate.c(view);
        if (data.has("hide")) {
            if (data.optInt("hide", -1) > 0 || data.optBoolean("hide", false)) {
                hVarC.b(view);
            }
            if (data.optInt("hide", 1) <= 0 || !data.optBoolean("hide", true)) {
                hVarC.a(view);
            }
        }
    }
}
