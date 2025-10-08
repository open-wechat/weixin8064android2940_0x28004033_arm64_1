package d61;

import android.app.Activity;
import android.content.Context;
import android.nfc.NfcAdapter;
import com.tencent.mm.plugin.appbrand.utils.k3;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.w0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f208295d;

    public a(b bVar) {
        this.f208295d = bVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        Context applicationContext;
        b bVar = this.f208295d;
        Activity activityA = ((k3) bVar.f208297a).a();
        if (activityA != null && (applicationContext = activityA.getApplicationContext()) != null) {
            applicationContext.unregisterReceiver(bVar.f208302f);
        }
        bVar.getClass();
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void e(w0 w0Var) {
        NfcAdapter defaultAdapter;
        super.e(w0Var);
        h hVar = (h) this.f208295d;
        if (hVar.f208300d.getAndSet(false)) {
            m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "onPause, isNFCDiscovering", null);
            try {
                m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "disableReaderMode", null);
                Activity activityA = ((k3) hVar.f208297a).a();
                if (activityA != null && (defaultAdapter = NfcAdapter.getDefaultAdapter(a3.f181960a)) != null) {
                    defaultAdapter.disableReaderMode(activityA);
                }
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "disableReaderMode failed since " + e16, null);
            }
            hVar.f208301e = true;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void g() {
        NfcAdapter defaultAdapter;
        super.g();
        h hVar = (h) this.f208295d;
        if (hVar.f208301e) {
            m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "onResume, isNFCDiscoverySticky", null);
            NfcAdapter defaultAdapter2 = NfcAdapter.getDefaultAdapter(a3.f181960a);
            if (!(defaultAdapter2 != null && true == defaultAdapter2.isEnabled())) {
                m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "onResume, nfc is not enabled", null);
                return;
            }
            try {
                m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "enableReaderMode", null);
                Activity activityA = ((k3) hVar.f208297a).a();
                if (activityA != null && (defaultAdapter = NfcAdapter.getDefaultAdapter(a3.f181960a)) != null) {
                    defaultAdapter.enableReaderMode(activityA, hVar.f208313h, hVar.f208312g, null);
                }
                hVar.f208300d.set(true);
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "enableReaderMode failed since " + e16, null);
            }
            hVar.f208301e = false;
        }
    }
}
