package com.tencent.mm.plugin.teenmode.ui;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationRequestUI f163278d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(AuthorizationRequestUI authorizationRequestUI) {
        super(0);
        this.f163278d = authorizationRequestUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f163278d.findViewById(R.id.hjn);
    }
}
