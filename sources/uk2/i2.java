package uk2;

import android.content.Context;
import android.webkit.ValueCallback;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;

/* loaded from: classes3.dex */
public final class i2 implements ValueCallback {

    /* renamed from: a */
    public final String f373748a;

    /* renamed from: b */
    public final String f373749b;

    /* renamed from: c */
    public final String f373750c;

    /* renamed from: d */
    public final String f373751d;

    /* renamed from: e */
    public final WeakReference f373752e;

    public i2(Context context, String appId, String iconUrl, String title) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(iconUrl, "iconUrl");
        kotlin.jvm.internal.o.g(title, "title");
        this.f373748a = appId;
        this.f373749b = iconUrl;
        this.f373750c = title;
        this.f373751d = "Finder.MiniProgramReceiverV2";
        this.f373752e = new WeakReference(context);
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        String str = (String) obj;
        com.tencent.mm.sdk.platformtools.m2.j(this.f373751d, "onReceiveValue value" + str + ", outter appId:" + this.f373748a + '!', null);
        Context context = (Context) this.f373752e.get();
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e(this.f373751d, "on receive value, context has been released", null);
            return;
        }
        if (x8.K0(str)) {
            return;
        }
        lf0.g gVar = new lf0.g(str);
        int iOptInt = gVar.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String strOptString = gVar.optString("appId");
        String strOptString2 = gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        gVar.optString("shopWindowId");
        String strOptString3 = gVar.optString("sceneNote");
        gVar.optInt("shareMode");
        gVar.optLong("productId");
        int iOptInt2 = gVar.optInt("usePushAnimation");
        boolean z16 = gVar.optInt(j61.y1.NAME, 1) == 1;
        HalfScreenConfig.CustomSubjectInfo customSubjectInfo = new HalfScreenConfig.CustomSubjectInfo(this.f373750c, this.f373749b);
        com.tencent.mm.sdk.platformtools.m2.j(this.f373751d, "showNavigationBar:" + z16 + ",scene:" + iOptInt + '!', null);
        if (iOptInt != 1) {
            return;
        }
        rd5.u0 u0Var = rd5.t0.f344539d;
        h2 h2Var = new h2(context, strOptString, strOptString2, strOptString3, iOptInt2, z16, customSubjectInfo, this);
        rd5.t0 t0Var = (rd5.t0) u0Var;
        t0Var.getClass();
        t0Var.z(h2Var, 250L, false);
    }
}
