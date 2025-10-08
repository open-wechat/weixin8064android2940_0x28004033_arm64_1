package xk1;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.WebView;
import com.tencent.xweb.x2;
import com.tencent.xweb.y0;
import gj4.v2;
import java.io.ByteArrayInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;

/* loaded from: classes6.dex */
public final class c {
    public c(kotlin.jvm.internal.i iVar) {
    }

    public static final y0 a(c cVar, WebView webView, String str) {
        InputStream inputStreamF;
        y0 y0Var;
        cVar.getClass();
        String string = null;
        if (!w6.k(str)) {
            m2.e("MicroMsg.WebViewController", "tmpl file not found:" + str, null);
            return null;
        }
        String strC = mt4.g.c(str);
        if (wk5.i0.l(str, ".js", false) && v2.c(webView)) {
            x2 x2Var = new x2(3, 256, webView);
            x2Var.f204613c = str;
            x2Var.f204612b = ConstantsKinda.INTENT_LITEAPP_PATH;
            string = x2Var.toString();
            Charset UTF_8 = StandardCharsets.UTF_8;
            kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
            byte[] bytes = string.getBytes(UTF_8);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            y0Var = new y0(strC, rv.f32703b, new ByteArrayInputStream(bytes));
        } else {
            try {
                inputStreamF = w6.F(str);
            } catch (FileNotFoundException e16) {
                m2.n("MicroMsg.WebViewController", e16, "", new Object[0]);
                inputStreamF = null;
            }
            if (inputStreamF == null) {
                m2.e("MicroMsg.WebViewController", "stream is null, err", null);
                return null;
            }
            y0Var = new y0(strC, rv.f32703b, inputStreamF);
        }
        HashMap map = new HashMap();
        String hexString = Integer.toHexString(str.hashCode() & (-1));
        kotlin.jvm.internal.o.f(hexString, "toHexString(...)");
        String lowerCase = hexString.toLowerCase();
        kotlin.jvm.internal.o.f(lowerCase, "toLowerCase(...)");
        map.put("Cache-Control", "max-age=31536000");
        map.put("ETag", lowerCase);
        if (string != null) {
            map.put("RunLocalJS", string);
        }
        y0Var.f204627e = map;
        m2.j("MicroMsg.WebViewController", "readFileWebResp:%s\nETag:%s", str, lowerCase);
        return y0Var;
    }
}
