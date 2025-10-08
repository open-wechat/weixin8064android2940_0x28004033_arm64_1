package rj4;

import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import gj4.y2;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class r implements gj4.i {

    /* renamed from: b */
    public static final r f346650b = new r();

    /* renamed from: c */
    public static final Map f346651c = new HashMap();

    @Override // gj4.i
    public boolean a(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        HashMap map = (HashMap) f346651c;
        boolean zContainsKey = map.containsKey(msg.f247564i);
        gj4.g gVar = env.f247399d;
        if (!zContainsKey) {
            gVar.c(msg.f247558c, "system:function_not_exist", null);
            return false;
        }
        Object obj = map.get(msg.f247564i);
        kotlin.jvm.internal.o.d(obj);
        jj4.a aVar = (jj4.a) obj;
        int iB = aVar.b();
        JsapiPermissionWrapper jsapiPermissionWrapper = env.f247397b;
        if (jsapiPermissionWrapper != null ? jsapiPermissionWrapper.f(iB) : false) {
            aVar.a(env, msg);
            return true;
        }
        m2.e("MicroMsg.WebPrefetcherJsApiPool", "handleMsg access denied func: " + msg.f247564i, null);
        if (kotlin.jvm.internal.o.b(msg.f247564i, "log")) {
            return true;
        }
        gVar.c(msg.f247558c, "system:access_denied", null);
        return true;
    }

    @Override // gj4.i
    public boolean b(gj4.j env, y2 msg) {
        kotlin.jvm.internal.o.g(env, "env");
        kotlin.jvm.internal.o.g(msg, "msg");
        return (((HashMap) f346651c).isEmpty() ^ true) && kotlin.jvm.internal.o.b(env.f247399d.f(), this);
    }
}
