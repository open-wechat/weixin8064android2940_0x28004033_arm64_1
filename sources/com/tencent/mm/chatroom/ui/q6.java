package com.tencent.mm.chatroom.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class q6 implements tw4.c1 {

    /* renamed from: a */
    public final /* synthetic */ RoomInfoDetailUI f61484a;

    public q6(RoomInfoDetailUI roomInfoDetailUI) {
        this.f61484a = roomInfoDetailUI;
    }

    @Override // tw4.c1
    public void l(int i16) throws Throwable {
        String strAa;
        if (i16 != 0) {
            return;
        }
        RoomInfoDetailUI roomInfoDetailUI = this.f61484a;
        roomInfoDetailUI.f60916r = false;
        String string = roomInfoDetailUI.getString(R.string.yv);
        RoomInfoDetailUI roomInfoDetailUI2 = this.f61484a;
        com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(roomInfoDetailUI, string, roomInfoDetailUI2.getString(R.string.zq), true, true, new n6(this));
        if (roomInfoDetailUI2.f60916r) {
            strAa = null;
        } else {
            strAa = ((nb0.o) ((ob0.n) bv4.n0.c(ob0.n.class))).aa(roomInfoDetailUI2.f60910i.h1());
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(strAa)) {
            RoomInfoDetailUI.M6(roomInfoDetailUI2, r3VarP);
            return;
        }
        r3VarP.dismiss();
        RoomInfoDetailUI roomInfoDetailUI3 = this.f61484a;
        tw4.e1.K(roomInfoDetailUI3, false, roomInfoDetailUI3.getString(R.string.kk_, strAa), null, roomInfoDetailUI2.getString(R.string.fs8), roomInfoDetailUI2.getString(R.string.b96), new o6(this), new p6(this, r3VarP), -1, R.color.ch);
    }
}
