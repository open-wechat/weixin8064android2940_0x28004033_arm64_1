package d61;

import android.app.Activity;
import android.nfc.NfcAdapter;
import com.tencent.mm.plugin.appbrand.utils.k3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import oh5.f0;

/* loaded from: classes8.dex */
public final class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f208339e;

    public t(w wVar, di5.l lVar) {
        this.f208338d = wVar;
        this.f208339e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar;
        b bVar = (b) this.f208338d.f208351b;
        bVar.f208301e = false;
        AtomicBoolean atomicBoolean = bVar.f208300d;
        if (atomicBoolean.get()) {
            try {
                m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "disableReaderMode", null);
                Activity activityA = ((k3) ((h) bVar).f208297a).a();
                if (activityA == null) {
                    m2.e("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "disableReaderMode, activity is null", null);
                } else {
                    NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(a3.f181960a);
                    kotlin.jvm.internal.o.d(defaultAdapter);
                    defaultAdapter.disableReaderMode(activityA);
                }
                atomicBoolean.set(false);
                cVar = c.f208305d;
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.AbsNFCDiscoverable", "stopDiscovery failed since " + e16, null);
                cVar = c.f208306e;
            }
        } else {
            cVar = c.f208308g;
        }
        int iOrdinal = cVar.ordinal();
        di5.l lVar = this.f208339e;
        if (iOrdinal == 0) {
            lVar.invoke(new y(f0.f319900a));
        } else if (iOrdinal != 3) {
            lVar.invoke(new x(13017, "system internal error"));
        } else {
            lVar.invoke(new x(13018, "NFC discovery has not started"));
        }
    }
}
