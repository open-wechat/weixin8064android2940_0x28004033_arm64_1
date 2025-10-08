package qe;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.plugin.appbrand.jsruntime.f0;
import com.tencent.mm.plugin.appbrand.jsruntime.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes6.dex */
public final class o implements ba1.b {
    @Override // ba1.b
    public void a(Context context, p5 p5Var, String str) {
        jc1.b bVar;
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        int i16 = jc1.l.f279089a;
        if (i16 != 1 && i16 != 3) {
            Toast.makeText(context, "Not in Perfetto mod", 1).show();
            return;
        }
        if ((!jc1.l.f279090b || (bVar = (jc1.b) jc1.l.f279091c.get("")) == null) ? false : bVar.getF27432a()) {
            Toast.makeText(context, "Stop Trace", 1).show();
            pageView.T1().g0().L().post(k.f335822d);
            t f139120e = pageView.T1().g0().getF139120e();
            kotlin.jvm.internal.o.f(f139120e, "getJsRuntime(...)");
            f0 f0Var = (f0) f139120e.r0(f0.class);
            pageView.L.evaluateJavascript(";TraceGlobal.flushTrace();", l.f335823a);
            f0Var.post(new n(context));
            return;
        }
        Toast.makeText(context, "Start Trace", 1).show();
        if (jc1.l.f279090b) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            jc1.b bVar2 = (jc1.b) jc1.l.f279091c.get("");
            if (bVar2 != null) {
                bVar2.i();
            }
            m2.j("Luggage.LuggageTracer", "startTrace cost:%d", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        }
    }

    @Override // ba1.b
    public String b(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        return "Skyline Trace";
    }

    @Override // ba1.b
    public boolean c(Context context, p5 p5Var, String str) {
        com.tencent.luggage.sdk.jsapi.component.b pageView = (com.tencent.luggage.sdk.jsapi.component.b) p5Var;
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(pageView, "pageView");
        String str2 = z.f182616a;
        return vs4.c.a();
    }
}
