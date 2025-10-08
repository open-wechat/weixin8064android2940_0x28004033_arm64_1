package com.tencent.mm.plugin.teenmode.ui;

import android.widget.Button;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class k extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ AuthorizationDetailUI f163141d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(AuthorizationDetailUI authorizationDetailUI) {
        super(0);
        this.f163141d = authorizationDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (Button) this.f163141d.findViewById(R.id.a8v);
    }
}
