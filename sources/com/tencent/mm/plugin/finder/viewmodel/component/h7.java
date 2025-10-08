package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.api.SmileyPanel;
import com.tencent.mm.pluginsdk.ui.ChatFooterPanel;

/* loaded from: classes2.dex */
public final class h7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderBulletUIC f126529d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h7(FinderBulletUIC finderBulletUIC) {
        super(0);
        this.f126529d = finderBulletUIC;
    }

    @Override // di5.a
    public Object invoke() {
        FinderBulletUIC finderBulletUIC = this.f126529d;
        SmileyPanel smileyPanelC = vj.y9.c(finderBulletUIC.getContext(), false);
        int i16 = ChatFooterPanel.f179466e;
        smileyPanelC.setEntranceScene(0);
        smileyPanelC.setSearchSource(4);
        smileyPanelC.c();
        smileyPanelC.d(true);
        smileyPanelC.e(false, false);
        smileyPanelC.setVisibility(4);
        smileyPanelC.setShowSend(true);
        smileyPanelC.i();
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.U().p()).booleanValue()) {
            smileyPanelC.setOnTextOperationListener(new e7(finderBulletUIC));
        }
        return smileyPanelC;
    }
}
