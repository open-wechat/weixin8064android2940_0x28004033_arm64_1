package d61;

import android.nfc.Tag;

/* loaded from: classes8.dex */
public final class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w f208322d;

    /* renamed from: e */
    public final /* synthetic */ di5.l f208323e;

    /* renamed from: f */
    public final /* synthetic */ String f208324f;

    /* renamed from: g */
    public final /* synthetic */ String f208325g;

    public o(w wVar, di5.l lVar, String str, String str2, e61.a aVar) {
        this.f208322d = wVar;
        this.f208323e = lVar;
        this.f208324f = str;
        this.f208325g = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Tag tagA = w.a(this.f208322d);
        di5.l lVar = this.f208323e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        e61.d.f218963h.getClass();
        e61.d dVar = (e61.d) e61.d.f218964i.get(this.f208324f);
        if (dVar == null) {
            lVar.invoke(new x(13014, "invalid tech"));
        }
        if (dVar == null) {
            return;
        }
        e eVar = dVar.f218975f;
        if (eVar == null) {
            lVar.invoke(new x(13024, "function not support"));
        } else {
            eVar.a(tagA, this.f208325g, null, lVar);
        }
    }
}
