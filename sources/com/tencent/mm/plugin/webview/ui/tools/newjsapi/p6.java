package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.app.Activity;
import android.content.Context;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.lang.ref.WeakReference;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/p6;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/newjsapi/JsApiOpenFinderPostView$OpenFinderViewTaskData;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes.dex */
final class p6 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOpenFinderPostView$OpenFinderViewTaskData jsApiOpenFinderPostView$OpenFinderViewTaskData = (JsApiOpenFinderPostView$OpenFinderViewTaskData) obj;
        try {
            ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).getClass();
            WeakReference weakReference = com.tencent.mm.plugin.finder.assist.w1.f97149d;
            Context context = weakReference != null ? (Activity) weakReference.get() : null;
            if (context == null) {
                context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenFinderPostView", "OpenFinderPostViewTask context:" + context, null);
            ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
            b32.a1 a1Var = b32.a1.f11528a;
            kotlin.jvm.internal.o.d(context);
            a1Var.s(context, String.valueOf(jsApiOpenFinderPostView$OpenFinderViewTaskData != null ? jsApiOpenFinderPostView$OpenFinderViewTaskData.f175832d : null), 1, new o6(rVar));
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.JsApiOpenFinderPostView", e16, "OpenFinderPostViewTask exception", new Object[0]);
            if (rVar != null) {
                rVar.a(new IPCBoolean(false));
            }
        }
    }
}
