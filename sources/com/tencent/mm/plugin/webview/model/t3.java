package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.autogen.events.WebViewKeyActionEvent;
import dl.r20;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/plugin/webview/model/WebViewEventReporter$Companion$IPCWebViewEventData;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/webview/model/WebViewEventReporter$Companion$IPCWebViewEventData;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class t3<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final t3 f173054d = new t3();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        WebViewEventReporter$Companion$IPCWebViewEventData webViewEventReporter$Companion$IPCWebViewEventData = (WebViewEventReporter$Companion$IPCWebViewEventData) obj;
        if (webViewEventReporter$Companion$IPCWebViewEventData != null) {
            WebViewKeyActionEvent webViewKeyActionEvent = new WebViewKeyActionEvent();
            int i16 = webViewEventReporter$Companion$IPCWebViewEventData.f172699d;
            r20 r20Var = webViewKeyActionEvent.f52332g;
            r20Var.f213976a = i16;
            r20Var.f213977b = webViewEventReporter$Companion$IPCWebViewEventData.f172700e;
            webViewKeyActionEvent.e();
        }
    }
}
