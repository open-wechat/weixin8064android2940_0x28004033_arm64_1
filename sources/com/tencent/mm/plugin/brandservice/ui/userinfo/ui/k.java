package com.tencent.mm.plugin.brandservice.ui.userinfo.ui;

import c75.r;
import c75.s;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import kotlin.jvm.internal.q;
import pb3.t0;

/* loaded from: classes4.dex */
public final class k extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ BrandServiceUserInfoManageUI f89204d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(BrandServiceUserInfoManageUI brandServiceUserInfoManageUI) {
        super(0);
        this.f89204d = brandServiceUserInfoManageUI;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = BrandServiceUserInfoManageUI.f89184i;
        final BrandServiceUserInfoManageUI brandServiceUserInfoManageUI = this.f89204d;
        return new t0((MvvmList) ((oh5.n) brandServiceUserInfoManageUI.f89186f).getValue(), new s() { // from class: com.tencent.mm.plugin.brandservice.ui.userinfo.ui.BrandServiceUserInfoManageUI$buildItemConvertFactory$1
            @Override // c75.s
            public r getItemConvert(int type) {
                if (type != 1) {
                    return new e();
                }
                BrandServiceUserInfoManageUI brandServiceUserInfoManageUI2 = brandServiceUserInfoManageUI;
                int i17 = BrandServiceUserInfoManageUI.f89184i;
                return new d(brandServiceUserInfoManageUI2.f89185e == 1);
            }
        }, false, 4, null);
    }
}
