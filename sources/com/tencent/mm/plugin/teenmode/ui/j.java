package com.tencent.mm.plugin.teenmode.ui;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AuthorizationDetailUI authorizationDetailUI) {
        super(0);
        this.f163131d = authorizationDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f163131d.findViewById(R.id.a8x);
    }
}
