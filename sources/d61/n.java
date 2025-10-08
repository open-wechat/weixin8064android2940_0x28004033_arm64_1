package d61;

import android.nfc.Tag;
import android.nfc.tech.TagTechnology;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import oh5.f0;

/* loaded from: classes8.dex */
public final class n implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f208319d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f208320e;

    /* renamed from: f */
    public final /* synthetic */ String f208321f;

    public n(w wVar, di5.l lVar, String str) {
        this.f208319d = wVar;
        this.f208320e = lVar;
        this.f208321f = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        TagTechnology tagTechnology;
        Object obj;
        w wVar = this.f208319d;
        Tag tagA = w.a(wVar);
        di5.l lVar = this.f208320e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        e61.d.f218963h.getClass();
        e61.d dVar = (e61.d) e61.d.f218964i.get(this.f208321f);
        if (dVar == null) {
            lVar.invoke(new x(13014, "invalid tech"));
        }
        if (dVar == null) {
            return;
        }
        d dVar2 = wVar.f208351b;
        if (((b) dVar2).f208299c.contains(dVar)) {
            lVar.invoke(new x(13022, "Tech already connected"));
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
            tagTechnology.connect();
            ((b) dVar2).f208299c.add(dVar);
            lVar.invoke(new y(f0.f319900a));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.NFCReadWriteManager", "connect failed since " + e16, null);
            lVar.invoke(new x(13017, "system internal error: " + e16.getMessage()));
        }
    }
}
