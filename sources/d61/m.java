package d61;

import android.nfc.Tag;
import android.nfc.tech.TagTechnology;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import oh5.f0;

/* loaded from: classes8.dex */
public final class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f208316d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f208317e;

    /* renamed from: f */
    public final /* synthetic */ String f208318f;

    public m(w wVar, di5.l lVar, String str) {
        this.f208316d = wVar;
        this.f208317e = lVar;
        this.f208318f = str;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        TagTechnology tagTechnology;
        Object obj;
        w wVar = this.f208316d;
        Tag tagA = w.a(wVar);
        di5.l lVar = this.f208317e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        e61.d.f218963h.getClass();
        e61.d dVar = (e61.d) e61.d.f218964i.get(this.f208318f);
        if (dVar == null) {
            lVar.invoke(new x(13014, "invalid tech"));
        }
        if (dVar == null) {
            return;
        }
        d dVar2 = wVar.f208351b;
        if (!((b) dVar2).f208299c.contains(dVar)) {
            lVar.invoke(new x(13023, "Tech has not connected"));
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
            tagTechnology.close();
        } catch (Exception e16) {
            m2.j("MicroMsg.AppBrand.NFCReadWriteManager", "close failed since " + e16, null);
        }
        ((b) dVar2).f208299c.remove(dVar);
        lVar.invoke(new y(f0.f319900a));
    }
}
