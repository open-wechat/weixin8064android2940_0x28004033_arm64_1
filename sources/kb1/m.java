package kb1;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.util.ArrayList;
import java.util.Collections;
import wd1.g2;
import wq4.ds3;

/* loaded from: classes8.dex */
public class m implements y {

    /* renamed from: a */
    public final /* synthetic */ o f288069a;

    public m(o oVar) {
        this.f288069a = oVar;
    }

    @Override // kb1.y
    public void a(int i16, ArrayList arrayList, int i17, boolean z16) {
        boolean zEquals;
        o oVar = this.f288069a;
        String str = oVar.f288075f;
        ds3 ds3Var = oVar.f288076g;
        int size = ds3Var.f397598e.size();
        t tVar = oVar.f288086t;
        String str2 = oVar.f288075f;
        String str3 = oVar.f288078i;
        String str4 = oVar.f288077h;
        if (size > 1) {
            str = (arrayList == null ? Collections.emptyList() : arrayList).size() > 0 ? (String) arrayList.get(0) : str2;
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "response.jsapi_scope %s, scopeAcc %s, appId %s, api %s", ds3Var.f397606p, str, str4, str3);
            String str5 = ds3Var.f397606p;
            if (str5 == null) {
                ((f) tVar.f288089a).onCancel();
                return;
            }
            zEquals = str5.equals(str);
        } else {
            zEquals = true;
        }
        if (i16 != 1) {
            if (i16 == 2) {
                t.b(oVar.f288086t, oVar.f288079m, str, 2, zEquals, z16, new l(this));
                t.f288088d.e(str4, str3);
                m2.j("MicroMsg.AppBrandJsApiUserAuth", "requestUserAuth, user deny, appId %s, api %s", str4, str3);
                return;
            } else {
                if (i16 != 3) {
                    return;
                }
                t.f288088d.e(str4, str3);
                m2.j("MicroMsg.AppBrandJsApiUserAuth", "requestUserAuth, user cancel, appId %s, api %s", str4, str3);
                ((f) tVar.f288089a).onCancel();
                return;
            }
        }
        t.b(oVar.f288086t, oVar.f288079m, str, 1, zEquals, z16, new k(this, zEquals));
        if (!zEquals) {
            m2.j("MicroMsg.AppBrandJsApiUserAuth", "requestUserAuth appId %s, api %s , target scope:%s, accept scope:%s, deny!", str4, str3, str2, str);
            tVar.f288089a.b(null);
            return;
        }
        if (str2.equals("scope.voip")) {
            com.tencent.mm.plugin.appbrand.y mComponent = oVar.f288074e;
            kotlin.jvm.internal.o.g(mComponent, "mComponent");
            r4 r4VarG = r4.G();
            if (!r4VarG.getBoolean("has_ever_show_wmpf_voip_call_in_scope_auth_notify_bottom_sheet", false)) {
                g2 g2VarS = mComponent.getRuntime().S();
                Context f139119d = mComponent.getF139119d();
                kotlin.jvm.internal.o.f(f139119d, "getContext(...)");
                ((wd1.c0) g2VarS).b(new d0(f139119d));
                r4VarG.putBoolean("has_ever_show_wmpf_voip_call_in_scope_auth_notify_bottom_sheet", true);
            }
        }
        t.f288088d.d(str4, str3);
        m2.j("MicroMsg.AppBrandJsApiUserAuth", "requestUserAuth, user confirm, appId %s, api %s", str4, str3);
    }
}
