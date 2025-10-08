package com.tencent.mm.plugin.announcement;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.dialog.t1;
import r53.r3;
import tw4.e1;

/* loaded from: classes7.dex */
public class z implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70379a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ RoomCardUI f70380b;

    public z(RoomCardUI roomCardUI, int i16) {
        this.f70380b = roomCardUI;
        this.f70379a = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        RoomCardUI roomCardUI = this.f70380b;
        roomCardUI.f70329p = e1.P(roomCardUI.getContext(), roomCardUI.getString(R.string.f46545yv), roomCardUI.getString(R.string.i67), true, false, null);
        if (roomCardUI.O6()) {
            roomCardUI.f70337x = false;
            roomCardUI.Q6(roomCardUI.f70330q.getText().toString());
            r3 r3Var = (r3) n0.c(r3.class);
            String str2 = roomCardUI.f70321e;
            int i16 = this.f70379a;
            ((hm.h0) r3Var).da(str2, 1, i16, 2);
            RoomCardUI.K6(roomCardUI, i16 != 6 ? 8 : 6);
        }
    }
}
