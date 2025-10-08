package d61;

import android.nfc.Tag;
import android.nfc.tech.TagTechnology;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class p implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208326d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f208327e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f208328f;

    public p(w wVar, di5.l lVar, String str) {
        this.f208326d = wVar;
        this.f208327e = lVar;
        this.f208328f = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        TagTechnology tagTechnology;
        Object obj;
        w wVar = this.f208326d;
        Tag tagA = w.a(wVar);
        di5.l lVar = this.f208327e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        e61.d.f218963h.getClass();
        e61.d dVar = (e61.d) e61.d.f218964i.get(this.f208328f);
        if (dVar == null) {
            lVar.invoke(new x(13014, "invalid tech"));
        }
        if (dVar == null) {
            return;
        }
        if (e61.d.f218971s == dVar) {
            lVar.invoke(new x(13024, "function not support"));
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
            Integer num = (Integer) hn5.b.h(tagTechnology).b("getMaxTransceiveLength", new Object[0]).f263458b;
            kotlin.jvm.internal.o.d(num);
            lVar.invoke(new y(num));
        } catch (Exception e16) {
            Throwable thB = w.b(wVar, e16);
            m2.s("MicroMsg.AppBrand.NFCReadWriteManager", "getMaxTransceiveLength failed since " + thB, null);
            StringBuilder sb6 = new StringBuilder("system internal error: ");
            sb6.append(thB != null ? thB.getMessage() : null);
            lVar.invoke(new x(13017, sb6.toString()));
        }
    }
}
