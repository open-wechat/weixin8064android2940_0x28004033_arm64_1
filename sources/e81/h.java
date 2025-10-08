package e81;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class h implements f81.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f219737a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f219738b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f219739c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f219740d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f219741e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f219742f;

    public h(j jVar, e4 e4Var, AtomicBoolean atomicBoolean, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, Context context) {
        this.f219742f = jVar;
        this.f219737a = e4Var;
        this.f219738b = atomicBoolean;
        this.f219739c = lVar;
        this.f219740d = i16;
        this.f219741e = context;
    }

    public void a(f81.i iVar) {
        m2.j("MicroMsg.JsApiGetWifiList", "onGetWiFiList", null);
        this.f219737a.d();
        m2.j("MicroMsg.WiFiManagerWrapper", "releaseGetWiFiListCallback", null);
        f81.l.f227200g = null;
        AtomicBoolean atomicBoolean = this.f219738b;
        if (atomicBoolean.get()) {
            m2.j("MicroMsg.JsApiGetWifiList", "onGetWiFiList, hasCallback", null);
            return;
        }
        j.C(this.f219742f, this.f219739c, this.f219740d, this.f219741e, iVar);
        atomicBoolean.set(true);
    }
}
