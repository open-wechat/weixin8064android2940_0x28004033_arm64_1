package qv2;

import com.tencent.mm.plugin.appbrand.jsruntime.s;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class n implements s {

    /* renamed from: a */
    public final /* synthetic */ p f340488a;

    public n(p pVar) {
        this.f340488a = pVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public void a(String str, String str2) {
        m2.e("MicroMsg.LuggageGameJsRuntimeImpl", "handleException, message : %s\n, stackTrace : %s", str, str2);
        String str3 = String.format("try {WxGameJsCoreBridge.invokeError(\"%s\");} catch(e) {console.log(e);}", ym5.k.a("exception : " + str + " ; stack : " + str2));
        m2.j("MicroMsg.LuggageGameJsRuntimeImpl", "handleException, js = %s", str3);
        this.f340488a.evaluateJavascript(str3, null);
    }
}
