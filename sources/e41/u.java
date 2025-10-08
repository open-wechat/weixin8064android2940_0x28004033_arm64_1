package e41;

import org.json.JSONException;

/* loaded from: classes8.dex */
public class u implements com.tencent.mm.plugin.appbrand.jsapi.bluetooth.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218443a;

    public u(t tVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f218443a = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.bluetooth.d
    public void onBluetoothStateChange(boolean z16) throws JSONException {
        b0.u(this.f218443a, z16, false);
    }
}
