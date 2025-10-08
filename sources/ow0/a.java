package ow0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(String templateId, String viewKey, mw0.g callback) {
        o.g(templateId, "templateId");
        o.g(viewKey, "viewKey");
        o.g(callback, "callback");
        HashMap map = g.f322722e;
        HashMap map2 = (HashMap) map.get(templateId);
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(viewKey, callback);
        map.put(templateId, map2);
        m2.j("MicroMsg.BaseSubscribeMsgService", "registerNotifyCallback templateId: %s, size: %d", templateId, Integer.valueOf(map2.size()));
    }

    public final void b(String templateId, String viewKey) {
        o.g(templateId, "templateId");
        o.g(viewKey, "viewKey");
        HashMap map = (HashMap) g.f322722e.get(templateId);
        if (map != null) {
            map.remove(viewKey);
        }
        Object[] objArr = new Object[2];
        objArr[0] = templateId;
        objArr[1] = map != null ? Integer.valueOf(map.size()) : null;
        m2.j("MicroMsg.BaseSubscribeMsgService", "unregisterNotifyCallback templateId: %s, size: %s", objArr);
    }
}
