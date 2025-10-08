package d61;

import android.nfc.NdefMessage;
import android.nfc.Tag;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rd5.t0;

/* loaded from: classes8.dex */
public final class w {

    /* renamed from: c */
    public static final l f208347c = new l(null);

    /* renamed from: d */
    public static final Map f208348d = new ConcurrentHashMap();

    /* renamed from: e */
    public static final j f208349e = new k();

    /* renamed from: a */
    public final String f208350a;

    /* renamed from: b */
    public final d f208351b;

    public w(String appId, d nfcDiscoverable) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(nfcDiscoverable, "nfcDiscoverable");
        this.f208350a = appId;
        this.f208351b = nfcDiscoverable;
        x0.a(appId, new i(this));
    }

    public static final Tag a(w wVar) {
        return ((h) wVar.f208351b).f208314i;
    }

    public static final Throwable b(w wVar, Throwable th6) {
        wVar.getClass();
        if (!(th6 instanceof hn5.c)) {
            return th6;
        }
        Throwable cause = th6.getCause();
        if (cause != null) {
            return cause.getCause();
        }
        return null;
    }

    public final void c(ArrayList filters) {
        kotlin.jvm.internal.o.g(filters, "filters");
        h hVar = (h) this.f208351b;
        hVar.getClass();
        if (filters.size() == 0) {
            return;
        }
        hVar.f208312g = 0;
        Iterator it = filters.iterator();
        while (it.hasNext()) {
            e61.d dVar = (e61.d) it.next();
            if (dVar == e61.d.f218966n) {
                hVar.f208312g |= 1;
            } else if (dVar == e61.d.f218967o) {
                hVar.f208312g |= 2;
            } else if (dVar == e61.d.f218969q) {
                hVar.f208312g |= 4;
            } else if (dVar == e61.d.f218970r) {
                hVar.f208312g |= 8;
            } else {
                m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "setNFCFilters, unsupported %s", dVar.f218973d);
            }
        }
    }

    public final void d(NdefMessage message, di5.l callback) {
        kotlin.jvm.internal.o.g(message, "message");
        kotlin.jvm.internal.o.g(callback, "callback");
        message.toString();
        ((t0) t0.f344539d).h(new v(this, callback, message), "NFC-IO");
    }
}
