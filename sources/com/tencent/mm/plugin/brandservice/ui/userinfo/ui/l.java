package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.jvm.internal.q;
import pb3.n0;

/* loaded from: classes4.dex */
public final class l extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceUserInfoManageUI f89205d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(BrandServiceUserInfoManageUI brandServiceUserInfoManageUI) {
        super(0);
        this.f89205d = brandServiceUserInfoManageUI;
    }

    @Override // di5.a
    public Object invoke() {
        c cVar = new c(this.f89205d.f89185e);
        n0 n0Var = new n0();
        n0Var.f326459a = true;
        return new MvvmList(cVar, n0Var, this.f89205d, null, null, 24, null);
    }
}
