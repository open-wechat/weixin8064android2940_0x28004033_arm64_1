package com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder;

import bv4.n0;
import com.tencent.mm.autogen.events.OnFinderVideoPluginForegroundEvent;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import dz0.a8;
import kotlin.Metadata;
import pp2.i9;
import wq4.st2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/d;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/webview/ui/tools/video/samelayer/finder/WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-webview_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes6.dex */
final class d implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        st2 st2Var;
        WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper = (WebViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper) obj;
        if (webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper != null && (st2Var = webViewVideoFinderActionHandler$FinderVideoInfoForMpWrapper.f176794d) != null) {
            ((a8) ((i9) n0.c(i9.class))).Sa(st2Var);
        }
        OnFinderVideoPluginForegroundEvent onFinderVideoPluginForegroundEvent = new OnFinderVideoPluginForegroundEvent();
        onFinderVideoPluginForegroundEvent.f51919g.getClass();
        onFinderVideoPluginForegroundEvent.e();
        if (rVar != null) {
            rVar.a(IPCVoid.f64407d);
        }
    }
}
