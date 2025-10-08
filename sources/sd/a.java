package sd;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.media.b8;
import com.tencent.mm.plugin.appbrand.jsapi.media.o;
import com.tencent.mm.plugin.appbrand.jsapi.media.s1;
import com.tencent.mm.plugin.appbrand.jsapi.media.t1;
import com.tencent.mm.plugin.appbrand.jsapi.nf;
import com.tencent.mm.plugin.appbrand.jsapi.of;
import com.tencent.mm.plugin.appbrand.jsapi.picker.k;
import com.tencent.mm.plugin.appbrand.utils.e5;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import nb1.r;
import u51.q;
import uc.f;

/* loaded from: classes8.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final Map f354809a;

    static {
        Map map = of.f77599a;
        q.f370034p = new nf();
        k.f77856i = r.f309633b;
        f.e(o61.a.class, e5.f85194d);
        f.e(s1.class, b8.f76898d);
        f.e(t1.class, new o(com.tencent.mm.plugin.appbrand.jsapi.media.k.f77054a, null, 2, null));
    }

    public a() {
        new HashMap();
        this.f354809a = new HashMap();
    }

    public void a(j0 j0Var) {
        if (j0Var == null || x8.K0(j0Var.k())) {
            return;
        }
        ((HashMap) this.f354809a).put(j0Var.k(), j0Var);
    }
}
