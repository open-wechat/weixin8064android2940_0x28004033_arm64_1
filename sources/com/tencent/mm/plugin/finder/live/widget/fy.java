package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import java.util.LinkedList;
import wq4.ry1;

/* loaded from: classes.dex */
public final class fy implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ qy f111841d;

    public fy(qy qyVar) {
        this.f111841d = qyVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ry1 ry1Var;
        int itemId = menuItem.getItemId();
        qy qyVar = this.f111841d;
        if (itemId == qyVar.V) {
            y62.da daVar = y62.ta.f431769x;
            daVar.a(qyVar.H.getLiveRoomData(), 2, 4, (24 & 8) != 0 ? null : null, (24 & 16) != 0 ? null : null);
            LinkedList linkedList = qyVar.S;
            if (linkedList != null && (ry1Var = (ry1) ph5.n0.Y(linkedList, qyVar.R().f237763e)) != null) {
                daVar.c(qyVar.H.getLiveRoomData(), yc2.q1.I2, ry1Var.getString(0));
            }
            y62.ta taVar = (y62.ta) qyVar.H.controller(y62.ta.class);
            if (taVar != null) {
                y62.ta.S3(taVar, null, 1, null);
            }
            d0.h(qyVar, false, 1, null);
        }
    }
}
