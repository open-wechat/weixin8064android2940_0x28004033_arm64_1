package h64;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.google.android.gms.dynamite.ProviderConstants;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.plugin.appbrand.config.AppBrandLaunchReferrer;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import e64.x1;
import gl.d4;
import org.json.JSONObject;
import p64.b2;

/* loaded from: classes8.dex */
public final class n1 extends s44.o0 {

    /* renamed from: c */
    public JSONObject f259464c;

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        m1 m1VarR = r();
        if (m1VarR == null) {
            return false;
        }
        b5 b5Var = (b5) bv4.n0.c(b5.class);
        if (b5Var == null) {
            return true;
        }
        j11.w0 w0Var = new j11.w0();
        String str = m1VarR.f259457a;
        w0Var.f275950a = str;
        w0Var.f275960f = m1VarR.f259458b;
        w0Var.f275956d = m1VarR.f259459c;
        w0Var.f275954c = m1VarR.f259460d;
        w0Var.f275967k = aj.f.CTRL_INDEX;
        w0Var.f275968l = str;
        String str2 = m1VarR.f259461e;
        if (str2 != null) {
            AppBrandLaunchReferrer appBrandLaunchReferrer = new AppBrandLaunchReferrer();
            appBrandLaunchReferrer.f72894d = 6;
            appBrandLaunchReferrer.f72898h = str2;
            w0Var.f275975s = appBrandLaunchReferrer;
        }
        ((oc) b5Var).Ia(context, w0Var);
        return true;
    }

    @Override // s44.o0
    public void e(e64.w wVar) {
        m1 m1VarR = r();
        if (m1VarR != null) {
            if (wVar != null) {
                wVar.f219364g = m1VarR.f259457a;
            }
            if (wVar == null) {
                return;
            }
            wVar.f219365h = m1VarR.f259458b;
        }
    }

    @Override // s44.o0
    public boolean j() {
        return false;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        JSONObject jSONObject;
        super.m(str, j0Var);
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "7")) {
            return;
        }
        try {
            jSONObject = new JSONObject(j0Var.f219191f);
        } catch (Throwable th6) {
            int i16 = uk.b.f373543a;
            m2.n("MicroMsg.TextStatus.WeAppStatusService", th6, "WeAppStatus parse err", new Object[0]);
            jSONObject = null;
        }
        this.f259464c = jSONObject;
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean p(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        ImageView imageView = (ImageView) container.findViewWithTag("MicroMsg.TextStatus.WeAppStatusService");
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        container.removeAllViews();
        container.addView(imageView);
        imageView.setOutlineProvider(new b2(0.5f));
        imageView.setClipToOutline(true);
        JSONObject jSONObject = this.f259464c;
        String strOptString = jSONObject != null ? jSONObject.optString("headImageURL") : null;
        if (!(strOptString == null || wk5.n0.K(strOptString))) {
            vu0.a.b().g(strOptString, imageView);
        }
        return true;
    }

    public final m1 r() {
        JSONObject jSONObject;
        e64.j0 j0Var = this.f351847b;
        if (j0Var == null || !kotlin.jvm.internal.o.b(j0Var.f219189d, "7")) {
            return null;
        }
        String str = j0Var.f219191f;
        if (!(str == null || str.length() == 0)) {
            try {
                jSONObject = new JSONObject(j0Var.f219191f);
            } catch (Throwable unused) {
                jSONObject = new JSONObject();
            }
            return new m1(jSONObject.optString(d4.COL_USERNAME), jSONObject.optString(ConstantsKinda.INTENT_LITEAPP_PATH), jSONObject.optInt(ProviderConstants.API_COLNAME_FEATURE_VERSION), jSONObject.optInt("versionType", 0), jSONObject.optString(WxaLiteAppInfo.KEY_EXTRA_DATA));
        }
        String keyBusiBuf = j0Var.f219192g;
        kotlin.jvm.internal.o.f(keyBusiBuf, "keyBusiBuf");
        if (!(keyBusiBuf.length() > 0)) {
            return null;
        }
        x1 x1Var = new x1();
        x1Var.parseFrom(Base64.decode(j0Var.f219192g, 2));
        return new m1(x1Var.f219382f, x1Var.f219381e, x1Var.f219384h, x1Var.f219383g, x1Var.f219386m);
    }
}
