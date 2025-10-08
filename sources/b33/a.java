package b33;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import m33.e;
import oh5.l;
import ph5.c1;
import uc.f;
import zc1.n0;
import zc1.o0;

/* loaded from: classes6.dex */
public final class a extends e {
    @Override // m33.d
    public HashMap t() {
        String strA = o0.a(a3.f181960a, "", (n0) f.a(n0.class));
        m2.j("MBBrandServiceJsApiGetSystemInfoAsync", "userAgent:" + strA, null);
        return c1.h(new l("userAgent", strA));
    }
}
