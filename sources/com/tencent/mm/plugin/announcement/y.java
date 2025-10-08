package com.tencent.mm.plugin.announcement;

import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes7.dex */
public class y implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70377a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RoomCardUI f70378b;

    public y(RoomCardUI roomCardUI, int i16) {
        this.f70378b = roomCardUI;
        this.f70377a = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        int i16 = RoomCardUI.f70320y;
        RoomCardUI roomCardUI = this.f70378b;
        roomCardUI.L6();
        RoomCardUI.K6(roomCardUI, this.f70377a == 5 ? 9 : 7);
    }
}
