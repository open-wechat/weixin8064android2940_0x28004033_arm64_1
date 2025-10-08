package pk4;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.appbrand.jsapi.audio.k0;
import com.tencent.mm.plugin.appbrand.jsapi.ge;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.webview.ui.tools.WebViewUI;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.HashMap;
import java.util.Map;
import oh5.f0;
import org.json.JSONObject;
import tw4.u7;

/* loaded from: classes6.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ boolean f328060d;

    /* renamed from: e */
    public final /* synthetic */ d0 f328061e;

    /* renamed from: f */
    public final /* synthetic */ String f328062f;

    /* renamed from: g */
    public final /* synthetic */ WebViewUI f328063g;

    /* renamed from: h */
    public final /* synthetic */ boolean f328064h;

    /* renamed from: i */
    public final /* synthetic */ r3 f328065i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(boolean z16, d0 d0Var, String str, WebViewUI webViewUI, boolean z17, r3 r3Var) {
        super(0);
        this.f328060d = z16;
        this.f328061e = d0Var;
        this.f328062f = str;
        this.f328063g = webViewUI;
        this.f328064h = z17;
        this.f328065i = r3Var;
    }

    @Override // di5.a
    public Object invoke() {
        if (this.f328060d) {
            d0 d0Var = this.f328061e;
            String str = this.f328062f;
            WebViewUI webViewUI = this.f328063g;
            boolean z16 = this.f328064h;
            r3 r3Var = this.f328065i;
            d0Var.getClass();
            if (z16) {
                webViewUI.f173806x0.o("endCapture", new JSONObject());
            }
            StringBuilder sb6 = new StringBuilder();
            ((i70.e) ((j70.o) n0.c(j70.o.class))).getClass();
            sb6.append(mt4.c.d());
            sb6.append("mmscreenshot");
            sb6.append(System.currentTimeMillis());
            sb6.append(".png");
            String string = sb6.toString();
            m2.j("WebviewScreenShotHelper", "onPathResolve, tempOutputPath: " + str, null);
            d0Var.h(webViewUI, string);
            RecordConfigProvider recordConfigProviderB = RecordConfigProvider.b(str, string);
            recordConfigProviderB.F = k0.CTRL_INDEX;
            recordConfigProviderB.f146474z = false;
            JsapiPermissionWrapper jsapiPermissionWrapperQ7 = webViewUI.q7();
            recordConfigProviderB.U = jsapiPermissionWrapperQ7 != null && jsapiPermissionWrapperQ7.d(21) == 10;
            JsapiPermissionWrapper jsapiPermissionWrapperQ72 = webViewUI.q7();
            recordConfigProviderB.V = jsapiPermissionWrapperQ72 != null && jsapiPermissionWrapperQ72.d(ge.CTRL_INDEX) == 10;
            String strL7 = webViewUI.l7();
            if (strL7 == null) {
                strL7 = "";
            }
            recordConfigProviderB.W = strL7;
            UICustomParam uICustomParam = new UICustomParam((go.a) null);
            Map map = uICustomParam.f61692h;
            Boolean bool = Boolean.TRUE;
            ((HashMap) map).put("plugin_filter", bool);
            ((HashMap) uICustomParam.f61692h).put("plugin_poi", bool);
            ((HashMap) uICustomParam.f61692h).put("plugin_tip", bool);
            ((HashMap) uICustomParam.f61692h).put("plugin_menu", bool);
            recordConfigProviderB.f146463o = uICustomParam;
            gi3.i.f247264a.e(webViewUI, 218, R.anim.e0, -1, recordConfigProviderB, 1, 5);
            webViewUI.f173815z2 = false;
            if (r3Var != null) {
                r3Var.dismiss();
            }
            webViewUI.H7();
        } else {
            if (this.f328064h) {
                this.f328063g.f173806x0.o("endCapture", new JSONObject());
                this.f328061e.h(this.f328063g, this.f328062f);
            }
            this.f328063g.f173815z2 = false;
            r3 r3Var2 = this.f328065i;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            this.f328063g.H7();
            WebViewUI webViewUI2 = this.f328063g;
            u7.i(webViewUI2, webViewUI2.getResources().getString(R.string.n3g), R.raw.icons_filled_done);
        }
        return f0.f319900a;
    }
}
