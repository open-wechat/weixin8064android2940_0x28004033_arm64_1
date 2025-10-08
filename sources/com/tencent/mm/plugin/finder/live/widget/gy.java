package com.tencent.mm.plugin.finder.live.widget;

import java.util.LinkedList;
import wq4.ry1;

/* loaded from: classes.dex */
public final class gy implements com.tencent.mm.ui.widget.dialog.z0 {

    /* renamed from: a */
    public final /* synthetic */ qy f111938a;

    public gy(qy qyVar) {
        this.f111938a = qyVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.z0
    public final void onShow() {
        ry1 ry1Var;
        y62.da daVar = y62.ta.f431769x;
        qy qyVar = this.f111938a;
        daVar.a(qyVar.H.getLiveRoomData(), 1, 4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
        LinkedList linkedList = qyVar.S;
        if (linkedList == null || (ry1Var = (ry1) ph5.n0.Y(linkedList, qyVar.R().f237763e)) == null) {
            return;
        }
        daVar.d(qyVar.H.getLiveRoomData(), yc2.r1.G2, ry1Var.getString(0));
    }
}
