package a61;

import android.content.ComponentName;
import android.content.Context;
import android.nfc.NfcAdapter;
import android.nfc.cardemulation.CardEmulation;
import android.nfc.cardemulation.HostApduService;
import com.tencent.mm.plugin.appbrand.jsapi.nfc.hce.HCEService;
import java.util.Set;
import ph5.n0;

/* loaded from: classes12.dex */
public final class f extends k {

    /* renamed from: c */
    public static z51.a f1386c;

    /* renamed from: d */
    public static f f1387d;

    /* renamed from: b */
    public HostApduService f1388b;

    static {
        new a(null);
    }

    public final CardEmulation f(Context context, z51.a aVar) {
        if (context == null) {
            aVar.b(b("myContext is null"));
            return null;
        }
        NfcAdapter defaultAdapter = NfcAdapter.getDefaultAdapter(context);
        if (defaultAdapter == null) {
            aVar.b(b("getDefaultAdapter is null"));
            return null;
        }
        CardEmulation cardEmulation = CardEmulation.getInstance(defaultAdapter);
        if (cardEmulation != null) {
            return cardEmulation;
        }
        aVar.b(b("cardEmulation is null"));
        return null;
    }

    public final void g(Context context, Set set, z51.a aVar) {
        CardEmulation cardEmulationF = f(context, aVar);
        if (cardEmulationF == null) {
            return;
        }
        kotlin.jvm.internal.o.d(context);
        if (!cardEmulationF.registerAidsForService(new ComponentName(context, (Class<?>) HCEService.class), "payment", n0.Q0(set))) {
            aVar.b(b("registerAidsForService failed"));
            return;
        }
        aVar.b(d("registerAids success aids=" + set));
    }
}
