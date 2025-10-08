package xj1;

import com.tencent.mm.storage.d3;
import s53.c0;
import s53.e0;

/* loaded from: classes7.dex */
public final class i extends com.tencent.mm.storage.f {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(e0 storage) {
        super(storage);
        kotlin.jvm.internal.o.g(storage, "storage");
        g(d(), "bizfansmessage");
        a(new c0(64, "bizfansmessage", c0.a(5500001L, 6000000L, 408000001L, 458000000L, -1L, -1L)));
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
        if (d3.D3(str)) {
            return "bizfansmessage";
        }
        return null;
    }
}
