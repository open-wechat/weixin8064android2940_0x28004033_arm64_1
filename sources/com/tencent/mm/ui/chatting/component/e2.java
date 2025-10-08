package com.tencent.mm.ui.chatting.component;

import android.app.ProgressDialog;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.DelChatroomMemberUI;
import java.util.LinkedList;

/* loaded from: classes7.dex */
public class e2 implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187295d;

    /* renamed from: e */
    public final /* synthetic */ LinkedList f187296e;

    /* renamed from: f */
    public final /* synthetic */ LinkedList f187297f;

    /* renamed from: g */
    public final /* synthetic */ int f187298g;

    /* renamed from: h */
    public final /* synthetic */ int f187299h;

    /* renamed from: i */
    public final /* synthetic */ g2 f187300i;

    public e2(g2 g2Var, com.tencent.mm.storage.i8 i8Var, LinkedList linkedList, LinkedList linkedList2, int i16, int i17) {
        this.f187300i = g2Var;
        this.f187295d = i8Var;
        this.f187296e = linkedList;
        this.f187297f = linkedList2;
        this.f187298g = i16;
        this.f187299h = i17;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        g2 g2Var = this.f187300i;
        if (itemId == 0) {
            g2Var.f187414p = 3;
            this.f187300i.k0(this.f187295d, this.f187296e, this.f187297f, this.f187298g, this.f187299h, true);
        } else {
            if (itemId != 1) {
                return;
            }
            s80.f fVarM6 = DelChatroomMemberUI.M6(g2Var.f186947d.v(), this.f187295d, 1, null, new d2(this));
            ProgressDialog progressDialog = g2Var.f187408g;
            if (progressDialog == null) {
                g2Var.f187408g = tw4.e1.P(g2Var.f186947d.g(), g2Var.f186947d.g().getString(R.string.yv), g2Var.f186947d.g().getString(R.string.igr), true, true, new b1(g2Var, fVarM6));
            } else {
                progressDialog.show();
            }
        }
    }
}
