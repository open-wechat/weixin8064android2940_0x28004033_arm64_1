package com.tencent.mm.plugin.appbrand.complaint;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.mm.plugin.webview.model.g4;
import com.tencent.mm.plugin.webview.model.i5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Set;
import kotlin.Metadata;
import xb0.d4;
import yb0.k3;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\t\u001a\u00020\u00062\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002*\u0010\u0005\u001a&\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004 \u0001*\u0012\u0012\f\u0012\n \u0001*\u0004\u0018\u00010\u00040\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\b\u0007\u0010\b"}, d2 = {"Lcom/tencent/mm/ipcinvoker/type/IPCString;", "kotlin.jvm.PlatformType", "data", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<anonymous parameter 1>", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/ipcinvoker/type/IPCString;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class e<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public static final e f72760d = new e();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        f fVar = f.f72761d;
        String value = ((IPCString) obj).f64406d;
        kotlin.jvm.internal.o.f(value, "value");
        fVar.getClass();
        WebViewJSSDKImageItem webViewJSSDKImageItem = new WebViewJSSDKImageItem();
        webViewJSSDKImageItem.f172719w = false;
        webViewJSSDKImageItem.f172706g = value;
        webViewJSSDKImageItem.f172705f = value;
        webViewJSSDKImageItem.f172704e = i5.a(value);
        ((d4) ((k3) n0.c(k3.class))).getClass();
        g4.f172862b.a(webViewJSSDKImageItem);
        m2.j("MicroMsg.AppBrandComplaintService", "registerFileItem, filePath:" + value + ", localId:" + webViewJSSDKImageItem.f172704e, null);
        Set set = f.f72762e;
        String localId = webViewJSSDKImageItem.f172704e;
        kotlin.jvm.internal.o.f(localId, "localId");
        set.add(localId);
    }
}
