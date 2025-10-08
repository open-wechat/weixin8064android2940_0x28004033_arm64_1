package px;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appcache.h8;
import com.tencent.mm.plugin.appbrand.appcache.w8;
import com.tencent.mm.plugin.appbrand.service.i5;
import com.tencent.mm.sdk.platformtools.m2;
import j11.w0;
import java.io.InputStream;
import kotlin.jvm.internal.o;
import oh5.f0;
import ph5.q0;

/* loaded from: classes6.dex */
public final class c implements d {

    /* renamed from: a */
    public final w0 f331613a;

    public c(w0 appBundle) {
        o.g(appBundle, "appBundle");
        this.f331613a = appBundle;
    }

    @Override // px.d
    public Object a(Object obj) throws Throwable {
        f0 input = (f0) obj;
        o.g(input, "input");
        i5 i5Var = (i5) n0.c(i5.class);
        w0 w0Var = this.f331613a;
        w8 w8VarAg = i5Var.ag(w0Var.f275952b, w0Var.f275954c);
        q0 q0Var = q0.f327432d;
        if (w8VarAg == null) {
            return q0Var;
        }
        try {
            h8 h8Var = new h8(w8VarAg.field_pkgPath);
            h8Var.a();
            InputStream inputStreamC = h8Var.c("/ecs_ext.json");
            try {
                o.d(inputStreamC);
                String str = new String(ai5.a.c(inputStreamC), wk5.c.f393260a);
                ai5.b.a(inputStreamC, null);
                m2.j("GetFeatureListTask", "ecs_ext.json -> ".concat(str), null);
                return b.f331612a.a(str);
            } finally {
            }
        } catch (Exception unused) {
            m2.j("GetFeatureListTask", "no ecs_ext.json", null);
            return q0Var;
        }
    }
}
