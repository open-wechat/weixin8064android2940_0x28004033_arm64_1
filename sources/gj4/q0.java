package gj4;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes6.dex */
public class q0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Map f247492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f247493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f247494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m f247495g;

    public q0(m mVar, Map map, String str, String str2) {
        this.f247495g = mVar;
        this.f247492d = map;
        this.f247493e = str;
        this.f247494f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Map map = this.f247492d;
            if (map != null && map.size() != 0) {
                for (String str : this.f247492d.keySet()) {
                    com.tencent.xweb.d.g().b(x8.E(this.f247493e), str + "=" + ((String) this.f247492d.get(str)));
                }
                com.tencent.xweb.d.g().b(x8.E(this.f247493e), "httponly");
                com.tencent.xweb.d.g().flush();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "cookies:%s", com.tencent.xweb.d.g().a(x8.E(this.f247493e)));
            }
            this.f247495g.f247423a.evaluateJavascript(String.format("javascript:(function(){ window.getA8KeyUrl='%s'; })()", this.f247493e), null);
            this.f247495g.f247423a.evaluateJavascript("javascript:(function(){ window.isWeixinCached=true; })()", null);
            m mVar = this.f247495g;
            if (mVar.f247431i) {
                mVar.f247423a.evaluateJavascript(this.f247494f, null);
                this.f247495g.M = null;
                this.f247495g.N = 0;
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onGetA8KeyUrl fail, ex = %s", e16.getMessage());
        }
    }
}
