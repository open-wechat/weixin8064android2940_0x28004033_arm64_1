package com.tencent.mm.plugin.teenmode.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationRequestUI f163283d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(AuthorizationRequestUI authorizationRequestUI) {
        super(0);
        this.f163283d = authorizationRequestUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f163283d.findViewById(R.id.jk3);
    }
}
