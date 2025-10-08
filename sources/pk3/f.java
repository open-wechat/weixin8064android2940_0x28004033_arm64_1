package pk3;

import com.tencent.mm.sdk.platformtools.m2;
import gj4.i;
import gj4.j;
import gj4.y2;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f implements i {

    /* renamed from: b */
    public static final f f327994b = new f();

    /* renamed from: c */
    public static final Map f327995c = new HashMap();

    @Override // gj4.i
    public boolean a(j env, y2 msg) {
        o.g(env, "env");
        o.g(msg, "msg");
        Map map = f327995c;
        if (((HashMap) map).containsKey(msg.f247564i)) {
            Object obj = ((HashMap) map).get(msg.f247564i);
            o.d(obj);
            jj4.a aVar = (jj4.a) obj;
            aVar.b();
            if (aVar.b() == 10004) {
                aVar.a(env, msg);
            } else {
                m2.e("MicroMsg.SelectTextJsApiPool", "handleMsg access denied func: " + msg.f247564i, null);
                env.f247399d.c(msg.f247558c, "system:access_denied", null);
            }
        }
        return true;
    }

    @Override // gj4.i
    public boolean b(j env, y2 msg) {
        o.g(env, "env");
        o.g(msg, "msg");
        return (((HashMap) f327995c).isEmpty() ^ true) && o.b(env.f247399d.f(), this);
    }
}
