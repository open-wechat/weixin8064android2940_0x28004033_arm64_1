package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes.dex */
public final class q0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ChooseLanguageUI f69769d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q0(ChooseLanguageUI chooseLanguageUI) {
        super(0);
        this.f69769d = chooseLanguageUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeButton) this.f69769d.findViewById(R.id.ihs);
    }
}
