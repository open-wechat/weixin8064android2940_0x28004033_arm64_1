package ti4;

import android.net.Uri;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.websearch.o1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;
import com.tencent.xweb.x0;
import com.tencent.xweb.x2;
import com.tencent.xweb.y0;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import wk5.n0;

/* loaded from: classes6.dex */
public class r extends h1 {

    /* renamed from: a */
    public final int f364834a;

    public r(int i16) {
        this.f364834a = i16;
    }

    public final y0 D(WebView webView, x0 x0Var) {
        Uri url;
        String string;
        String queryParameter;
        if (x0Var == null || (url = x0Var.getUrl()) == null || (string = url.toString()) == null) {
            return null;
        }
        String str = wk5.i0.w(string, "weixin://fts", false) ? string : null;
        if (str != null) {
            m2.j("MicroMsg.WebSearch.WebSearchClient", "url=%s | thread=%d", str, Long.valueOf(Thread.currentThread().getId()));
            try {
                queryParameter = Uri.parse(str).getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
            } catch (Exception unused) {
            }
            InputStream inputStreamF = queryParameter != null ? w6.F(queryParameter) : null;
            if (inputStreamF != null) {
                return new y0("image/*", "utf8", inputStreamF);
            }
            return null;
        }
        int i16 = this.f364834a;
        if (i16 < 0) {
            return null;
        }
        if (!(webView != null && webView.v(2002)) || x8.K0(string) || string.length() <= 7) {
            return null;
        }
        ni4.c cVarF = o1.f(i16);
        Integer numValueOf = Integer.valueOf(n0.I(string, "?", 0, false, 6, null));
        if (!(numValueOf.intValue() > 7)) {
            numValueOf = null;
        }
        String strSubstring = string.substring(7, numValueOf != null ? numValueOf.intValue() : string.length());
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String str2 = (String) cVarF.f().get(strSubstring);
        if (str2 == null) {
            return null;
        }
        if (x8.K0(str2)) {
            m2.j("MicroMsg.WebSearch.WebSearchClient", "not hit js xweb script %s %s", str2, strSubstring);
            return null;
        }
        m2.j("MicroMsg.WebSearch.WebSearchClient", "hit js xweb script %s %s", str2, strSubstring);
        x2 x2Var = new x2(2, 0, webView);
        x2Var.f204614d = strSubstring + '.' + str2;
        x2Var.f204613c = strSubstring;
        x2Var.f204612b = ConstantsKinda.INTENT_LITEAPP_PATH;
        String string2 = x2Var.toString();
        kotlin.jvm.internal.o.f(string2, "toString(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        kotlin.jvm.internal.o.f(UTF_8, "UTF_8");
        byte[] bytes = string2.getBytes(UTF_8);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        return new y0(null, rv.f32703b, new ByteArrayInputStream(bytes));
    }

    @Override // com.tencent.xweb.h1
    public y0 y(WebView webView, x0 x0Var) {
        y0 y0VarD = D(webView, x0Var);
        return y0VarD == null ? super.y(webView, x0Var) : y0VarD;
    }

    @Override // com.tencent.xweb.h1
    public y0 z(WebView webView, x0 x0Var, Bundle bundle) {
        y0 y0VarD = D(webView, x0Var);
        if (y0VarD == null) {
            return null;
        }
        return y0VarD;
    }
}
