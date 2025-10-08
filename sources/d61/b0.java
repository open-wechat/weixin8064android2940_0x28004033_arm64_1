package d61;

import android.nfc.Tag;
import android.nfc.tech.NfcA;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class b0 implements e {

    /* renamed from: a */
    public static final b0 f208303a = new b0();

    /* renamed from: b */
    public static final oh5.g f208304b = oh5.h.b(oh5.i.f319905f, a0.f208296d);

    @Override // d61.e
    public void a(Tag tag, String function, e61.a aVar, di5.l callback) {
        Object yVar;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(function, "function");
        kotlin.jvm.internal.o.g(callback, "callback");
        NfcA nfcA = NfcA.get(tag);
        if (nfcA == null) {
            callback.invoke(new x(13015, "unavailable tech"));
            return;
        }
        if (kotlin.jvm.internal.o.b(function, "getAtqa")) {
            byte[] atqa = nfcA.getAtqa();
            if (atqa == null) {
                atqa = (byte[]) f208304b.getValue();
            }
            kotlin.jvm.internal.o.f(Arrays.toString(atqa), "toString(...)");
            yVar = new y(atqa);
        } else {
            yVar = kotlin.jvm.internal.o.b(function, "getSak") ? new y(Short.valueOf(nfcA.getSak())) : new x(13024, "function not support");
        }
        callback.invoke(yVar);
    }
}
