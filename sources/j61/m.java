package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.y f277530d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JSONObject f277531e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f277532f;

    public m(n nVar, com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, String str) {
        this.f277530d = yVar;
        this.f277531e = jSONObject;
        this.f277532f = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        p5 p5VarA = pf.a(this.f277530d);
        boolean z16 = false;
        boolean zOptBoolean = this.f277531e.optBoolean("ignoreWebviewPreload", false);
        int componentId = p5VarA != null ? p5VarA.getComponentId() : 0;
        if (p5VarA != null && p5VarA.isRunning()) {
            z16 = true;
        }
        m2.j("MicroMsg.JsApiInitReady", "invoke, appId:%s, webviewId:%s, isRunning:%b, ignoreWebviewPreload:%b, url:%s", this.f277532f, Integer.valueOf(componentId), Boolean.valueOf(z16), Boolean.valueOf(zOptBoolean), p5VarA != null ? p5VarA.e1() : "");
        if (z16) {
            if (!zOptBoolean) {
                p5VarA.getRuntime().d0().e0(p5VarA);
            }
            p5VarA.v1(n.NAME);
        }
    }
}
