package d33;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.sdk.platformtools.m2;
import l23.a0;
import l23.b0;
import org.json.JSONException;
import s00.x0;

/* loaded from: classes.dex */
public final class f extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f207789e = "";

    @Override // l23.c0
    public String f() {
        return "liveCustomBusiness";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        m2.j(this.f207789e, "[invoke] data = " + data, null);
        if (kotlin.jvm.internal.o.b(data.optString("type"), "5")) {
            byte[] bArrNc = ((v4) ((x0) n0.c(x0.class))).Nc();
            if (bArrNc != null) {
                if (!(bArrNc.length == 0)) {
                    di5.l lVarR = r();
                    a0 a0Var = new a0();
                    a0Var.put("live_cookie", Base64.encodeToString(bArrNc, 2));
                    m(a0Var);
                    lVarR.invoke(a0Var);
                    return;
                }
            }
            r().invoke(h(-1, ""));
        }
    }
}
