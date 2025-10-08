package com.tencent.mm.plugin.announcement;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.ArrayList;
import java.util.Iterator;
import tw4.g4;
import tw4.h4;

/* loaded from: classes6.dex */
public class e0 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ RoomCardUI f70349d;

    public e0(RoomCardUI roomCardUI) {
        this.f70349d = roomCardUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/announcement/RoomCardUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        RoomCardUI roomCardUI = this.f70349d;
        MMEditText mMEditText = roomCardUI.f70330q;
        roomCardUI.getClass();
        LayoutInflater.from(roomCardUI);
        i1 i1Var = new i1((Context) roomCardUI, 1, false);
        ArrayList arrayList2 = new ArrayList();
        new ArrayList();
        h0 h0Var = new h0(roomCardUI);
        i0 i0Var = new i0(roomCardUI, mMEditText);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            h4 h4Var = (h4) ((MenuItem) it.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        arrayList2.clear();
        g4 g4Var = new g4(roomCardUI);
        h0Var.onCreateMMMenu(g4Var);
        if (g4Var.z()) {
            m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = h0Var;
            i1Var.f198469q = i0Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/announcement/RoomCardUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
