package vb1;

import com.tencent.mm.plugin.appbrand.jsapi.j0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import oh5.e0;
import org.json.JSONException;
import t91.x0;

/* loaded from: classes8.dex */
public final class n extends l23.b0 implements q {

    /* renamed from: e, reason: collision with root package name */
    public final Class f380768e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f380769f;

    public n(Class clazz) {
        kotlin.jvm.internal.o.g(clazz, "clazz");
        this.f380768e = clazz;
        this.f380769f = oh5.h.a(new l(this));
    }

    @Override // l23.c0
    public String f() {
        Object value = ((oh5.n) this.f380769f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (String) value;
    }

    @Override // l23.b0
    public l23.b0 q() {
        return new n(this.f380768e);
    }

    @Override // l23.b0
    public void s(l23.a0 data) throws JSONException {
        j0 j0Var;
        l23.a0 a0Var;
        ub1.c cVar;
        l23.a0 a0Var2;
        kotlin.jvm.internal.o.g(data, "data");
        String str = this.f295325c;
        if (str == null) {
            kotlin.jvm.internal.o.o("privateData");
            throw null;
        }
        String strB = q.b(str);
        if (strB == null || strB.length() == 0) {
            return;
        }
        l23.e eVar = this.f295323a;
        kotlin.jvm.internal.o.d(eVar);
        y yVarD = ((t91.z) ((x0) eVar).f362721x).d(strB);
        if (yVarD == null) {
            di5.l lVarR = r();
            try {
                a0Var2 = (l23.a0) new l23.a0().put("errno", 4).put("errMsg", "fail:internal error");
            } catch (Exception unused) {
                a0Var2 = new l23.a0();
            }
            kotlin.jvm.internal.o.f(a0Var2, "errorsInfoToJson(...)");
            lVarR.invoke(a0Var2);
            return;
        }
        try {
            cVar = yVarD.f380789i;
        } catch (e0 e16) {
            m2.e("MicroMsg.WAMagicBrushFrameMBJsApiAsyncWrapper[" + f() + ']', "invoke get exception:" + e16, null);
            j0Var = null;
        }
        if (cVar == null) {
            kotlin.jvm.internal.o.o("jsapiPool");
            throw null;
        }
        j0Var = (j0) ((HashMap) ((oh5.n) ((j) cVar).f380761b).getValue()).get(f());
        if (j0Var != null) {
            kotlinx.coroutines.l.d(yVarD.f380796p, null, null, new m(j0Var, yVarD, this, data, null), 3, null);
            return;
        }
        di5.l lVarR2 = r();
        try {
            a0Var = (l23.a0) new l23.a0().put("errno", 100).put("errMsg", "fail:jsapi not supported");
        } catch (Exception unused2) {
            a0Var = new l23.a0();
        }
        kotlin.jvm.internal.o.f(a0Var, "errorsInfoToJson(...)");
        lVarR2.invoke(a0Var);
    }
}
