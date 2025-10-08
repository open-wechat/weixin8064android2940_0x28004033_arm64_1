package com.tencent.mm.console;

import android.content.Context;

/* loaded from: classes2.dex */
public class u implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f61760d;

    public u(Context context) {
        this.f61760d = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (2812 == n1Var.getType()) {
            rg0.j1.d().s(2812, this);
            kt1.a aVar = (kt1.a) n1Var;
            co.a.makeText(this.f61760d, "errType:" + i16 + ", errCode:" + i17 + ", coupon ret_code:" + aVar.f294013f + ", coupon ret_msg:" + aVar.f294014g + ".", 1).show();
        }
    }
}
