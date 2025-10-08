package com.tencent.mm.plugin.appbrand.jsapi.file;

import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class m2 implements n70.a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n2 f76323a;

    public m2(n2 n2Var) {
        this.f76323a = n2Var;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        n2 n2Var = this.f76323a;
        co.a.makeText(n2Var.f76330d.f76331a.getActivityContext(), n2Var.f76330d.f76331a.getActivityContext().getString(R.string.jzm, mt4.c.c(str2)), 1).show();
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        n2 n2Var = this.f76323a;
        co.a.makeText(n2Var.f76330d.f76331a.getActivityContext(), n2Var.f76330d.f76331a.getActivityContext().getString(R.string.jzl), 1).show();
    }
}
