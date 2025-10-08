package com.tencent.mm.plugin.brandservice.ui.timeline;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.appcache.w8;

/* loaded from: classes6.dex */
public final class d2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BizTestUI f88696d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d2(BizTestUI bizTestUI) {
        super(0);
        this.f88696d = bizTestUI;
    }

    @Override // di5.a
    public Object invoke() throws Resources.NotFoundException {
        ih4.i iVar = ih4.i.f270105a;
        oh5.g gVar = ih4.i.f270108d;
        int i16 = ((Number) ((oh5.n) gVar).getValue()).intValue() == 1 ? 2 : 0;
        BizTestUI bizTestUI = this.f88696d;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(bizTestUI);
        boolean z16 = ((Number) ((oh5.n) gVar).getValue()).intValue() == 1;
        String str = "";
        g0Var.setTitle("Pkg Info".concat(z16 ? "(preview)" : ""));
        w8 w8VarA = iVar.a("wxfedb0854e2b1820d", i16);
        if (w8VarA != null) {
            str = "BasePkg:md5=" + w8VarA.field_versionMd5 + "\tversion=" + w8VarA.field_version + '\n';
        }
        w8 w8VarA2 = iVar.a("wxf337cbaa27790d8e", i16);
        if (w8VarA2 != null) {
            str = str + "BizPkg:md5=" + w8VarA2.field_versionMd5 + " \tversion=" + w8VarA2.field_version + '\n';
        }
        w8 w8VarA3 = iVar.a("wx97b7aebac2183fd2", i16);
        if (w8VarA3 != null) {
            str = str + "PrefetchBasePkg:md5=" + w8VarA3.field_versionMd5 + " \tversion=" + w8VarA3.field_version + '\n';
        }
        w8 w8VarA4 = iVar.a("wxa06c02b5c00ff39b", i16);
        if (w8VarA4 != null) {
            str = str + "PrefetchBizPkg:md5=" + w8VarA4.field_versionMd5 + " \tversion=" + w8VarA4.field_version + '\n';
        }
        w8 w8VarA5 = iVar.a("wx4456404b7b80670e", i16);
        if (w8VarA5 != null) {
            str = str + "PrefetchBizPkg:md5=" + w8VarA5.field_versionMd5 + " \tversion=" + w8VarA5.field_version + '\n';
        }
        g0Var.s(str);
        g0Var.o(3);
        g0Var.z(3);
        g0Var.x(bizTestUI.getString(R.string.f48130fz1), true, null);
        g0Var.show();
        com.tencent.mm.sdk.platformtools.b0.d(bizTestUI.getContext(), null, str, null);
        return oh5.f0.f319900a;
    }
}
