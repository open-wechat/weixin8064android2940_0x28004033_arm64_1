package e81;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public class g implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AtomicBoolean f219732d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f219733e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f219734f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f219735g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ j f219736h;

    public g(j jVar, AtomicBoolean atomicBoolean, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, Context context) {
        this.f219736h = jVar;
        this.f219732d = atomicBoolean;
        this.f219733e = lVar;
        this.f219734f = i16;
        this.f219735g = context;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        m2.j("MicroMsg.JsApiGetWifiList", "onTimerExpired", null);
        m2.j("MicroMsg.WiFiManagerWrapper", "releaseGetWiFiListCallback", null);
        f81.l.f227200g = null;
        AtomicBoolean atomicBoolean = this.f219732d;
        if (atomicBoolean.get()) {
            m2.j("MicroMsg.JsApiGetWifiList", "onTimerExpired, hasCallback", null);
            return false;
        }
        f81.i iVarA = f81.l.a(true);
        j.C(this.f219736h, this.f219733e, this.f219734f, this.f219735g, iVarA);
        atomicBoolean.set(true);
        return false;
    }
}
