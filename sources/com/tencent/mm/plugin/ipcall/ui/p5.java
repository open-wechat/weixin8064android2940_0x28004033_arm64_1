package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public class p5 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextView f134507d;

    /* renamed from: e */
    public final /* synthetic */ IPCallUserProfileUI f134508e;

    public p5(IPCallUserProfileUI iPCallUserProfileUI, TextView textView) {
        this.f134508e = iPCallUserProfileUI;
        this.f134507d = textView;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = IPCallUserProfileUI.C;
        IPCallUserProfileUI iPCallUserProfileUI = this.f134508e;
        iPCallUserProfileUI.getClass();
        LayoutInflater.from(iPCallUserProfileUI);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) iPCallUserProfileUI, 1, false);
        ArrayList arrayList2 = new ArrayList();
        new ArrayList();
        q5 q5Var = new q5(iPCallUserProfileUI);
        r5 r5Var = new r5(iPCallUserProfileUI, this.f134507d);
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            tw4.h4 h4Var = (tw4.h4) ((MenuItem) it.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        arrayList2.clear();
        tw4.g4 g4Var = new tw4.g4(iPCallUserProfileUI);
        q5Var.onCreateMMMenu(g4Var);
        if (g4Var.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = q5Var;
            i1Var.f198469q = r5Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/ipcall/ui/IPCallUserProfileUI$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
