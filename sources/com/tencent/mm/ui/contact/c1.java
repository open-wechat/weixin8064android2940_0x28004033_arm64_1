package com.tencent.mm.ui.contact;

import android.content.res.Resources;
import android.view.View;
import android.widget.AdapterView;

/* loaded from: classes7.dex */
public class c1 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ ChatroomContactUI f193699d;

    public c1(ChatroomContactUI chatroomContactUI) {
        this.f193699d = chatroomContactUI;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) throws Resources.NotFoundException {
        ChatroomContactUI chatroomContactUI = this.f193699d;
        if (i16 < chatroomContactUI.f193409e.getHeaderViewsCount()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomContactUI", "on item long click, but match header view", null);
            return true;
        }
        w45.u uVar = chatroomContactUI.f193416o;
        if (uVar != null && uVar.f388960x) {
            return true;
        }
        com.tencent.mm.storage.d3 d3Var = (com.tencent.mm.storage.d3) chatroomContactUI.f193415n.getItem(i16 - chatroomContactUI.f193409e.getHeaderViewsCount());
        if (d3Var == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ChatroomContactUI", "null == ct position=%s", Integer.valueOf(i16));
            return false;
        }
        String strH1 = d3Var.h1();
        if (!com.tencent.mm.storage.d3.b4(strH1) && !com.tencent.mm.storage.d3.U3(strH1)) {
            ChatroomContactUI chatroomContactUI2 = this.f193699d;
            chatroomContactUI2.f193418q = strH1;
            chatroomContactUI2.f193417p.g(view, i16, j16, chatroomContactUI2, chatroomContactUI2.f193421t, chatroomContactUI2.f193419r, chatroomContactUI2.f193420s);
        }
        return true;
    }
}
