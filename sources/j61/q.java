package j61;

import com.tencent.mm.plugin.appbrand.page.g3;
import com.tencent.mm.plugin.appbrand.page.h4;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class q implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277562d;

    /* renamed from: e */
    public final /* synthetic */ int f277563e;

    /* renamed from: f */
    public final /* synthetic */ String f277564f;

    /* renamed from: g */
    public final /* synthetic */ JSONObject f277565g;

    /* renamed from: h */
    public final /* synthetic */ r f277566h;

    public q(r rVar, com.tencent.mm.plugin.appbrand.y yVar, int i16, String str, JSONObject jSONObject) {
        this.f277566h = rVar;
        this.f277562d = yVar;
        this.f277563e = i16;
        this.f277564f = str;
        this.f277565g = jSONObject;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.y yVar = this.f277562d;
        int i16 = yVar.getRuntime().i0().f258269g;
        int pageCount = yVar.getRuntime().d0().getPageCount();
        r rVar = this.f277566h;
        int i17 = this.f277563e;
        if (pageCount < i16) {
            g3 g3VarD0 = yVar.getRuntime().d0();
            g3VarD0.getClass();
            g3VarD0.d0(new h4(g3VarD0, this.f277564f, this.f277565g));
            yVar.a(i17, rVar.o("ok"));
            return;
        }
        m2.e("MicroMsg.JsApiNavigateTo", "page limit exceeded: " + i16, null);
        yVar.a(i17, rVar.o("fail:page limit exceeded: " + i16));
    }
}
