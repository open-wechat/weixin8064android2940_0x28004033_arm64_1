package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/t9;", "Lcom/tencent/mm/ipcinvoker/g;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class t9 extends com.tencent.mm.ipcinvoker.g<IPCString, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        ConcurrentHashMap concurrentHashMap = v9.f85059a;
        String value = data.f64406d;
        kotlin.jvm.internal.o.f(value, "value");
        v9.f85059a.remove(value);
        if (rVar != null) {
            df0.a.a(rVar);
        }
    }
}
