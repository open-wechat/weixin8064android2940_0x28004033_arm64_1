package d33;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.plugin.game.model.r0;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import i40.g0;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import l23.a0;
import l23.b0;
import org.json.JSONException;
import vt2.l1;

/* loaded from: classes6.dex */
public final class k extends b0 {

    /* renamed from: e, reason: collision with root package name */
    public final String f207794e = "MBJsApiOpenGameLiteApp";

    @Override // l23.c0
    public String f() {
        return "openGameLiteApp";
    }

    @Override // l23.b0
    public void s(a0 data) throws JSONException, UnsupportedEncodingException {
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("url");
        m2.j(this.f207794e, "url:" + strOptString, null);
        String strOptString2 = data.optString("preInjectData");
        HashMap map = new HashMap();
        if (!x8.K0(strOptString2)) {
            kotlin.jvm.internal.o.d(strOptString2);
            map.put("preInjectData", strOptString2);
        }
        lf0.g gVar = new lf0.g(map);
        g0 g0Var = (g0) n0.c(g0.class);
        l23.e eVar = this.f295323a;
        Context contextB = eVar != null ? eVar.B() : null;
        String string = data.toString();
        String string2 = gVar.toString();
        j jVar = new j(this);
        ((com.tencent.mm.feature.lite.i) g0Var).getClass();
        ((p0) ((l1) n0.c(l1.class))).getClass();
        if (contextB == null) {
            contextB = a3.f181960a;
        }
        r0 r0Var = new r0();
        r0Var.f131993e = strOptString;
        r0Var.jump_url = strOptString;
        aw2.f.s(contextB, r0Var, string, string2, jVar);
    }
}
