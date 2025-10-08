package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/bi;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
public final class bi implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        IPCString iPCString = (IPCString) obj;
        kotlin.jvm.internal.o.g(callback, "callback");
        if (iPCString == null || com.tencent.mm.sdk.platformtools.x8.K0(iPCString.f64406d)) {
            callback.a(new IPCString());
            return;
        }
        try {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderShareProductWxaCoverWidget", "createWidget data:" + iPCString.f64406d, null);
            kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), null, null, new ai(com.tencent.mm.sdk.platformtools.x8.E1(new JSONObject(iPCString.f64406d).optString("productId")), callback, null), 3, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("Finder.FinderShareProductWxaCoverWidget", th6, "FetchDataTask parse data failed", new Object[0]);
            callback.a(new IPCString());
        }
    }
}
