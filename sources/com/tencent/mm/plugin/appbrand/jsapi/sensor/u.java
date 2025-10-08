package com.tencent.mm.plugin.appbrand.jsapi.sensor;

import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.utils.e4;
import com.tencent.mm.plugin.appbrand.utils.g4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.Objects;
import org.json.JSONObject;
import rd5.t0;

/* loaded from: classes8.dex */
public class u extends z0 {
    public static final int CTRL_INDEX = 472;
    public static final String NAME = "enableDeviceOrientationChangeListening";

    /* renamed from: g, reason: collision with root package name */
    public boolean f78141g = false;

    /* renamed from: h, reason: collision with root package name */
    public g4 f78142h;

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(final com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        if (jSONObject.optBoolean("enable", false)) {
            Map map = b0.f78078h;
            final b0 b0VarA = b0.a(lVar.getAppId(), true);
            Objects.requireNonNull(b0VarA);
            b0VarA.f78080b = lVar.getAppId();
            b0VarA.f78081c = lVar;
            b0VarA.f78079a = true;
            b0VarA.f78082d.p(lVar);
            ((t0) t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.sensor.b0$$a
                @Override // java.lang.Runnable
                public final void run() {
                    e4 e4Var;
                    b0 b0Var = b0VarA;
                    b0Var.getClass();
                    com.tencent.mm.plugin.appbrand.jsapi.l lVar2 = lVar;
                    if (lVar2.getContext() != null) {
                        int i16 = lVar2.getContext().getResources().getConfiguration().orientation;
                        if (i16 == 2) {
                            e4 e4Var2 = b0Var.f78083e;
                            e4Var = e4.REVERSE_LANDSCAPE;
                            if (e4Var2 != e4Var) {
                                e4Var = e4.LANDSCAPE;
                            }
                        } else {
                            e4Var = i16 == 1 ? e4.PORTRAIT : e4.NONE;
                        }
                        b0Var.f78084f = e4Var;
                        b0Var.c(e4Var);
                    }
                }
            });
            m2.j("MicroMsg.OrientationConfigListenerHelper", "startListen appId:%s", b0VarA.f78080b);
            if (!this.f78141g) {
                g4 g4Var = new g4(lVar.getContext(), new t(lVar.getAppId()));
                this.f78142h = g4Var;
                g4Var.enable();
                this.f78141g = true;
                androidx.lifecycle.y lifecycleOwner = lVar.getLifecycleOwner();
                if (lifecycleOwner != null) {
                    ((t0) t0.f344539d).B(new r(this, lifecycleOwner));
                }
            }
        } else {
            Map map2 = b0.f78078h;
            b0 b0VarA2 = b0.a(lVar.getAppId(), false);
            if (b0VarA2 != null) {
                m2.j("MicroMsg.OrientationConfigListenerHelper", "stopListen appId:%s", b0VarA2.f78080b);
                b0VarA2.f78080b = "";
                b0VarA2.f78081c = null;
                b0VarA2.f78079a = false;
                b0VarA2.f78084f = e4.NONE;
            }
            if (this.f78141g) {
                this.f78142h.disable();
                this.f78142h = null;
                this.f78141g = false;
            }
        }
        return o("ok");
    }
}
