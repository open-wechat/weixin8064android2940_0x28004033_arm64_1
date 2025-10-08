package com.tencent.mm.plugin.textstatus.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class w4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusDetailActivity f164417d;

    public w4(TextStatusDetailActivity textStatusDetailActivity) {
        this.f164417d = textStatusDetailActivity;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        TextStatusDetailActivity textStatusDetailActivity = this.f164417d;
        AppCompatActivity context = textStatusDetailActivity.getContext();
        LayoutInflater.from(context);
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) context, 1, false);
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        s4 s4Var = new s4(textStatusDetailActivity);
        t4 t4Var = new t4(textStatusDetailActivity, textStatusDetailActivity.L6().field_StatusID);
        Iterator it5 = arrayList.iterator();
        while (it5.hasNext()) {
            tw4.h4 h4Var = (tw4.h4) ((MenuItem) it5.next());
            h4Var.f367668x = null;
            h4Var.f367669y = null;
        }
        arrayList.clear();
        tw4.g4 g4Var = new tw4.g4(context);
        s4Var.onCreateMMMenu(g4Var);
        if (g4Var.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
        } else {
            i1Var.f198461i = s4Var;
            i1Var.f198469q = t4Var;
            i1Var.f198453d = null;
            i1Var.E = null;
            i1Var.u();
        }
        return true;
    }
}
