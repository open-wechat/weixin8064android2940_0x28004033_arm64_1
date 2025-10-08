package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes6.dex */
public final class q extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ Context f80960d;

    /* renamed from: e */
    public final /* synthetic */ h7 f80961e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(Context context, h7 h7Var) {
        super(0);
        this.f80960d = context;
        this.f80961e = h7Var;
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText(this.f80960d, "Frame Capture switch success", 0).show();
        this.f80961e.T1().O();
        return oh5.f0.f319900a;
    }
}
