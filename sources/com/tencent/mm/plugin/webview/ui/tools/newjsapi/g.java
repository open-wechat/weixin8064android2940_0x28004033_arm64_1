package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/g;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class g implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData jsApiCallFinderJsHandler$CallFinderJsHandlerTaskData = (JsApiCallFinderJsHandler$CallFinderJsHandlerTaskData) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCallFinderJsHandler", "CallFinderJsHandlerTask in mm process", null);
        try {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            WeakReference weakReference = com.tencent.mm.plugin.finder.assist.w1.f97149d;
            Context context = weakReference != null ? (Activity) weakReference.get() : null;
            if (context == null) {
                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiCallFinderJsHandler", "CallFinderJsHandlerTask context:" + context, null);
            pp2.f5 f5Var = (pp2.f5) bv4.n0.c(pp2.f5.class);
            kotlin.jvm.internal.o.d(context);
            ((dz0.w6) f5Var).ma(context, String.valueOf(jsApiCallFinderJsHandler$CallFinderJsHandlerTaskData != null ? jsApiCallFinderJsHandler$CallFinderJsHandlerTaskData.f175816d : null));
            if (rVar != null) {
                rVar.a(new IPCBoolean(true));
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiCallFinderJsHandler", e16, "CallFinderJsHandlerTask exception", new Object[0]);
            if (rVar != null) {
                rVar.a(new IPCBoolean(false));
            }
        }
    }
}
