package c61;

import android.util.Base64;
import com.tencent.mm.plugin.appbrand.jsapi.m5;
import gl.d4;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ph5.c1;

/* loaded from: classes8.dex */
public final class f extends m5 {
    public static final int CTRL_INDEX = 790;
    public static final String NAME = "onNFCDiscovered";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m5
    public void m() {
        o();
        super.m();
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.m5
    public m5 p(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super.p(lVar);
        return this;
    }

    public final void u(byte[] bArr, List techs, HashMap map) {
        Map mapJ;
        kotlin.jvm.internal.o.g(techs, "techs");
        if (bArr == null) {
            bArr = new byte[0];
        }
        byte[] bArrEncode = Base64.encode(bArr, 2);
        kotlin.jvm.internal.o.f(bArrEncode, "encode(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        String str = new String(bArrEncode, UTF_8);
        if (map != null) {
            map.put(d4.COL_ID, str);
            map.put("techs", techs);
            mapJ = map;
        } else {
            mapJ = c1.j(new oh5.l(d4.COL_ID, str), new oh5.l("techs", techs));
        }
        t(mapJ);
        m();
    }

    public f v(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        super.p(lVar);
        return this;
    }
}
