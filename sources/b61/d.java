package b61;

import android.content.Context;
import android.nfc.NfcAdapter;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public abstract class d {
    public static boolean a() {
        return a3.f181960a.getPackageManager().hasSystemFeature("android.hardware.nfc.hce");
    }

    public static boolean b() {
        Context context = a3.f181960a;
        return context.getPackageManager().hasSystemFeature("android.hardware.nfc") && NfcAdapter.getDefaultAdapter(context) != null;
    }

    public static boolean c() {
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(a3.f181960a);
        if (defaultAdapter != null) {
            return defaultAdapter.isEnabled();
        }
        m2.j("MicroMsg.HceUtils", "no nfc chip !", null);
        return false;
    }
}
