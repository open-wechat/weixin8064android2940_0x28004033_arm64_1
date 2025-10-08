package com.tencent.mm.plugin.account.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.picker.CustomOptionPickNew;

/* loaded from: classes.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ChooseLanguageUI f69880d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(ChooseLanguageUI chooseLanguageUI) {
        super(0);
        this.f69880d = chooseLanguageUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (CustomOptionPickNew) this.f69880d.findViewById(R.id.ra3);
    }
}
