package com.tencent.mm.plugin.appbrand.jsapi.file;

import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.jsapi.file.OpenFileRequest;
import com.tencent.mm.ui.MMActivity;
import tw4.t4;

/* loaded from: classes13.dex */
public class n2 implements t4 {

    /* renamed from: d */
    public final /* synthetic */ o2 f76330d;

    public n2(o2 o2Var) {
        this.f76330d = o2Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        o2 o2Var = this.f76330d;
        if (itemId == 0) {
            gg5.t0.j(o2Var.f76331a.f76245g);
            oc0.r rVar = (oc0.r) bv4.n0.c(oc0.r.class);
            OpenFileRequest.a aVar = o2Var.f76331a;
            MMActivity activityContext = aVar.getActivityContext();
            String str = aVar.f76243e;
            String str2 = aVar.f76244f;
            String str3 = aVar.f76245g;
            ((nc0.u) rVar).getClass();
            com.tencent.mm.xwebutil.i.f(activityContext, str, str2, str3, 0L, "", false);
            return;
        }
        if (itemId == 1) {
            gg5.t0.i(o2Var.f76331a.f76245g);
            bs.v vVar = (bs.v) bv4.n0.c(bs.v.class);
            OpenFileRequest.a aVar2 = o2Var.f76331a;
            MMActivity activityContext2 = aVar2.getActivityContext();
            String str4 = aVar2.f76243e;
            String str5 = aVar2.f76245g;
            ((as.a) vVar).getClass();
            com.tencent.mm.pluginsdk.ui.tools.f.o(activityContext2, str4, str5, 8);
            return;
        }
        if (itemId == 2) {
            if (o2Var.f76331a.getAppBrandTaskProxyUI() != null) {
                OpenFileRequest.a aVar3 = o2Var.f76331a;
                if (aVar3.getAppBrandTaskProxyUI().f73956r != null) {
                    aVar3.getAppBrandTaskProxyUI().f73956r.B(false);
                    return;
                }
                return;
            }
            return;
        }
        if (itemId == 3) {
            if (o2Var.f76331a.getAppBrandTaskProxyUI() != null) {
                OpenFileRequest.a aVar4 = o2Var.f76331a;
                if (aVar4.getAppBrandTaskProxyUI().f73956r != null) {
                    aVar4.getAppBrandTaskProxyUI().f73956r.B(true);
                    return;
                }
                return;
            }
            return;
        }
        if (itemId == 4) {
            o2Var.f76331a.F();
        } else {
            if (itemId != 5) {
                return;
            }
            ((m70.g) ((n70.b0) bv4.n0.c(n70.b0.class))).da(o2Var.f76331a.getActivityContext(), o2Var.f76331a.f76243e, new m2(this));
        }
    }
}
