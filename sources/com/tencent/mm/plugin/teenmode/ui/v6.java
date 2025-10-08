package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;
import com.tenpay.android.wechat.TempSecureEditText;

/* loaded from: classes7.dex */
public final class v6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163264d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        super(0);
        this.f163264d = teenModePrivatePwdUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TempSecureEditText) this.f163264d.findViewById(R.id.kpq);
    }
}
