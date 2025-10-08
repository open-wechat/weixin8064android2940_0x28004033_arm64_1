package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.R;
import tw4.g4;
import tw4.o4;

/* loaded from: classes13.dex */
public class l2 implements o4 {

    /* renamed from: d */
    public final /* synthetic */ o2 f76318d;

    public l2(o2 o2Var) {
        this.f76318d = o2Var;
    }

    @Override // tw4.o4
    public void onCreateMMMenu(g4 g4Var) {
        o2 o2Var = this.f76318d;
        g4Var.f(0, o2Var.f76331a.getString(R.string.i24));
        if (o2Var.f76331a.getAppBrandTaskProxyUI() != null && o2Var.f76331a.getAppBrandTaskProxyUI().f73956r != null) {
            g4Var.f(3, o2Var.f76331a.getString(R.string.cfd));
        }
        g4Var.f(1, o2Var.f76331a.getString(R.string.b74));
        g4Var.f(4, o2Var.f76331a.getString(R.string.c__));
        g4Var.f(5, o2Var.f76331a.getString(R.string.c60));
    }
}
