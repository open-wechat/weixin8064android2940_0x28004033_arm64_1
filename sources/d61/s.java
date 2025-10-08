package d61;

import android.app.Activity;
import android.nfc.NfcAdapter;
import com.tencent.mm.plugin.appbrand.utils.k3;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;
import oh5.f0;

/* loaded from: classes8.dex */
public final class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208336d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f208337e;

    public s(w wVar, di5.l lVar) {
        this.f208336d = wVar;
        this.f208337e = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c cVar;
        b bVar = (b) this.f208336d.f208351b;
        AtomicBoolean atomicBoolean = bVar.f208300d;
        if (atomicBoolean.get()) {
            cVar = c.f208307f;
        } else {
            try {
                h hVar = (h) bVar;
                m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "enableReaderMode", null);
                Activity activityA = ((k3) hVar.f208297a).a();
                if (activityA == null) {
                    m2.e("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "enableReaderMode, activity is null", null);
                } else {
                    NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(a3.f181960a);
                    kotlin.jvm.internal.o.d(defaultAdapter);
                    defaultAdapter.enableReaderMode(activityA, hVar.f208313h, hVar.f208312g, null);
                }
                atomicBoolean.set(true);
                cVar = c.f208305d;
            } catch (Exception e16) {
                m2.s("MicroMsg.AppBrand.AbsNFCDiscoverable", "startDiscovery failed since " + e16, null);
                cVar = c.f208306e;
            }
        }
        int iOrdinal = cVar.ordinal();
        di5.l lVar = this.f208337e;
        if (iOrdinal == 0) {
            lVar.invoke(new y(f0.f319900a));
        } else if (iOrdinal != 2) {
            lVar.invoke(new x(13017, "system internal error"));
        } else {
            lVar.invoke(new x(13021, "NFC discovery already started"));
        }
    }
}
