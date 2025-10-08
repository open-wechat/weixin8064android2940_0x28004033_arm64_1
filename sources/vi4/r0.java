package vi4;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import java.util.Map;

@cv4.b(dependencies = {gw1.i.class})
/* loaded from: classes.dex */
public class r0 extends bv4.w {
    @Override // bv4.w
    public void onCreate(Context context) {
        gj4.d.f247356a.a();
        oh5.g gVar = ok4.b.f320353a;
        rj4.r rVar = rj4.r.f346650b;
        Map jsApiList = (Map) ((oh5.n) ok4.b.f320353a).getValue();
        kotlin.jvm.internal.o.g(jsApiList, "jsApiList");
        HashMap map = (HashMap) rj4.r.f346651c;
        map.clear();
        map.putAll(jsApiList);
        m2.j("MicroMsg.XWeb.PluginWebView", "init DefaultJsApiPool", null);
    }
}
