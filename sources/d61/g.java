package d61;

import android.nfc.NdefMessage;
import android.nfc.NfcAdapter;
import android.nfc.Tag;
import android.nfc.tech.Ndef;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes8.dex */
public final class g implements NfcAdapter.ReaderCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f208311a;

    public g(h hVar) {
        this.f208311a = hVar;
    }

    @Override // android.nfc.NfcAdapter.ReaderCallback
    public final void onTagDiscovered(Tag tag) {
        ArrayList arrayList;
        String string;
        Ndef ndef;
        NdefMessage cachedNdefMessage;
        this.f208311a.f208299c.clear();
        this.f208311a.f208314i = tag;
        if (tag == null) {
            m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "onTagDiscovered, discoveredTag is null", null);
            return;
        }
        di5.q qVar = this.f208311a.f208298b;
        if (qVar == null) {
            m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "onTagDiscovered, onDiscoveryListener is null", null);
            return;
        }
        byte[] id6 = tag.getId();
        String[] techList = tag.getTechList();
        if (techList != null) {
            arrayList = new ArrayList();
            for (String str : techList) {
                e61.d.f218963h.getClass();
                String str2 = (String) e61.d.f218965m.get(str);
                if (str2 != null) {
                    arrayList.add(str2);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", "onTagDiscovered, techs is empty", null);
            return;
        }
        List listC = (!arrayList.contains(e61.d.f218971s.f218973d) || (ndef = Ndef.get(tag)) == null || (cachedNdefMessage = ndef.getCachedNdefMessage()) == null) ? null : ph5.b0.c(cachedNdefMessage);
        StringBuilder sb6 = new StringBuilder("onTagDiscovered, id: ");
        if (id6 != null) {
            string = Arrays.toString(id6);
            kotlin.jvm.internal.o.f(string, "toString(...)");
        } else {
            string = null;
        }
        sb6.append(string);
        sb6.append(", techs: ");
        sb6.append(arrayList);
        m2.j("MicroMsg.AppBrand.NFCDiscoverableReaderModeImpl", sb6.toString(), null);
        qVar.invoke(id6, arrayList, listC);
    }
}
