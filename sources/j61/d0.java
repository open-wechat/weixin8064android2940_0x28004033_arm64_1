package j61;

import com.tencent.mm.plugin.appbrand.jsapi.pf;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class d0 extends com.tencent.mm.plugin.appbrand.jsapi.z0 {

    /* renamed from: g, reason: collision with root package name */
    public final Class f277488g;

    public d0(Class cls) {
        this.f277488g = cls;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public final String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject data) {
        p5 p5VarA = pf.a(lVar);
        if (p5VarA == null) {
            return o("fail:page don't exist");
        }
        if (data == null) {
            return o("fail:invalid data");
        }
        Class cls = this.f277488g;
        Object objP0 = p5VarA.P0(cls);
        if (objP0 == null) {
            if (!p5VarA.isRunning()) {
                return o("fail:interrupted");
            }
            if (p5VarA.f76753q) {
                throw new IllegalAccessError(String.format("%s Not Found", cls.getName()));
            }
            return o("fail:not supported");
        }
        h2 h2Var = (h2) this;
        com.tencent.mm.plugin.appbrand.y env = (com.tencent.mm.plugin.appbrand.y) lVar;
        db1.e ext = (db1.e) objP0;
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(ext, "ext");
        int iOptInt = data.optInt("orientation", 0);
        String str = iOptInt != -90 ? iOptInt != 90 ? "portrait" : "landscape" : "landscapeLeft";
        m2.j("MicroMsg.AppBrand.PrivateJsApiSetDisplayOrientation", "set display orientation:%s", str);
        ext.f(str);
        String strO = h2Var.o("ok");
        kotlin.jvm.internal.o.f(strO, "makeReturnJson(...)");
        return strO;
    }
}
