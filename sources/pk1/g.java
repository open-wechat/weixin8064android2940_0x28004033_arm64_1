package pk1;

import com.tencent.mm.plugin.appbrand.jsruntime.n;
import com.tencent.mm.plugin.appbrand.jsruntime.r;
import com.tencent.mm.plugin.appbrand.jsruntime.s;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Arrays;
import kh4.a0;
import kh4.j0;
import kh4.x0;
import kotlin.jvm.internal.o;
import wk5.i0;
import ym5.k;

/* loaded from: classes6.dex */
public final class g implements s {

    /* renamed from: a */
    public final /* synthetic */ r f327970a;

    /* renamed from: b */
    public final /* synthetic */ j f327971b;

    public g(r rVar, j jVar) {
        this.f327970a = rVar;
        this.f327971b = jVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsruntime.s
    public final void a(String str, String str2) {
        m2.e("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "[game-web-prefetch] handleException, message : %s\n, stackTrace : %s", str, str2);
        String str3 = String.format("try {WxGameJsCoreBridge.invokeError(\"%s\");} catch(e) {console.log(e);}", Arrays.copyOf(new Object[]{k.a("exception : " + str + " ; stack : " + str2)}, 1));
        o.f(str3, "format(...)");
        m2.j("MicroMsg.GameWebPrefetcherJsEngineInterceptor", "[game-web-prefetch] handleException, js = %s", str3);
        ((n) this.f327970a).evaluateJavascript(str3, null);
        j jVar = this.f327971b;
        x0 x0Var = jVar.f327979e;
        j0 j0Var = new j0();
        String str4 = str + '\t' + str2;
        ql3.f.INSTANCE.c(20821, jVar.f327981g, jVar.f327982h, str4 != null ? i0.s(str4, ',', '.', false, 4, null) : null);
        x0Var.a(j0Var);
        jVar.f327980f.a(new a0());
    }
}
