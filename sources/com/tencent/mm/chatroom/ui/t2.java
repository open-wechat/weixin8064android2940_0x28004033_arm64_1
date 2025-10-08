package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.storage.GroupToolItem;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hh5;

/* loaded from: classes7.dex */
public class t2 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ GroupToolsManagereUI f61535d;

    public t2(GroupToolsManagereUI groupToolsManagereUI) {
        this.f61535d = groupToolsManagereUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "menu click", null);
        GroupToolsManagereUI groupToolsManagereUI = this.f61535d;
        rm.h hVar = groupToolsManagereUI.f60835q;
        hVar.field_stickToollist = rm.h.D0(hVar.f346926t);
        groupToolsManagereUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsManagereUI", "doAlterWxApp()", null);
        LinkedList linkedList = new LinkedList();
        if (groupToolsManagereUI.f60835q.f346926t.size() > 0) {
            Iterator it = groupToolsManagereUI.f60835q.f346926t.iterator();
            while (it.hasNext()) {
                GroupToolItem groupToolItem = (GroupToolItem) it.next();
                hh5 hh5Var = new hh5();
                hh5Var.f400798d = groupToolItem.f60756d;
                hh5Var.f400799e = "";
                linkedList.add(hh5Var);
            }
        }
        km.a0 a0Var = new km.a0(groupToolsManagereUI.f60837s, linkedList);
        rg0.j1.d().g(a0Var);
        com.tencent.mm.ui.widget.dialog.r3 r3Var = groupToolsManagereUI.f60830i;
        if (r3Var == null) {
            groupToolsManagereUI.f60830i = tw4.e1.P(groupToolsManagereUI, groupToolsManagereUI.getString(R.string.yv), groupToolsManagereUI.getString(R.string.vx), true, true, new u2(groupToolsManagereUI, a0Var));
            return true;
        }
        if (r3Var.isShowing()) {
            return true;
        }
        groupToolsManagereUI.f60830i.show();
        return true;
    }
}
