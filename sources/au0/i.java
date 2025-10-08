package au0;

import com.tencent.mm.sdk.platformtools.i2;
import java.util.HashMap;

/* loaded from: classes10.dex */
public final class i extends at4.i {
    public void a(int i16, androidx.lifecycle.y lifecycleOwner, String threadTag, e observer) {
        kotlin.jvm.internal.o.g(lifecycleOwner, "lifecycleOwner");
        kotlin.jvm.internal.o.g(threadTag, "threadTag");
        kotlin.jvm.internal.o.g(observer, "observer");
        Integer numValueOf = Integer.valueOf(i16);
        synchronized (this.f9182a) {
            HashMap map = this.f9182a;
            Object hVar = map.get(numValueOf);
            if (hVar == null) {
                hVar = new at4.h(this, numValueOf);
                map.put(numValueOf, hVar);
            }
            ((at4.h) hVar).observe(lifecycleOwner, threadTag, observer);
        }
        i2.b(observer);
    }
}
