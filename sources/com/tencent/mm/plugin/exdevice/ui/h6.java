package com.tencent.mm.plugin.exdevice.ui;

import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class h6 implements com.tencent.mm.plugin.exdevice.model.e3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ExdeviceRankInfoUI f93950a;

    public h6(ExdeviceRankInfoUI exdeviceRankInfoUI) {
        this.f93950a = exdeviceRankInfoUI;
    }

    @Override // com.tencent.mm.plugin.exdevice.model.e3
    public void a(String str) {
        int i16 = ExdeviceRankInfoUI.W;
        ExdeviceRankInfoUI exdeviceRankInfoUI = this.f93950a;
        exdeviceRankInfoUI.getClass();
        ((ds2.b0) bv4.n0.c(ds2.b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        aVar.s(str);
        ((b45.d0) ((ds2.b0) bv4.n0.c(ds2.b0.class))).da(exdeviceRankInfoUI, aVar, ds2.r.a(1));
    }
}
