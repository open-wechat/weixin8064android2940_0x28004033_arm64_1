package n11;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.e9;
import com.tencent.mm.plugin.appbrand.launching.g9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import oh5.f0;
import wq4.lv3;

/* loaded from: classes8.dex */
public final class p implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f308175a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f308176b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f308177c;

    public p(String str, String str2, int i16) {
        this.f308175a = str;
        this.f308176b = str2;
        this.f308177c = i16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        Integer numValueOf = Integer.valueOf(fVar.f66520a);
        Integer numValueOf2 = Integer.valueOf(fVar.f66521b);
        String str = fVar.f66522c;
        String str2 = this.f308175a;
        String str3 = this.f308176b;
        m2.j("MicroMsg.AppBrand.Predownload.CmdPreLaunch", "getContact(%s %s) back, errType %d, errCode %d, errMsg %s", str2, str3, numValueOf, numValueOf2, str);
        lv3 lv3Var = (lv3) fVar.f66523d;
        boolean z16 = false;
        if (lv3Var != null && fVar.f66521b == 0 && fVar.f66520a == 0) {
            String str4 = lv3Var.f404435m;
            if (str4 == null) {
                str4 = "";
            }
            if (!x8.K0(str4)) {
                str3 = str4;
            }
            e9 e9VarCa = h9.Ca();
            String str5 = "appId = [" + str3 + "], storage = null? [%b]";
            Object[] objArr = new Object[1];
            objArr[0] = Boolean.valueOf(e9VarCa == null);
            m2.j("MicroMsg.AppBrand.Predownload.CmdPreLaunch", str5, objArr);
            if (e9VarCa != null) {
                if (!x8.K0(str3)) {
                    g9 g9Var = new g9();
                    g9Var.field_appId = str3;
                    e9VarCa.delete(g9Var, false, "appId");
                }
                if (e9VarCa.G0(str3, (lv3) fVar.f66523d) != null) {
                    z16 = true;
                }
            }
        }
        int i16 = this.f308177c;
        if (z16) {
            o11.f.INSTANCE.b(i16, x61.r.CTRL_INDEX);
        } else {
            o11.f.INSTANCE.b(i16, 170);
        }
        m2.j("MicroMsg.AppBrand.Predownload.CmdPreLaunch", "callInner: preLaunch res = [%b]", Boolean.valueOf(z16));
        return f0.f319900a;
    }
}
