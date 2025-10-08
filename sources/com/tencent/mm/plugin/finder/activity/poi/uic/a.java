package com.tencent.mm.plugin.finder.activity.poi.uic;

import androidx.appcompat.app.AppCompatActivity;
import wq4.fx4;
import wq4.yw4;
import wq4.zg2;
import wq4.zw5;

/* loaded from: classes2.dex */
public final class a extends b22.d {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // b22.d
    public z12.g L3() {
        return new p22.h((zg2) this.f11289d, getActivity());
    }

    @Override // b22.d
    public String M3() {
        zw5 zw5Var;
        fx4 fx4Var;
        yw4 yw4Var;
        zg2 zg2Var = (zg2) this.f11289d;
        String str = (zg2Var == null || (zw5Var = (zw5) zg2Var.getCustom(4)) == null || (fx4Var = zw5Var.f416444d) == null || (yw4Var = fx4Var.f399475d) == null) ? null : yw4Var.f415576e;
        return str == null ? "" : str;
    }
}
