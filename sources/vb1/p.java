package vb1;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import java.util.HashMap;
import l23.d0;
import org.json.JSONException;
import t91.x0;

/* loaded from: classes8.dex */
public final class p extends d0 implements q {

    /* renamed from: d, reason: collision with root package name */
    public final Class f380771d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f380772e;

    public p(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        this.f380771d = clazz;
        this.f380772e = oh5.h.a(new o(this));
    }

    @Override // l23.c0
    public String f() {
        Object value = ((oh5.n) this.f380772e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (String) value;
    }

    @Override // l23.d0
    public l23.a0 q(l23.a0 data) throws JSONException {
        l23.a0 a0Var;
        l23.a0 a0Var2;
        kotlin.jvm.internal.o.g(data, "data");
        String str = this.f295325c;
        if (str == null) {
            kotlin.jvm.internal.o.o("privateData");
            throw null;
        }
        String strB = q.b(str);
        if (!(strB == null || strB.length() == 0)) {
            l23.e eVar = this.f295323a;
            kotlin.jvm.internal.o.d(eVar);
            y yVarD = ((t91.z) ((x0) eVar).f362721x).d(strB);
            if (yVarD != null) {
                ub1.c cVar = yVarD.f380789i;
                if (cVar == null) {
                    kotlin.jvm.internal.o.o("jsapiPool");
                    throw null;
                }
                j0 j0Var = (j0) ((HashMap) ((oh5.n) ((j) cVar).f380761b).getValue()).get(f());
                if (j0Var == null) {
                    try {
                        a0Var = (l23.a0) new l23.a0().put("errno", 100).put("errMsg", "fail:jsapi not supported");
                    } catch (Exception unused) {
                        a0Var = new l23.a0();
                    }
                    kotlin.jvm.internal.o.f(a0Var, "errorsInfoToJson(...)");
                    return a0Var;
                }
                z0 z0Var = (z0) j0Var;
                b0 b0Var = yVarD.f380791k;
                if (b0Var == null) {
                    kotlin.jvm.internal.o.o("jsapiInvokePermissionController");
                    throw null;
                }
                if (!b0Var.f380746b.a(b0Var.f380745a.d(), z0Var.getClass())) {
                    try {
                        a0Var2 = (l23.a0) new l23.a0().put("errno", 102).put("errMsg", "fail:jsapi has no permission");
                    } catch (Exception unused2) {
                        a0Var2 = new l23.a0();
                    }
                    kotlin.jvm.internal.o.d(a0Var2);
                    return a0Var2;
                }
                String strA = j0Var instanceof u51.b ? z0Var.A(yVarD.d(), data, yVarD.d().getJsRuntime()) : z0Var.z(yVarD.d(), data);
                kotlin.jvm.internal.o.d(strA);
                l23.a0 a0Var3 = new l23.a0(strA);
                if (!a0Var3.has("errCode")) {
                    a0Var3.put("errCode", 0);
                }
                return a0Var3;
            }
        }
        return new l23.a0();
    }
}
