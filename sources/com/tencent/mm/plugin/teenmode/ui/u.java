package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163241d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(AuthorizationDetailUI authorizationDetailUI) {
        super(0);
        this.f163241d = authorizationDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f163241d.findViewById(R.id.a94);
    }
}
