package g31;

import android.os.Bundle;
import com.tencent.mapsdk.internal.rv;
import com.tencent.xweb.WebView;
import com.tencent.xweb.h1;
import com.tencent.xweb.x0;
import com.tencent.xweb.y0;
import fd.w;
import fd.x;

/* loaded from: classes6.dex */
public class f extends h1 {

    /* renamed from: a */
    public final /* synthetic */ x f235343a;

    public f(g gVar, x xVar) {
        this.f235343a = xVar;
    }

    @Override // com.tencent.xweb.h1
    public y0 A(WebView webView, String str) {
        return D(str);
    }

    public final y0 D(String str) {
        x xVar = this.f235343a;
        ((fd.b) xVar).getClass();
        if (!fd.e.f227824i.equals(str)) {
            return null;
        }
        w wVarB = xVar.b("WAGameVConsole.html");
        return new y0(wVarB.f227859a, rv.f32703b, wVarB.f227860b);
    }

    @Override // com.tencent.xweb.h1
    public void o(WebView webView, String str) {
        this.f235343a.a();
    }

    @Override // com.tencent.xweb.h1
    public y0 y(WebView webView, x0 x0Var) {
        return D(x0Var.getUrl().toString());
    }

    @Override // com.tencent.xweb.h1
    public y0 z(WebView webView, x0 x0Var, Bundle bundle) {
        return D(x0Var.getUrl().toString());
    }
}
