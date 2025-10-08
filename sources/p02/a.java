package p02;

import com.tencent.mm.sdk.platformtools.m2;
import da5.b;
import gl.f3;
import i02.e;
import java.util.List;
import kotlin.jvm.internal.o;
import lt4.d0;
import ph5.p0;
import vz1.s1;

/* loaded from: classes10.dex */
public abstract class a {
    public static final List a(long j16) {
        if (!e.d()) {
            d0 d0VarI = f3.f249354u.i();
            d0VarI.f300465d = f3.f249356w.i(Long.valueOf(j16));
            d0VarI.f300464c = "MicroMsg.SDK.BaseFavCdnInfo";
            return d0VarI.a().k(e.f265980a.a(), s1.class);
        }
        try {
            List listQ0 = f02.a.q0(e.f265980a.b().getAllObjects(b.a(), "FavCdnInfo", b.f209582d.eq(j16)));
            o.d(listQ0);
            return listQ0;
        } catch (Exception e16) {
            m2.e("MicroMsg.FavCdnStorageKt", "Operation failed: " + e16.getMessage(), null);
            return p0.f327427d;
        }
    }
}
