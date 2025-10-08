package aj;

import android.content.Context;
import android.view.View;
import b43.q;
import b43.z;
import bj.k;
import bj.m;
import bj.p;
import bv4.n0;
import com.tencent.mm.adplayable.jsapi.MagicPlayableContainer;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.jsapi.coverview.CoverViewContainer;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.v;
import com.tencent.mm.plugin.appbrand.jsapi.t;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.y;
import com.tencent.mm.plugin.magicbrush.MBBuildConfig;
import com.tencent.mm.plugin.magicbrush.g4;
import com.tencent.mm.plugin.magicbrush.g5;
import com.tencent.mm.plugin.magicbrush.r3;
import com.tencent.mm.plugin.magicbrush.r4;
import com.tencent.mm.plugin.magicbrush.report.IMagicBrushMonitor$PerformanceScene;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import j23.e0;
import java.util.HashMap;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;
import p23.r0;
import y33.i;

/* loaded from: classes8.dex */
public final class d extends c41.d {
    public static final int CTRL_INDEX = 1194;
    public static final String NAME = "insertMiniProgramPlayableView";

    @Override // c41.d, com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l component, JSONObject data, int i16) throws JSONException {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "invoke", null);
        String strOptString = data.optString("appId");
        String strOptString2 = data.optString("moduleName");
        boolean z16 = false;
        if (!(strOptString == null || strOptString.length() == 0)) {
            if (!(strOptString2 == null || strOptString2.length() == 0)) {
                int iOptInt = data.optInt("versionType");
                m2.j("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "appId:" + strOptString + " moduleName:" + strOptString2 + " versionType:" + iOptInt, null);
                o.d(strOptString);
                o.d(strOptString2);
                k kVar = k.f16403a;
                m2.j("MagicPlayablePkgRecordMgr", "setWxaPkgInfo appId:" + strOptString + " moduleName:" + strOptString2 + " versionType:" + iOptInt + '!', null);
                kVar.a().A("AppID", strOptString);
                kVar.a().A("ModuleName", strOptString2);
                kVar.a().x("VersionType", iOptInt);
                w8 w8VarB = kVar.b();
                if (w8VarB != null && w6.k(w8VarB.field_pkgPath)) {
                    z16 = true;
                }
                if (!z16) {
                    component.a(i16, v.a(this, 2, "fail:insert view failed pkg not exist", null));
                    return;
                } else {
                    ((y) component).getRuntime().M.a(b.f3731d);
                    B(component, data, i16, component.getF139120e());
                    return;
                }
            }
        }
        component.a(i16, v.a(this, 1, "fail:insert view failed appId or moduleName null!", null));
    }

    @Override // c41.i
    public int H(JSONObject data) {
        o.g(data, "data");
        return data.optInt("viewId");
    }

    @Override // c41.d
    public View K(t component, JSONObject data) {
        o.g(component, "component");
        o.g(data, "data");
        m2.j("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "inflateView", null);
        Context f139119d = component.getF139119d();
        Context f139119d2 = component.getF139119d();
        o.f(f139119d2, "getContext(...)");
        return new CoverViewContainer(f139119d, new MagicPlayableContainer(f139119d2, null, 0, 6, null));
    }

    @Override // c41.d
    public void N(t component, int i16, View view, JSONObject data) {
        o.g(component, "component");
        o.g(view, "view");
        o.g(data, "data");
        m2.j("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "onInsertView viewId:" + i16, null);
        MagicPlayableContainer magicPlayableContainer = (MagicPlayableContainer) ((CoverViewContainer) view).d(MagicPlayableContainer.class);
        if (magicPlayableContainer == null) {
            m2.e("MicroMsg.MagicPlayable.JsApiInsertMiniProgramPlayableView", "onInsertView playableContainerView fail", null);
            fx0.b[] bVarArr = fx0.b.f233977d;
            String strP = P(2, "");
            t8 t8VarC1 = ((p5) component).c1();
            e eVar = new e();
            eVar.f76779f = strP;
            t8VarC1.getClass();
            eVar.p(t8VarC1);
            eVar.m();
            return;
        }
        c cVar = new c(this, component);
        m2.j("MagicPlayableMgr", "startPlayableService", null);
        p pVar = new p();
        bj.f.f16395b = pVar;
        pVar.f16414g = cVar;
        m2.j("MicroMsg.AppBrand.MagicPlayableService", "setContainerView", null);
        pVar.f16412e = magicPlayableContainer;
        q qVar = pVar.f16416i;
        if (qVar != null) {
            qVar.a(magicPlayableContainer);
        }
        Context context = magicPlayableContainer.getContext();
        o.f(context, "getContext(...)");
        MagicPlayableContainer magicPlayableContainer2 = new MagicPlayableContainer(context, null, 0, 6, null);
        pVar.f16413f = magicPlayableContainer2;
        magicPlayableContainer2.setLayoutParams(magicPlayableContainer.getLayoutParams());
        magicPlayableContainer.addView(pVar.f16413f);
        p pVar2 = bj.f.f16395b;
        if (pVar2 != null) {
            m2.j("MicroMsg.AppBrand.MagicPlayableService", "start", null);
            r3 r3Var = (r3) n0.c(r3.class);
            Context context2 = a3.f181960a;
            o.f(context2, "getContext(...)");
            ((r4) r3Var).getClass();
            z zVar = new z(context2);
            pVar2.f16416i = zVar;
            e0 e0VarAa = ((g5) ((g4) n0.c(g4.class))).aa("MagicAdPlayable");
            r0 r0Var = (r0) e0VarAa;
            r0Var.u(pVar2);
            MBBuildConfig mBBuildConfig = new MBBuildConfig(null, null, null, null, false, false, false, null, 255, null);
            mBBuildConfig.f139142v = pVar2;
            mBBuildConfig.f139136p = pVar2;
            mBBuildConfig.f139139s = zVar;
            mBBuildConfig.f139141u = true;
            mBBuildConfig.f139140t = ((i) n0.c(i.class)).ah(0.1f);
            mBBuildConfig.a(pVar2.f16417m);
            mBBuildConfig.f139131h = vs4.c.a();
            r0Var.A(mBBuildConfig);
            m2.j("MicroMsg.AppBrand.MagicPlayableService", "MagicBrush setUp", null);
            pVar2.f16411d = e0VarAa;
            m mVar = m.f16407a;
            String sessionId = String.valueOf(pVar2.hashCode());
            synchronized (mVar) {
                o.g(sessionId, "sessionId");
                bj.l lVar = new bj.l(0L, 0L, 3, null);
                lVar.f16405a = System.currentTimeMillis();
                m.f16408b.put(sessionId, lVar);
                m2.j("MagicPlayableReporter", "markInitTime sessionId:" + sessionId + " initTime:" + lVar.f16405a, null);
                bv4.m mVarC = n0.c(i.class);
                o.f(mVarC, "getService(...)");
                i.K8((i) mVarC, sessionId, "MagicPlayable", "", IMagicBrushMonitor$PerformanceScene.Start, 0L, null, null, 96, null);
            }
        }
    }

    public final String P(int i16, String status) {
        o.g(status, "status");
        HashMap map = new HashMap();
        map.put("action", Integer.valueOf(i16));
        map.put("status", status);
        String string = new lf0.g(map).toString();
        o.f(string, "toString(...)");
        return string;
    }
}
