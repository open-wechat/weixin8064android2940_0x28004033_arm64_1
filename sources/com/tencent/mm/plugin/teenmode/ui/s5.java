package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMClearEditText;

/* loaded from: classes7.dex */
public final class s5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TeenModeGuardianInfoUI f163231d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s5(TeenModeGuardianInfoUI teenModeGuardianInfoUI) {
        super(0);
        this.f163231d = teenModeGuardianInfoUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMClearEditText) this.f163231d.findViewById(R.id.kbl);
    }
}
