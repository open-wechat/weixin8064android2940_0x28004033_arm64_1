package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;

/* loaded from: classes7.dex */
public class jf extends a implements ym.e {
    @Override // ym.d
    public void K(int i16, int i17, Intent intent) {
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        Intent intent = this.f186947d.g().getIntent();
        if (intent.getIntExtra("SendAppMessageWrapper_Scene", 0) != 3) {
            return;
        }
        intent.setClass(this.f186947d.g(), SendAppMessageWrapperUI.class);
        intent.putExtra("Select_Conv_User", this.f186947d.v());
        this.f186947d.X(intent, com.tencent.mm.plugin.appbrand.jsapi.la.CTRL_INDEX, new Cif(this, intent));
    }
}
