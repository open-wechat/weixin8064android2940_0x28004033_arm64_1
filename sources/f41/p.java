package f41;

import android.bluetooth.le.AdvertiseSettings;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class p extends y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q f225842a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f225843b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f225844c;

    public p(q qVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f225842a = qVar;
        this.f225843b = i16;
        this.f225844c = lVar;
    }

    @Override // android.bluetooth.le.AdvertiseCallback
    public void onStartFailure(int i16) {
        String str;
        super.onStartFailure(i16);
        m2.e("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "Not broadcasting: " + i16, null);
        if (i16 == 1) {
            str = "fail:data too large";
        } else if (i16 == 2) {
            str = "fail:too many advertisers";
        } else if (i16 == 3) {
            str = "fail:already started";
        } else if (i16 == 4) {
            str = "fail:internal error";
        } else if (i16 != 5) {
            str = "fail:Unhandled " + i16 + " error";
        } else {
            str = "fail:feature unsupported";
        }
        String str2 = str;
        m2.e("MicroMsg.BLE.JsApiStartBlePeripheralAdvertising", "onStartFailure: error msg = " + str2, null);
        m41.a.a(this.f225842a, this.f225843b, this.f225844c, 10008, str2, null, 16, null);
    }

    @Override // android.bluetooth.le.AdvertiseCallback
    public void onStartSuccess(AdvertiseSettings advertiseSettings) {
        super.onStartSuccess(advertiseSettings);
        m41.a.b(this.f225842a, this.f225843b, this.f225844c, null);
    }
}
