package com.tencent.mm.plugin.appbrand.jsapi.profile;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes.dex */
public final class b0 implements o60.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c0 f77898a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r3 f77899b;

    public b0(c0 c0Var, r3 r3Var) {
        this.f77898a = c0Var;
        this.f77899b = r3Var;
    }

    @Override // o60.f0
    public final void onResult(boolean z16, String str, String str2) {
        JumpToProfileResult jumpToProfileResult;
        m2.j("MicroMsg.AppBrand.OpenWeComUserProfile", "handleRequest, isSucceed: " + z16 + ", errMsg: " + str, null);
        if (z16) {
            jumpToProfileResult = new JumpToProfileResult(z.f77945f, "");
        } else {
            if (str == null) {
                str = "";
            }
            jumpToProfileResult = new JumpToProfileResult(z.f77948i, str);
        }
        this.f77898a.finishProcess(jumpToProfileResult);
        this.f77899b.dismiss();
    }
}
