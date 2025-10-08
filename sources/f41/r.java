package f41;

import android.bluetooth.BluetoothAdapter;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JSONObject f225846d;

    /* renamed from: e */
    public final /* synthetic */ s f225847e;

    /* renamed from: f */
    public final /* synthetic */ int f225848f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225849g;

    public r(JSONObject jSONObject, s sVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f225846d = jSONObject;
        this.f225847e = sVar;
        this.f225848f = i16;
        this.f225849g = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        a0 a0VarB = d0.f225808a.b(this.f225846d.optInt("serverId"));
        if (a0VarB == null) {
            m41.a.a(this.f225847e, this.f225848f, this.f225849g, 10020, "fail: no server", null, 16, null);
            return;
        }
        BluetoothAdapter bluetoothAdapterD = m41.b.d();
        if (bluetoothAdapterD == null) {
            m2.j("MicroMsg.BLE.JsApiStopBlePeripheralAdvertising", "invoke: adapter is null", null);
            m41.a.a(this.f225847e, this.f225848f, this.f225849g, 10001, "fail:not available", null, 16, null);
        } else {
            a0VarB.d(bluetoothAdapterD);
            m41.a.b(this.f225847e, this.f225848f, this.f225849g, null);
        }
    }
}
