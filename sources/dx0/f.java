package dx0;

import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class f implements fx0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f216935a;

    public f(l lVar) {
        this.f216935a = lVar;
    }

    @Override // fx0.a
    public void b(int i16, String status, String extra) {
        o.g(status, "status");
        o.g(extra, "extra");
        HashMap map = new HashMap();
        map.put("action", Integer.valueOf(i16));
        map.put("status", status);
        map.put("extra", extra);
        String string = new lf0.g(map).toString();
        o.f(string, "toString(...)");
        m2.j("MicroMsg.MagicNewPlayable.JsApiPredownloadPlayablePackage", "playableService callback result:".concat(string), null);
        ex0.a aVar = new ex0.a();
        aVar.p(this.f216935a);
        aVar.r(string);
        aVar.m();
    }
}
