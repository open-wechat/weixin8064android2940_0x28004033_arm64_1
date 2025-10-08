package d61;

import android.nfc.Tag;
import android.nfc.tech.IsoDep;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class f implements e {

    /* renamed from: a, reason: collision with root package name */
    public static final f f208310a = new f();

    @Override // d61.e
    public void a(Tag tag, String function, e61.a aVar, di5.l callback) {
        Object xVar;
        kotlin.jvm.internal.o.g(tag, "tag");
        kotlin.jvm.internal.o.g(function, "function");
        kotlin.jvm.internal.o.g(callback, "callback");
        IsoDep isoDep = IsoDep.get(tag);
        if (isoDep == null) {
            callback.invoke(new x(13015, "unavailable tech"));
            return;
        }
        if (kotlin.jvm.internal.o.b(function, "getHistoricalBytes")) {
            byte[] historicalBytes = isoDep.getHistoricalBytes();
            if (historicalBytes != null) {
                kotlin.jvm.internal.o.f(Arrays.toString(historicalBytes), "toString(...)");
            } else {
                historicalBytes = null;
            }
            xVar = new y(historicalBytes);
        } else {
            xVar = new x(13024, "function not support");
        }
        callback.invoke(xVar);
    }
}
