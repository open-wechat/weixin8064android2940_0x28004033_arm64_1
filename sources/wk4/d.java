package wk4;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.ui.v9;
import com.tencent.pigeon.ext_device.ExtDeviceLoginFlutterAPI;

/* loaded from: classes7.dex */
public final class d implements v9 {

    /* renamed from: d */
    public final /* synthetic */ g f393178d;

    public d(g gVar) {
        this.f393178d = gVar;
    }

    @Override // com.tencent.mm.ui.qc
    public final void mmOnActivityResult(int i16, int i17, Intent intent) {
        if (i16 != 101) {
            return;
        }
        b bVar = b.f393174d;
        g gVar = this.f393178d;
        if (intent != null) {
            Bundle bundleExtra = intent.getBundleExtra("result_data");
            if (i17 == -1 && bundleExtra != null) {
                String string = bundleExtra.getString("go_next", "");
                if (kotlin.jvm.internal.o.b(string, "continue_login")) {
                    gVar.f393187g = false;
                    ExtDeviceLoginFlutterAPI extDeviceLoginFlutterAPI = gVar.f393184d;
                    if (extDeviceLoginFlutterAPI != null) {
                        extDeviceLoginFlutterAPI.confirmLogin(c.f393177d);
                    }
                } else if (kotlin.jvm.internal.o.b(string, "cancel_login")) {
                    gVar.f393187g = false;
                    ExtDeviceLoginFlutterAPI extDeviceLoginFlutterAPI2 = gVar.f393184d;
                    if (extDeviceLoginFlutterAPI2 != null) {
                        extDeviceLoginFlutterAPI2.cancelLogin(bVar);
                    }
                }
            }
        }
        if (gVar.f393187g) {
            gVar.f393187g = false;
            ExtDeviceLoginFlutterAPI extDeviceLoginFlutterAPI3 = gVar.f393184d;
            if (extDeviceLoginFlutterAPI3 != null) {
                extDeviceLoginFlutterAPI3.cancelLogin(bVar);
            }
        }
    }
}
