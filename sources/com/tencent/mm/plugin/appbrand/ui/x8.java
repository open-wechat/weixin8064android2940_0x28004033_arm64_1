package com.tencent.mm.plugin.appbrand.ui;

import android.os.Looper;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.service.AppBrandUIEnterAnimationCompleteEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/ui/x8;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class x8 implements com.tencent.mm.ipcinvoker.i<IPCString, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        String str;
        IPCString iPCString = (IPCString) obj;
        AppBrandUIEnterAnimationCompleteEvent appBrandUIEnterAnimationCompleteEvent = new AppBrandUIEnterAnimationCompleteEvent();
        if (iPCString == null || (str = iPCString.f64406d) == null) {
            str = "";
        }
        appBrandUIEnterAnimationCompleteEvent.f83449g.f83509a = str;
        appBrandUIEnterAnimationCompleteEvent.b(Looper.getMainLooper());
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
