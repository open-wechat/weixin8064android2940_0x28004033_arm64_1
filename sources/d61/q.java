package d61;

import android.nfc.Tag;
import android.nfc.tech.TagTechnology;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208329d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f208330e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f208331f;

    public q(w wVar, di5.l lVar, String str) {
        this.f208329d = wVar;
        this.f208330e = lVar;
        this.f208331f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TagTechnology tagTechnology;
        Object obj;
        Tag tagA = w.a(this.f208329d);
        di5.l lVar = this.f208330e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        e61.d.f218963h.getClass();
        e61.d dVar = (e61.d) e61.d.f218964i.get(this.f208331f);
        if (dVar == null) {
            lVar.invoke(new x(13014, "invalid tech"));
        }
        if (dVar == null) {
            return;
        }
        try {
            obj = hn5.b.i(dVar.f218974e).b("get", tagA).f263458b;
        } catch (Exception unused) {
            lVar.invoke(new x(13015, "unavailable tech"));
            tagTechnology = null;
        }
        if (obj == null) {
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        tagTechnology = (TagTechnology) obj;
        if (tagTechnology == null) {
            return;
        }
        try {
            lVar.invoke(new y(Boolean.valueOf(tagTechnology.isConnected())));
        } catch (Exception e16) {
            m2.j("MicroMsg.AppBrand.NFCReadWriteManager", "check isConnected failed since " + e16, null);
            lVar.invoke(new x(13017, "system internal error: " + e16.getMessage()));
        }
    }
}
