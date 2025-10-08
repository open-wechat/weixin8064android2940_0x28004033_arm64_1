package com.tencent.mm.plugin.announcement;

import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes7.dex */
public class k0 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ RoomCardUI f70361a;

    public k0(RoomCardUI roomCardUI) {
        this.f70361a = roomCardUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        RoomCardUI roomCardUI = this.f70361a;
        roomCardUI.setResult(0);
        roomCardUI.finish();
        RoomCardUI.K6(roomCardUI, 11);
    }
}
