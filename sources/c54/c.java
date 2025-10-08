package c54;

import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.f;
import kotlin.jvm.internal.o;
import s53.c0;
import s53.e0;

/* loaded from: classes7.dex */
public final class c extends f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e0 storage) {
        super(storage);
        o.g(storage, "storage");
        g(d(), "textstatusmessage");
        a(new c0(2048, "textstatusmessage", c0.a(5000001L, 5500000L, 308000001L, 408000000L, -1L, -1L)));
    }

    @Override // com.tencent.mm.storage.f
    public String f(String str) {
        boolean z16 = false;
        if (str != null) {
            if (str.length() > 0) {
                z16 = true;
            }
        }
        nh5.a.g(null, z16);
        if (d3.x4(str)) {
            return "textstatusmessage";
        }
        return null;
    }
}
