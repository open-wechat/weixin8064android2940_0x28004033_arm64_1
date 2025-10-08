package d61;

import android.nfc.FormatException;
import android.nfc.NdefMessage;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import oh5.f0;

/* loaded from: classes8.dex */
public final class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f208344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.l f208345e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ NdefMessage f208346f;

    public v(w wVar, di5.l lVar, NdefMessage ndefMessage) {
        this.f208344d = wVar;
        this.f208345e = lVar;
        this.f208346f = ndefMessage;
    }

    @Override // java.lang.Runnable
    public final void run() throws IOException, FormatException {
        Tag tagA = w.a(this.f208344d);
        di5.l lVar = this.f208345e;
        if (tagA == null) {
            lVar.invoke(new x(13013, "NFC tag has not been discovered"));
        }
        if (tagA == null) {
            return;
        }
        Ndef ndef = Ndef.get(tagA);
        if (ndef == null) {
            lVar.invoke(new x(13015, "unavailable tech"));
            return;
        }
        try {
            ndef.writeNdefMessage(this.f208346f);
            lVar.invoke(new y(f0.f319900a));
        } catch (Exception e16) {
            m2.s("MicroMsg.AppBrand.NFCReadWriteManager", "writeNdefMessage failed since " + e16, null);
            lVar.invoke(new x(13017, "system internal error: " + e16.getMessage()));
        }
    }
}
