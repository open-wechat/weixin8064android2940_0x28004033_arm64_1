package ne;

import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.sdk.platformtools.b8;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0007\u0002\u0003\u0004\u0005\u0006\u0007\b\u00a8\u0006\t"}, d2 = {"Lne/f2;", "Lcom/tencent/mm/plugin/appbrand/jsapi/f0;", "ne/v1", "ne/w1", "ne/x1", "ne/z1", "ne/a2", "ne/c2", "ne/d2", "luggage-skyline-ext_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes8.dex */
public final class f2 implements com.tencent.mm.plugin.appbrand.jsapi.f0 {

    /* renamed from: d, reason: collision with root package name */
    public final h21.r f310564d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f310565e;

    /* renamed from: f, reason: collision with root package name */
    public final ICommLibReader f310566f;

    /* renamed from: g, reason: collision with root package name */
    public final c2 f310567g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f310568h;

    /* renamed from: i, reason: collision with root package name */
    public final v1 f310569i;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f310570m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f310571n;

    /* renamed from: o, reason: collision with root package name */
    public final int f310572o;

    /* renamed from: p, reason: collision with root package name */
    public final boolean f310573p;

    /* renamed from: q, reason: collision with root package name */
    public final b8 f310574q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f310575r;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026e  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x01ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:219:0x0352 A[EDGE_INSN: B:219:0x0352->B:152:0x0352 BREAK  A[LOOP:1: B:137:0x0329->B:222:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:222:? A[LOOP:1: B:137:0x0329->B:222:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f2(ge.n r27, h21.r r28, boolean r29) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ne.f2.<init>(ge.n, h21.r, boolean):void");
    }

    public final boolean a(h21.i iVar) {
        c2 c2VarA;
        c2 c2VarA2;
        String str;
        z1 z1VarA;
        z1 z1VarA2;
        if (!(iVar != null && iVar.f258211a)) {
            return false;
        }
        c2 c2Var = this.f310567g;
        if (c2Var == null) {
            return true;
        }
        try {
            String str2 = iVar.f258212b;
            boolean z16 = str2 == null || str2.length() == 0;
            b2 b2Var = c2.f310530e;
            if (z16) {
                c2VarA = c2.f310531f;
            } else {
                String sdkVersionBegin = iVar.f258212b;
                kotlin.jvm.internal.o.f(sdkVersionBegin, "sdkVersionBegin");
                c2VarA = b2Var.a(sdkVersionBegin);
            }
            String str3 = iVar.f258213c;
            if (str3 == null || str3.length() == 0) {
                c2VarA2 = c2.f310532g;
            } else {
                String sdkVersionEnd = iVar.f258213c;
                kotlin.jvm.internal.o.f(sdkVersionEnd, "sdkVersionEnd");
                c2VarA2 = b2Var.a(sdkVersionEnd);
            }
            if (!new d2(c2VarA2, c2VarA, null).e(c2Var)) {
                return false;
            }
            y1 y1Var = z1.f310708e;
            z1 z1Var = new z1(com.tencent.mm.sdk.platformtools.z.f182623h >> 8);
            String str4 = iVar.f258214d;
            if ((str4 == null || str4.length() == 0) || (str = iVar.f258214d) == null || (z1VarA = y1Var.a(str)) == null) {
                z1VarA = z1.f310709f;
            }
            String str5 = iVar.f258215e;
            if (str5 == null || str5.length() == 0) {
                z1VarA2 = z1.f310710g;
            } else {
                String androidVersionEnd = iVar.f258215e;
                kotlin.jvm.internal.o.f(androidVersionEnd, "androidVersionEnd");
                z1VarA2 = y1Var.a(androidVersionEnd);
                if (z1VarA2 == null) {
                    z1VarA2 = z1.f310710g;
                }
            }
            return new a2(z1VarA2, z1VarA, null).e(z1Var);
        } catch (NumberFormatException e16) {
            m2.e("Luggage.WxaRuntimeSkylineConfig", "computeIsDisableSkylineABTestForConfigOptions, compute get exception:" + e16, null);
            return true;
        }
    }

    public final boolean b() {
        if (!this.f310568h) {
            return false;
        }
        int i16 = this.f310572o;
        if (i16 != 2) {
            if (i16 == 1) {
                return false;
            }
            v1 v1Var = this.f310569i;
            if (!(v1Var != null ? v1Var.f310663a : this.f310565e)) {
                if (!(this.f310573p || ((Boolean) ((oh5.n) this.f310575r).getValue()).booleanValue())) {
                    return false;
                }
            }
        }
        return this.f310570m && this.f310571n;
    }
}
