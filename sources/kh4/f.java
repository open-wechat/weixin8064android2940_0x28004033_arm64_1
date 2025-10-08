package kh4;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.x2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import rg0.j1;

/* loaded from: classes6.dex */
public class f extends com.tencent.mm.plugin.webview.stub.x0 {

    /* renamed from: e */
    public final gj4.m f289509e;

    /* renamed from: f */
    public final String f289510f;

    public f(gj4.m jsapi) {
        kotlin.jvm.internal.o.g(jsapi, "jsapi");
        this.f289509e = jsapi;
        this.f289510f = "MicroMsg.JsApiWebViewStub_Callback_AIDL";
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void H7(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void J1() {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void L1(String str) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public int M1() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void R2(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void Ta() {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean U2(int i16) {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void Wc(int i16, Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void Y2(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String Y5() {
        return this.f289510f;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean Ze(com.tencent.mm.plugin.webview.stub.h hVar) {
        return false;
    }

    @Override // com.tencent.mm.plugin.webview.stub.x0, android.os.IInterface
    public IBinder asBinder() {
        return this;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void b(Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public Bundle b6(String str, String str2) {
        return new Bundle();
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean callback(int i16, Bundle bundle) {
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void d9(boolean z16) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void dd(Bundle bundle) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String eh() {
        return this.f289510f;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public Bundle f1(int i16, Bundle bundle) {
        String str;
        m2.j(this.f289510f, "invokeAsResult:" + i16, null);
        Bundle bundle2 = new Bundle();
        gj4.m mVar = this.f289509e;
        if (i16 == 101) {
            kotlin.jvm.internal.o.d(bundle);
            bundle.setClassLoader(x2.class.getClassLoader());
            Context contextR = mVar.r();
            String string = bundle.getString("open_ui_with_webview_ui_plugin_name");
            String string2 = bundle.getString("open_ui_with_webview_ui_plugin_entry");
            Intent intent = new Intent();
            Bundle bundle3 = bundle.getBundle("open_ui_with_webview_ui_extras");
            kotlin.jvm.internal.o.d(bundle3);
            oq4.l.j(contextR, string, string2, intent.putExtras(bundle3), null);
        } else if (i16 == 200) {
            sj1.t tVar = new sj1.t();
            Intent intent2 = new Intent();
            kotlin.jvm.internal.o.d(bundle);
            int i17 = bundle.getInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
            int i18 = bundle.getInt("subscene", 10000);
            String string3 = bundle.getString("url");
            if (((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).o(string3)) {
                int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
                ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).getClass();
                string3 = rn0.f0.a(string3, i17, i18, iCurrentTimeMillis);
            }
            bundle2.putBoolean(oa.b.SUCCESS, ((rj1.f0) ((sj1.u) j1.s(sj1.u.class))).N(mVar.r(), string3, bundle.getInt("item_show_type"), bundle.getBoolean("isNativePage"), i17, i18, intent2, bundle.getInt("openType"), tVar));
            if (!tVar.f356793a && (str = tVar.f356794b) != null) {
                bundle2.putString("desc", str);
            }
        }
        return bundle2;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String getCurrentUrl() {
        return this.f289510f;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void ob(String str, String str2) {
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public boolean rh(String str, String str2, Bundle bundle, boolean z16) {
        this.f289509e.M(str, str2, gj4.a.a(bundle), z16);
        return true;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public String v9() {
        return this.f289510f;
    }

    @Override // com.tencent.mm.plugin.webview.stub.z0
    public void z4(boolean z16) {
    }
}
