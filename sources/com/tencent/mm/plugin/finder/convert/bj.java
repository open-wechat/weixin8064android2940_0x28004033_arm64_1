package com.tencent.mm.plugin.finder.convert;

import android.content.Intent;

/* loaded from: classes2.dex */
public final class bj extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ej f97448d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bj(ej ejVar) {
        super(0);
        this.f97448d = ejVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f97448d.getActivity().getIntent();
        boolean z16 = false;
        if (intent != null && intent.getBooleanExtra("is_from_ad", false)) {
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
