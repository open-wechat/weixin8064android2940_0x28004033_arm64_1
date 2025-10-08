package h91;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import bv4.n0;
import bv4.w;
import cb1.i2;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.api.WeAppOpenDeclarePromptBundle;
import com.tencent.mm.plugin.appbrand.app.PluginAppBrand;
import com.tencent.mm.plugin.appbrand.jsapi.pa;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.appbrand.service.c5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import gl.d4;
import j11.w0;
import j11.z0;

@cv4.b(dependencies = {PluginAppBrand.class})
/* loaded from: classes8.dex */
public final class n extends w implements c5 {

    /* renamed from: g, reason: collision with root package name */
    public static final int[] f260139g = {1025, 1031, 1032};

    /* renamed from: h, reason: collision with root package name */
    public static final int[] f260140h = {1011, 1012, 1013, 1047, 1049, 1048, pa.CTRL_INDEX, 1124, 1125, 1126, i2.CTRL_INDEX};

    /* renamed from: d, reason: collision with root package name */
    public final g f260141d = new g();

    /* renamed from: e, reason: collision with root package name */
    public final m f260142e = new m();

    /* renamed from: f, reason: collision with root package name */
    public final f f260143f = new f();

    public boolean aa(String str, Bundle bundle) {
        e eVar;
        Uri uri;
        if (x8.K0(str)) {
            return false;
        }
        m2.j("MicroMsg.WeAppLinkOpener", "handle appLink = %s", str);
        e[] eVarArrValues = e.values();
        int length = eVarArrValues.length;
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                eVar = null;
                break;
            }
            eVar = eVarArrValues[i16];
            eVar.getClass();
            if (!x8.K0(str) && str.startsWith(eVar.f260134d)) {
                break;
            }
            i16++;
        }
        if (eVar != null) {
            try {
                uri = Uri.parse(str);
            } catch (Exception e16) {
                m2.e("MicroMsg.WeAppLinkOpener", "handle nativeLink = %s, exp = %s", str, e16);
                uri = null;
            }
            if (uri == null) {
                return false;
            }
            String queryParameter = uri.getQueryParameter(d4.COL_USERNAME);
            String queryParameter2 = uri.getQueryParameter(ConstantsKinda.INTENT_LITEAPP_PATH);
            if (!x8.K0(queryParameter) && d3.z3(queryParameter)) {
                w0 w0Var = new w0();
                w0Var.f275950a = queryParameter;
                w0Var.f275956d = -1;
                w0Var.f275954c = 0;
                w0Var.f275960f = queryParameter2;
                w0Var.f275967k = eVar.f260135e;
                w0Var.f275968l = "";
                w0Var.f275969m = 0;
                w0Var.f275970n = "";
                WeAppOpenDeclarePromptBundle weAppOpenDeclarePromptBundle = bundle == null ? null : (WeAppOpenDeclarePromptBundle) bundle.getParcelable("weapp_open_declare_prompt_key");
                if (weAppOpenDeclarePromptBundle != null) {
                    w0Var.B = weAppOpenDeclarePromptBundle;
                }
                ((oc) ((b5) n0.c(b5.class))).Ia(null, w0Var);
                return true;
            }
        }
        return false;
    }

    public boolean da(Context context, String str, int i16, Bundle bundle, Bundle bundle2, z0 z0Var) {
        boolean zA = xn.a.a(f260139g, i16);
        c cVar = c.OK;
        if (zA) {
            return cVar == this.f260141d.b(context, str, i16, bundle, bundle2, z0Var);
        }
        if (xn.a.a(f260140h, i16)) {
            return cVar == this.f260142e.b(context, str, i16, bundle, bundle2, z0Var);
        }
        if (1064 == i16 || 1078 == i16) {
            return cVar == this.f260143f.b(context, str, i16, bundle, bundle2, z0Var);
        }
        m2.e("MicroMsg.WeAppLinkOpener", "handleScanCodeLink, unhandled case link[ %s ], scene[ %d ]", str, Integer.valueOf(i16));
        return false;
    }
}
