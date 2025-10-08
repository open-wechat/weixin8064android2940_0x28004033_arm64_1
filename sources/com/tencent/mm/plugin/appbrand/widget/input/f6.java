package com.tencent.mm.plugin.appbrand.widget.input;

import com.tenpay.miniapp.MiniAppSecureEditText;

/* loaded from: classes10.dex */
public final class f6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f86188d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f6(String str) {
        super(1);
        this.f86188d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MiniAppSecureEditText it = (MiniAppSecureEditText) obj;
        kotlin.jvm.internal.o.g(it, "it");
        it.customAppendSalt(this.f86188d);
        return oh5.f0.f319900a;
    }
}
