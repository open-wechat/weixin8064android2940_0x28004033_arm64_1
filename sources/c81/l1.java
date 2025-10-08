package c81;

import android.content.Context;
import android.os.Bundle;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import com.tencent.mm.plugin.appbrand.jsapi.webview.bwc.HTMLWebViewWithBWC$OpenSearchRequest;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.xweb.internal.ProxyWebViewClientExtension;
import java.util.ArrayList;
import java.util.Map;

/* loaded from: classes6.dex */
public final class l1 extends ProxyWebViewClientExtension {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r1 f20727a;

    public l1(r1 r1Var) {
        this.f20727a = r1Var;
    }

    @Override // com.tencent.xweb.internal.ProxyWebViewClientExtension
    public Object onMiscCallBack(String str, Bundle bundle) {
        if (x8.K0(str) || bundle == null || kotlin.jvm.internal.o.b("getCustomHeaders", str)) {
            return null;
        }
        m2.j("MicroMsg.AppBrand.HTMLWebViewWithBWC", "method = %s", str);
        if (kotlin.jvm.internal.o.b("getMenuList", str)) {
            ArrayList<Integer> arrayList = new ArrayList<>();
            arrayList.add(1);
            bundle.putIntegerArrayList("menuIds", arrayList);
            ArrayList<String> arrayList2 = new ArrayList<>();
            arrayList2.add("\u641c\u4e00\u641c");
            bundle.putStringArrayList("menuLabels", arrayList2);
            return bundle;
        }
        if (!kotlin.jvm.internal.o.b("processMenu", str)) {
            if (kotlin.jvm.internal.o.b("onJavascriptCloseWindow", str)) {
                return Boolean.TRUE;
            }
            return null;
        }
        String string = bundle.getString("query");
        int i16 = bundle.getInt("menuId");
        bundle.getString("menuLabel");
        if (1 == i16) {
            Context f139119d = this.f20727a.getEventContext().getF139119d();
            if (f139119d == null) {
                f139119d = a3.f181960a;
            }
            if (string == null) {
                string = "";
            }
            HTMLWebViewWithBWC$OpenSearchRequest hTMLWebViewWithBWC$OpenSearchRequest = new HTMLWebViewWithBWC$OpenSearchRequest(string);
            k1 k1Var = k1.f20723a;
            Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
            AppBrandProcessProxyUI.N6(f139119d, AppBrandProcessProxyUI.class, hTMLWebViewWithBWC$OpenSearchRequest, k1Var, null);
        }
        return null;
    }
}
