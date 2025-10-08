package bn3;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class x implements gj4.i {

    /* renamed from: b, reason: collision with root package name */
    public static final x f17152b = new x();

    /* renamed from: c, reason: collision with root package name */
    public static final Map f17153c;

    static {
        HashMap map = new HashMap();
        f17153c = map;
        oh5.g gVar = cn3.b.f25504a;
        Map jsApiList = (Map) ((oh5.n) cn3.b.f25504a).getValue();
        kotlin.jvm.internal.o.g(jsApiList, "jsApiList");
        map.clear();
        map.putAll(jsApiList);
    }

    @Override // gj4.i
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        Map map = f17153c;
        if (((HashMap) map).containsKey(msg.f247564i)) {
            Object obj = ((HashMap) map).get(msg.f247564i);
            kotlin.jvm.internal.o.d(obj);
            jj4.a aVar = (jj4.a) obj;
            if (aVar.b() == 10007) {
                aVar.a(env, msg);
            } else {
                m2.e("MicroMsg.ScanWebViewJsApiPool", "handleMsg access denied func: " + msg.f247564i, null);
                env.f247399d.c(msg.f247558c, "system:access_denied", null);
            }
        }
        return true;
    }

    @Override // gj4.i
    public boolean b(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        return (((HashMap) f17153c).isEmpty() ^ true) && kotlin.jvm.internal.o.b(env.f247399d.f(), this);
    }
}
