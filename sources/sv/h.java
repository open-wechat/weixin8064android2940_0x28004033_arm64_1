package sv;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import bu0.v0;
import bv4.n0;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import j11.w0;
import org.json.JSONException;
import org.json.JSONObject;
import rg0.j1;

@cv4.b
/* loaded from: classes8.dex */
public final class h extends bv4.w implements xj.i {

    /* renamed from: d */
    public final r4 f359280d;

    /* renamed from: e */
    public boolean f359281e;

    public h() {
        r4 r4VarG = r4.G();
        this.f359280d = r4VarG;
        this.f359281e = r4VarG.getBoolean("meStrategySwitch", false);
    }

    public void aa(Context context, xj.j publishCallback) throws JSONException {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(publishCallback, "publishCallback");
        v0 v0Var = v0.f17957a;
        com.tencent.wechat.mm.biz.b bVar = v0.f17960d;
        if (bVar == null || x8.K0(bVar.f203049e)) {
            com.tencent.wechat.iam.biz.u.f203017b.a(true, new b(publishCallback, this, context));
        } else {
            ga(context, bVar, publishCallback);
        }
    }

    public boolean da() {
        v0 v0Var = v0.f17957a;
        com.tencent.wechat.mm.biz.b bVar = v0.f17960d;
        boolean z16 = (bVar == null || x8.K0(bVar.f203049e)) ? false : true;
        boolean zIsTeenMode = ((m44.f) ((jp1.q) n0.c(jp1.q.class))).isTeenMode();
        m2.j("MicroMsg.BizPublishApiFeatureService", "checkShowBiz, showBiz=" + z16 + ", teenMode=" + zIsTeenMode, null);
        return z16 && !zIsTeenMode;
    }

    public String fa(xj.o mpPublishActionStr) {
        kotlin.jvm.internal.o.g(mpPublishActionStr, "mpPublishActionStr");
        v0 v0Var = v0.f17957a;
        String str = v0.f17959c;
        int iOrdinal = mpPublishActionStr.ordinal();
        if (iOrdinal == 0) {
            return "pages/image_editor/image_editor.html?biz=" + Uri.encode(str);
        }
        if (iOrdinal == 1) {
            return "pages/image_editor/image_editor.html?biz=" + Uri.encode(str);
        }
        if (iOrdinal == 2) {
            return "pages/appmsg_editor/appmsg_editor.html?biz=" + Uri.encode(str);
        }
        if (iOrdinal == 3) {
            return "pages/register/register.html";
        }
        if (iOrdinal == 4) {
            return "";
        }
        throw new oh5.j();
    }

    public final void ga(Context context, com.tencent.wechat.mm.biz.b bVar, xj.j jVar) throws JSONException {
        String str = bVar.f203049e;
        boolean z16 = bVar.f203054m;
        m2.j("MicroMsg.BizPublishApiFeatureService", "handleAcctResp, biz: " + str + ", initFlag: " + z16, null);
        if (x8.K0(str) || !z16) {
            e eVar = new e(jVar, this, context);
            m2.j("MicroMsg.BizPublishApiFeatureService", "checkWCPayIsReg", null);
            j1.d().a(385, new d(eVar));
            ((d73.g) ((mq4.r) n0.c(mq4.r.class))).getClass();
            j1.i();
            j1.n().f345592b.g(new jf4.e0(null, 0));
            return;
        }
        int i16 = bVar.f203055n;
        if (i16 == 0) {
            jVar.a(true, "", null);
            return;
        }
        String str2 = bVar.f203056o;
        kotlin.jvm.internal.o.f(str2, "getBanUrl(...)");
        sa(context, str2);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("banType", i16);
        jVar.a(false, "banType is " + i16, jSONObject);
    }

    public void ma(boolean z16, Context context, w0 weAppOpenBundle, xj.j publishCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(weAppOpenBundle, "weAppOpenBundle");
        kotlin.jvm.internal.o.g(publishCallback, "publishCallback");
        m2.j("MicroMsg.BizPublishApiFeatureService", "jumpMediaTabPicker, useDraft: " + z16, null);
        if (z16) {
            ya(context, weAppOpenBundle, publishCallback);
        } else {
            dv.l.f216220a.a(context, 45, 20, true, new f(publishCallback, this, weAppOpenBundle, context), false);
        }
    }

    public void sa(Context context, String url) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(url, "url");
        m2.j("MicroMsg.BizPublishApiFeatureService", "openBanWebPage", null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", url);
        intent.putExtra("showShare", false);
        intent.putExtra("show_bottom", false);
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
    }

    public void ya(Context context, w0 weAppOpenBundle, xj.j publishCallback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(weAppOpenBundle, "weAppOpenBundle");
        kotlin.jvm.internal.o.g(publishCallback, "publishCallback");
        weAppOpenBundle.f275952b = "wx0b2ec076ec39c786";
        if (!v9.f182561c && !vs4.c.a()) {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            m2.j("MicroMsg.BizPublishApiFeatureService", "openPublishMiniProgram", null);
            ((oc) ((b5) n0.c(b5.class))).Ia(context, weAppOpenBundle);
            publishCallback.a(true, "", null);
            return;
        }
        m2.j("MicroMsg.BizPublishApiFeatureService", "openPublishMiniProgram debug env", null);
        rl.n nVar = (rl.n) n0.c(rl.n.class);
        g gVar = new g(weAppOpenBundle, context, publishCallback);
        ((q) nVar).getClass();
        v0.f17957a.a(gVar);
    }
}
