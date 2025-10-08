package bw;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.b8;
import com.tencent.mm.storage.d3;
import org.json.JSONObject;
import ox0.i2;

@cv4.b
/* loaded from: classes7.dex */
public final class j extends bv4.w implements g1 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f18481d = oh5.h.a(i.f18480d);

    /* renamed from: e, reason: collision with root package name */
    public ho.j f18482e;

    public String Ba(String str) {
        dw.a aVarSa = sa();
        if (str == null) {
            str = "";
        }
        String str2 = (String) aVarSa.f216541i.a(str);
        return str2 == null ? "" : str2;
    }

    public String Ca(String str) {
        dw.a aVarSa = sa();
        if (str == null) {
            str = "";
        }
        String str2 = (String) aVarSa.f216543n.a(str);
        if (str2 == null) {
            str2 = "";
        }
        if (x8.K0(str2)) {
            return "";
        }
        String strOptString = new JSONObject(str2).optString("Detail", "");
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        return strOptString;
    }

    public String Fa(String str, boolean z16) {
        String strNa = "";
        String strBa = Ba(str == null ? "" : str);
        if (str == null) {
            str = "";
        }
        String strYa = ya(str);
        if (!x8.K0(strBa) && !x8.K0(strYa)) {
            strNa = ((i2) ((mx0.b0) bv4.n0.c(mx0.b0.class))).Na(strBa, strYa);
            kotlin.jvm.internal.o.f(strNa, "getWordingFromID(...)");
        }
        return (z16 && !x8.K0(strNa) && kotlin.jvm.internal.o.b("3552365301", strBa)) ? "@".concat(strNa) : strNa;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public long Ia(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "username"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = "IntelligenceExternalInfo"
            java.lang.String r0 = r5.ma(r0)
            if (r0 == 0) goto L5f
            org.json.JSONObject r1 = new org.json.JSONObject
            r1.<init>(r0)
            org.json.JSONObject r0 = r1.optJSONObject(r6)
            r1 = 0
            if (r0 == 0) goto L58
            java.lang.String r2 = "toolbar_flag"
            java.lang.Object r0 = r0.opt(r2)
            if (r0 == 0) goto L58
            boolean r2 = r0 instanceof java.lang.String
            java.lang.String r3 = "MicroMsg.ChatBotConfigService"
            if (r2 == 0) goto L35
            java.lang.String r0 = (java.lang.String) r0
            long r0 = com.tencent.mm.sdk.platformtools.x8.E1(r0)
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
        L33:
            r1 = r0
            goto L4d
        L35:
            boolean r2 = r0 instanceof java.lang.Long
            if (r2 == 0) goto L3c
            java.lang.Long r0 = (java.lang.Long) r0
            goto L33
        L3c:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r4 = "[-] bad toolbar flag value from dynamic config: "
            r2.<init>(r4)
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            com.tencent.mm.sdk.platformtools.m2.e(r3, r0, r1)
        L4d:
            if (r1 == 0) goto L58
            java.lang.String r0 = "[+] get 'toolbar_flag' from dynamic config, username: %s, value: %s"
            java.lang.Object[] r2 = new java.lang.Object[]{r6, r1}
            com.tencent.mm.sdk.platformtools.m2.j(r3, r0, r2)
        L58:
            if (r1 == 0) goto L5f
            long r0 = r1.longValue()
            goto L74
        L5f:
            dw.a r0 = r5.sa()
            dw.c r0 = r0.f216540h
            java.lang.Object r6 = r0.a(r6)
            java.lang.Long r6 = (java.lang.Long) r6
            if (r6 == 0) goto L72
            long r0 = r6.longValue()
            goto L74
        L72:
            r0 = 0
        L74:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: bw.j.Ia(java.lang.String):long");
    }

    public boolean aa(b8 b8Var) {
        if (b8Var != null && fa(b8Var)) {
            return (x8.K0(Ba(b8Var.f183259a)) && x8.K0(Ba(b8Var.E))) ? false : true;
        }
        return false;
    }

    public boolean da(String str) {
        return ga(str) && !x8.K0(Ba(str));
    }

    public boolean fa(b8 b8Var) {
        if (b8Var == null) {
            return false;
        }
        return ga(b8Var.f183259a) || ga(b8Var.E);
    }

    public boolean ga(String str) {
        if (d3.I4(str)) {
            return pg.a.i("clicfg_enable_yuanbao_show_openim_info_android", false);
        }
        return false;
    }

    public final String ma(String str) {
        boolean zContainsKey;
        ho.j jVar = this.f18482e;
        boolean z16 = false;
        if (jVar != null) {
            synchronized (jVar) {
                if (!jVar.f263485b) {
                    m2.e("MicroMsg.DynamicConfig", "DynamicConfig hadnot load", null);
                    jVar.f();
                }
                str.trim();
                jVar.f263484a.containsKey(str);
                zContainsKey = jVar.f263484a.containsKey(str);
            }
            if (zContainsKey) {
                z16 = true;
            }
        }
        if (!z16) {
            return null;
        }
        ho.j jVar2 = this.f18482e;
        String strD = jVar2 != null ? jVar2.d(str) : null;
        boolean z17 = x8.f182599a;
        return strD == null ? "" : strD;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f18482e = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b();
    }

    public final dw.a sa() {
        return (dw.a) ((oh5.n) this.f18481d).getValue();
    }

    public String ya(String str) {
        dw.a aVarSa = sa();
        if (str == null) {
            str = "";
        }
        String str2 = (String) aVarSa.f216542m.a(str);
        return str2 == null ? "" : str2;
    }
}
