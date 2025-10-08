package com.tencent.mm.plugin.appbrand.platform.window.activity;

import android.provider.Settings;
import com.tencent.mm.plugin.appbrand.jsapi.v0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.plugin.appbrand.utils.f4;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Objects;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class d0 implements f4 {

    /* renamed from: a */
    public final /* synthetic */ e0 f82481a;

    public d0(e0 e0Var) {
        this.f82481a = e0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.utils.f4
    public final void a(e4 e4Var, e4 e4Var2) {
        e0 e0Var = this.f82481a;
        boolean z16 = Settings.System.getInt(e0Var.f82486b.getContentResolver(), "accelerometer_rotation", 0) == 0;
        String str = e0Var.f82485a;
        Objects.toString(e4Var2);
        if (!z16 && e0Var.f82487c != e4Var2) {
            for (f0 f0Var : e0Var.f82490f) {
                kotlin.jvm.internal.o.d(e4Var2);
                af.a aVar = (af.a) f0Var;
                aVar.getClass();
                Objects.toString(e4Var2);
                af.c cVar = aVar.f2767a;
                if (!cVar.b()) {
                    m2.j("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onOrientationChanged, not in foreground", null);
                } else if (cVar.f2778d && cVar.f2779e) {
                    WeakReference weakReference = cVar.f2777c;
                    if (weakReference == null) {
                        m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onOrientationChanged, mPageViewRef is null", null);
                    } else {
                        p5 p5Var = (p5) weakReference.get();
                        if (p5Var == null) {
                            m2.s("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onOrientationChanged, thePageView is null", null);
                        } else {
                            nb1.g gVarK0 = p5Var.getRuntime().k0();
                            if (gVarK0 == null || !gVarK0.shouldInLargeScreenCompatMode()) {
                                v0 v0VarA = cVar.f2776b.a();
                                int i16 = cVar.f2775a.f298014d;
                                v0VarA.getClass();
                                p5Var.toString();
                                e4Var2.toString();
                                int iOrdinal = e4Var2.ordinal();
                                String str2 = iOrdinal != 1 ? iOrdinal != 2 ? iOrdinal != 4 ? null : "landscape" : "landscapeLeft" : "portrait";
                                if (str2 != null) {
                                    HashMap map = new HashMap(2);
                                    map.put("viewId", Integer.valueOf(i16));
                                    map.put("orientation", str2);
                                    String string = new JSONObject(map).toString();
                                    m2.j("MicroMsg.AppBrand.AppBrandOnVideoOrientationChanged", "dispatch, name: " + v0VarA.k() + ", data: " + string, null);
                                    v0VarA.f76779f = string;
                                    v0VarA.v(p5Var, p5Var.getComponentId());
                                    v0VarA.m();
                                    t8 t8VarC1 = p5Var.c1();
                                    if (t8VarC1 != null) {
                                        v0VarA.f76779f = string;
                                        v0VarA.v(t8VarC1, p5Var.getComponentId());
                                        v0VarA.m();
                                    }
                                }
                            } else {
                                m2.j("MicroMsg.AppBrand.AbsAutoRotationPluginHandlerCommons", "onOrientationChanged: disable autoRotationEnabled for pad compat mode", null);
                            }
                        }
                    }
                }
            }
            kotlin.jvm.internal.o.d(e4Var2);
            e0Var.f82487c = e4Var2;
        }
        kotlin.jvm.internal.o.d(e4Var2);
        e0Var.getClass();
    }
}
