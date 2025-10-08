package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0003\u0018\u00002(\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/e1;", "Lcom/tencent/mm/ipcinvoker/j;", "", "", "", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class e1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        HashMap map;
        Map map2 = (Map) obj;
        if (rVar != null) {
            if (!(map2 == null || map2.isEmpty()) && kotlin.jvm.internal.o.b(map2.getOrDefault("entranceType", ""), "3")) {
                boolean z16 = (nt0.w1.k() & 2097152) == 0;
                map = new HashMap();
                map.put("hasEntrance", Boolean.TRUE);
                map.put("open", Boolean.valueOf(z16));
            } else {
                map = null;
            }
            rVar.a(map);
        }
    }
}
