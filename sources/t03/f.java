package t03;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.webview.core.c3;
import com.tencent.mm.plugin.webview.core.q0;
import com.tencent.mm.plugin.webview.model.SendDataToH5Event;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMWebView;
import io.flutter.plugin.common.MethodCall;
import io.flutter.plugin.common.MethodChannel;
import io.flutter.plugin.platform.PlatformView;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import xb0.r3;
import y45.d2;
import y45.f2;
import yb0.b3;
import yb0.g2;

/* loaded from: classes6.dex */
public final class f implements PlatformView, MethodChannel.MethodCallHandler, a {

    /* renamed from: d */
    public final MethodChannel f360103d;

    /* renamed from: e */
    public final View f360104e;

    public f(Context context, int i16, Map map, MethodChannel methodChannel) {
        d dVar;
        this.f360103d = methodChannel;
        View view = null;
        if (context == null) {
            m2.e("MicroMsg.LiteAppWebviewView", "the context is null in web view factory", null);
        } else {
            MMWebView mMWebViewA = d2.a(context);
            if (map == null) {
                dVar = new d(i16, "", 0, 0, 0, false, "", this);
            } else {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (!map.isEmpty()) {
                    for (Map.Entry entry : map.entrySet()) {
                        String str = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (!(str == null || str.length() == 0) && value != null) {
                            linkedHashMap.put(str, value);
                        }
                    }
                }
                Object obj = linkedHashMap.get("url");
                String string = obj != null ? obj.toString() : null;
                boolean z16 = x8.f182599a;
                String str2 = string == null ? "" : string;
                Object obj2 = linkedHashMap.get("appUuid");
                o.e(obj2, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue = ((Integer) obj2).intValue();
                Object obj3 = linkedHashMap.get("pageId");
                o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue2 = ((Integer) obj3).intValue();
                Object obj4 = linkedHashMap.get("nodeId");
                o.e(obj4, "null cannot be cast to non-null type kotlin.Int");
                int iIntValue3 = ((Integer) obj4).intValue();
                Object obj5 = linkedHashMap.get(ConstantsKinda.INTENT_LITEAPP_TRANSPARENT);
                boolean zN1 = x8.n1(obj5 instanceof Boolean ? (Boolean) obj5 : null);
                Object obj6 = linkedHashMap.get("appId");
                String string2 = obj6 != null ? obj6.toString() : null;
                dVar = new d(i16, str2, iIntValue, iIntValue2, iIntValue3, zN1, string2 == null ? "" : string2, this);
            }
            mMWebViewA.setInputOutOfKeyboardEnable(false);
            mMWebViewA.Q0();
            c cVar = new c(dVar);
            mMWebViewA.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            mMWebViewA.setWebViewCallbackClient(cVar);
            g2 g2Var = new g2(null, false, false, false, false, 0, false, 127, null);
            g2Var.f433525f = 104;
            yb0.m2 m2VarDa = ((r3) ((b3) n0.c(b3.class))).da(mMWebViewA, g2Var, null);
            q0 q0Var = (q0) m2VarDa;
            q0Var.E(new e());
            mMWebViewA.setWebChromeClient(new f2(new b(context, q0Var.Q, dVar)));
            if (dVar.f360100f) {
                mMWebViewA.setBackgroundColor(0);
            }
            q0Var.D(cVar);
            q0Var.q0();
            Intent intent = new Intent();
            intent.putExtra("rawUrl", dVar.f360096b);
            intent.putExtra("useJs", true);
            intent.putExtra("type", 4294967041L);
            intent.putExtra("geta8key_scene", 104);
            intent.putExtra("geta8key_open_webview_appid", dVar.f360101g);
            intent.putExtra("liteAppAppUuid", dVar.f360097c);
            intent.putExtra("liteAppPageId", dVar.f360098d);
            intent.putExtra("liteAppNodeId", dVar.f360099e);
            ((c3) m2VarDa).j(intent);
            view = mMWebViewA;
        }
        this.f360104e = view == null ? new View(a3.f181960a) : view;
        MethodChannel methodChannel2 = this.f360103d;
        if (methodChannel2 != null) {
            methodChannel2.setMethodCallHandler(this);
        }
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public void dispose() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        m2.j("MicroMsg.LiteAppWebviewView", "LiteAppWebview is dispose!!!", null);
        MethodChannel methodChannel = this.f360103d;
        if (methodChannel != null) {
            methodChannel.setMethodCallHandler(null);
        }
        View view = this.f360104e;
        if (!(view instanceof MMWebView)) {
            m2.e("MicroMsg.LiteAppWebviewView", "view not is MMWebview.", null);
            return;
        }
        o.e(view, "null cannot be cast to non-null type com.tencent.mm.ui.widget.MMWebView");
        MMWebView mMWebView = (MMWebView) view;
        if (mMWebView.f197979x) {
            m2.e("MicroMsg.LiteAppWebviewView", "webview already destroy.", null);
            return;
        }
        Object webViewClient = mMWebView.getWebViewClient();
        if (webViewClient instanceof yb0.m2) {
            m2.j("MicroMsg.LiteAppWebviewView", "webview controller destroy", null);
            ((c3) ((yb0.m2) webViewClient)).D0();
        }
        m2.j("MicroMsg.LiteAppWebviewView", "webview destroy", null);
        mMWebView.destroy();
    }

    @Override // io.flutter.plugin.platform.PlatformView
    public View getView() {
        return this.f360104e;
    }

    @Override // io.flutter.plugin.common.MethodChannel.MethodCallHandler
    public void onMethodCall(MethodCall methodCall, MethodChannel.Result result) {
        o.g(methodCall, "methodCall");
        o.g(result, "result");
        m2.j("MicroMsg.LiteAppWebviewView", "onMethodCall " + methodCall.method + ", " + methodCall.arguments, null);
        String str = methodCall.method;
        View view = this.f360104e;
        MMWebView mMWebView = view instanceof MMWebView ? (MMWebView) view : null;
        if (mMWebView == null) {
            m2.e("MicroMsg.LiteAppWebviewView", "view not is MMWebview", null);
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (str.equals("goBack")) {
            mMWebView.goBack();
        } else if (str.equals("goForward")) {
            mMWebView.goForward();
        } else if (str.equals("reload")) {
            mMWebView.reload();
        } else if (str.equals("loadURL")) {
            Object obj = methodCall.arguments;
            if (obj instanceof ArrayList) {
                o.e(obj, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                ArrayList arrayList = (ArrayList) obj;
                if (arrayList.size() == 1) {
                    Object obj2 = arrayList.get(0);
                    o.e(obj2, "null cannot be cast to non-null type kotlin.String");
                    mMWebView.loadUrl((String) obj2);
                }
            } else {
                m2.e("MicroMsg.LiteAppWebviewView", "arguments error", null);
            }
        } else if (str.equals("canGoBack")) {
            linkedHashMap.put("canGoBack", Boolean.valueOf(mMWebView.canGoBack()));
        } else if (str.equals("canGoForward")) {
            linkedHashMap.put("canGoForward", Boolean.valueOf(mMWebView.canGoForward()));
        } else if (str.equals("getCurrentUrl")) {
            String url = mMWebView.getUrl();
            o.f(url, "getUrl(...)");
            linkedHashMap.put("url", url);
        } else if (str.equals("getCurrentTitle")) {
            String title = mMWebView.getTitle();
            o.f(title, "getTitle(...)");
            linkedHashMap.put(FFmpegMetadataRetriever.METADATA_KEY_TITLE, title);
        } else {
            if (!str.equals("postMessage")) {
                m2.e("MicroMsg.LiteAppWebviewView", "onMethodCall not found method: ".concat(str), null);
                result.error("", "onMethodCall not found method", null);
                return;
            }
            Object obj3 = methodCall.arguments;
            if (obj3 instanceof ArrayList) {
                o.e(obj3, "null cannot be cast to non-null type java.util.ArrayList<*>{ kotlin.collections.TypeAliasesKt.ArrayList<*> }");
                ArrayList arrayList2 = (ArrayList) obj3;
                if (arrayList2.size() == 1) {
                    Object webViewClient = mMWebView.getWebViewClient();
                    if (webViewClient instanceof yb0.m2) {
                        int iV = ((q0) ((yb0.m2) webViewClient)).V();
                        Object obj4 = arrayList2.get(0);
                        o.e(obj4, "null cannot be cast to non-null type kotlin.String");
                        SendDataToH5Event.g(new SendDataToH5Event(iV, "onLiteAppMessage", new JSONObject((String) obj4)));
                    }
                }
            } else {
                m2.e("MicroMsg.LiteAppWebviewView", "arguments error", null);
            }
        }
        result.success(linkedHashMap);
    }
}
