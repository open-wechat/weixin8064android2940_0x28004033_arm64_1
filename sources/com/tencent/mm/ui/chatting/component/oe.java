package com.tencent.mm.ui.chatting.component;

import android.view.MenuItem;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class oe implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinkedList f187900d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f187901e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ pe f187902f;

    public oe(pe peVar, LinkedList linkedList, String str) {
        this.f187902f = peVar;
        this.f187900d = linkedList;
        this.f187901e = str;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        pe peVar = this.f187902f;
        if (itemId == 0) {
            ((g2) ((hx4.n) peVar.f186947d.f315255c.a(hx4.n.class))).j0(-1L, this.f187900d, 1, 0);
        } else {
            if (itemId != 1) {
                return;
            }
            com.tencent.mm.roomsdk.model.factory.a aVarC = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(peVar.f186947d.s().h1()).c(this.f187901e, peVar.f186947d.s().h1());
            aVarC.c(peVar.f186947d.g(), peVar.f186947d.q().getString(R.string.f46545yv), peVar.f186947d.q().getString(R.string.i4j), true, true, new ne(this, aVarC));
        }
    }
}
