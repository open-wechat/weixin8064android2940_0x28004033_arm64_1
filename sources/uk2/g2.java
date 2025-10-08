package uk2;

import android.os.Bundle;
import android.webkit.ValueCallback;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.plugin.finder.live.plugin.a80;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.lang.ref.WeakReference;
import md2.k4;
import y62.fs;
import zd2.c6;

/* loaded from: classes3.dex */
public class g2 implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final String f373686a;

    /* renamed from: b, reason: collision with root package name */
    public final WeakReference f373687b;

    /* renamed from: c, reason: collision with root package name */
    public final String f373688c;

    public g2(com.tencent.mm.plugin.finder.live.view.k0 k0Var, String appId) {
        fs fsVar;
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f373686a = "Finder.LiveMiniProgramReceiver";
        this.f373687b = new WeakReference(k0Var);
        this.f373688c = appId;
        if (k0Var == null || (fsVar = (fs) k0Var.getController(fs.class)) == null) {
            return;
        }
        fsVar.N3(appId);
    }

    @Override // android.webkit.ValueCallback
    /* renamed from: a */
    public void onReceiveValue(String value) {
        String str;
        boolean z16;
        g2 g2Var;
        a80 a80Var;
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j(this.f373686a, "onReceiveValue value".concat(value), null);
        if (x8.K0(value)) {
            return;
        }
        WeakReference weakReference = this.f373687b;
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = weakReference != null ? (com.tencent.mm.plugin.finder.live.view.k0) weakReference.get() : null;
        if (k0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(this.f373686a, "pluginLayout is null!", null);
            return;
        }
        lf0.g gVar = new lf0.g(value);
        int iOptInt = gVar.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE);
        String strOptString = gVar.optString("appId");
        String strOptString2 = gVar.optString(ConstantsKinda.INTENT_LITEAPP_PATH);
        gVar.optString("shopWindowId");
        String strOptString3 = gVar.optString("sceneNote");
        int iOptInt2 = gVar.optInt("shareMode");
        long jOptLong = gVar.optLong("productId");
        int iOptInt3 = gVar.optInt("usePushAnimation");
        boolean z17 = gVar.optInt(j61.y1.NAME, 1) == 1;
        String strOptString4 = gVar.optString("mode", "");
        boolean z18 = gVar.optInt("autoFullScreenWhenTap") == 1;
        String strOptString5 = gVar.optString("entranceGMsgID", "");
        String str2 = (String) ((c6) k0Var.getBuContext().a(c6.class)).R.get(strOptString);
        if (str2 == null) {
            str2 = "";
            str = str2;
        } else {
            str = "";
        }
        String str3 = (String) ((c6) k0Var.getBuContext().a(c6.class)).S.get(strOptString);
        if (str3 == null) {
            str3 = str;
        }
        HalfScreenConfig.CustomSubjectInfo customSubjectInfo = new HalfScreenConfig.CustomSubjectInfo(str3, str2);
        boolean zOptBoolean = gVar.optBoolean("ignoreNextShopShelfOrderHintBeforeReopen");
        com.tencent.mm.plugin.finder.live.view.k0 k0Var2 = (com.tencent.mm.plugin.finder.live.view.k0) this.f373687b.get();
        boolean z19 = (k0Var2 == null || (a80Var = (a80) k0Var2.getPlugin(a80.class)) == null || a80Var.u0() != 0) ? false : true;
        if (zOptBoolean && z19) {
            com.tencent.mm.plugin.finder.live.view.k0 k0Var3 = (com.tencent.mm.plugin.finder.live.view.k0) this.f373687b.get();
            c6 c6Var = k0Var3 != null ? (c6) k0Var3.business(c6.class) : null;
            if (c6Var != null) {
                c6Var.M3(true);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f373686a, "showNavigationBar:" + z17, null);
        if (iOptInt != 0) {
            if (iOptInt != 1) {
                return;
            }
            rd5.u0 u0Var = rd5.t0.f344539d;
            f2 f2Var = new f2(iOptInt2, k0Var, jOptLong, strOptString, strOptString2, strOptString3, iOptInt3, strOptString4, z17, z18, customSubjectInfo, this, strOptString5);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(f2Var, 250L, false);
            return;
        }
        if (k4.f304092a.A1() || ((zd2.v0) k0Var.getBuContext().a(zd2.v0.class)).Q) {
            z16 = true;
            g2Var = this;
        } else {
            g2Var = this;
            z16 = false;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var4 = kotlin.jvm.internal.o.b(strOptString, g2Var.f373688c) & z16 ? k0Var : null;
        if (k0Var4 != null) {
            aj0.b bVar = aj0.b.f3740b2;
            Bundle bundle = new Bundle();
            bundle.putBoolean("PARAM_FINDER_LIVE_SHOPPING_SOURCE_CLICK", true);
            k0Var4.statusChange(bVar, bundle);
        }
    }
}
