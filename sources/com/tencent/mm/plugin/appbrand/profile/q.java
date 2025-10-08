package com.tencent.mm.plugin.appbrand.profile;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.plugin.appbrand.utils.w2;
import com.tencent.mm.sdk.platformtools.m2;
import gl.d4;
import java.util.Arrays;
import java.util.Locale;
import org.json.JSONObject;
import vj.y6;
import vj.z6;
import wk5.n0;

/* loaded from: classes8.dex */
public final class q implements y6 {

    /* renamed from: a */
    public final /* synthetic */ v f82607a;

    public q(v vVar) {
        this.f82607a = vVar;
    }

    @Override // vj.y6
    public String a() {
        v vVar = this.f82607a;
        t8 t8Var = vVar.f82600e;
        if (t8Var != null) {
            kotlin.jvm.internal.o.d(t8Var);
            if (t8Var.getRuntime() != null) {
                StringBuilder sb6 = new StringBuilder();
                t8 t8Var2 = vVar.f82600e;
                kotlin.jvm.internal.o.d(t8Var2);
                sb6.append(je.b.a(t8Var2).f72849e);
                sb6.append('-');
                t8 t8Var3 = vVar.f82600e;
                kotlin.jvm.internal.o.d(t8Var3);
                sb6.append(t8Var3.getAppId());
                return sb6.toString();
            }
        }
        return "\u5c0f\u7a0b\u5e8f\u9884\u8c03\u8bd5\u73af\u5883(\u8c03\u8bd5\u51b7\u542f\u52a8\u9700\u5148\u8fde\u63a5)-" + vVar.f82611o;
    }

    @Override // vj.y6
    public void b() {
        m2.j("MicroMsg.LuggageProfileManagerWC", this + " onOpen", null);
    }

    @Override // vj.y6
    public void c(String str) {
        z6 z6Var = (z6) ((oh5.n) this.f82607a.f82612p).getValue();
        if (z6Var != null) {
            ((es1.k) z6Var).ga(this, str);
        }
    }

    @Override // vj.y6
    public String d() {
        return a();
    }

    @Override // vj.y6
    public void e(String str) {
        com.tencent.mm.plugin.appbrand.jsruntime.t f139120e;
        Boolean boolValueOf;
        boolean zB = false;
        v vVar = this.f82607a;
        if (str != null) {
            e eVar = vVar.f82615s;
            if (eVar != null) {
                u uVar = (u) eVar;
                JSONObject jSONObject = new JSONObject(str);
                String strOptString = jSONObject.optString(oa.b.METHOD, "");
                kotlin.jvm.internal.o.d(strOptString);
                if (n0.y(strOptString, "HeapProfiler", false)) {
                    if (jSONObject.has(d4.COL_ID)) {
                        uVar.f82610a.add(Integer.valueOf(jSONObject.getInt(d4.COL_ID)));
                    }
                    zB = true;
                }
                boolValueOf = Boolean.valueOf(zB);
            } else {
                boolValueOf = null;
            }
            zB = kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE);
        }
        if (zB) {
            vVar.m(str);
            return;
        }
        kotlin.jvm.internal.o.d(str);
        vVar.getClass();
        if (vVar.f82599d) {
            String str2 = String.format(Locale.ENGLISH, "ProfileGlobal.onExternalInspectMessage('%s')", Arrays.copyOf(new Object[]{w2.a(str)}, 1));
            kotlin.jvm.internal.o.f(str2, "format(...)");
            t8 t8Var = vVar.f82600e;
            if (t8Var == null || (f139120e = t8Var.getF139120e()) == null) {
                return;
            }
            f139120e.evaluateJavascript(str2, new t(str));
        }
    }

    @Override // vj.y6
    public String name() {
        return "MiniProgramEnvironment-" + this.f82607a.f82611o;
    }

    @Override // vj.y6
    public void onClose() {
        m2.j("MicroMsg.LuggageProfileManagerWC", this + " onClose", null);
    }
}
