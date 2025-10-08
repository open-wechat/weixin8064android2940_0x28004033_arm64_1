package com.tencent.mm.ui.tools;

import android.app.Dialog;
import android.content.Context;
import android.view.ContextMenu;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AbsListView;
import android.widget.AdapterView;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.MMWebView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class m5 implements AdapterView.OnItemClickListener {

    /* renamed from: d */
    public final Context f197253d;

    /* renamed from: e */
    public final com.tencent.mm.ui.widget.dialog.i1 f197254e;

    /* renamed from: f */
    public tw4.o4 f197255f;

    /* renamed from: g */
    public tw4.t4 f197256g;

    /* renamed from: h */
    public com.tencent.mm.ui.widget.dialog.y0 f197257h;

    /* renamed from: i */
    public tw4.g4 f197258i;

    /* renamed from: m */
    public final tw4.g4 f197259m;

    /* renamed from: n */
    public tw4.l4 f197260n;

    public m5(Context context) {
        this.f197253d = context;
        LayoutInflater.from(context);
        this.f197254e = new com.tencent.mm.ui.widget.dialog.i1(context, 1, false);
        this.f197258i = new tw4.g4(context);
        this.f197259m = new tw4.g4(context);
    }

    public void a(View view, View.OnCreateContextMenuListener onCreateContextMenuListener, tw4.t4 t4Var, com.tencent.mm.ui.widget.dialog.y0 y0Var) {
        Context context = this.f197253d;
        if ((context instanceof MMFragmentActivity) && ((MMFragmentActivity) context).isSwiping()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "is swiping, PASS openContextMenu", null);
            return;
        }
        this.f197257h = y0Var;
        this.f197256g = t4Var;
        tw4.g4 g4Var = this.f197259m;
        g4Var.clear();
        onCreateContextMenuListener.onCreateContextMenu(g4Var, view, null);
        this.f197255f = new l5(this);
        this.f197254e.M1 = true;
        d();
    }

    public void b(View view, int i16, long j16, View.OnCreateContextMenuListener onCreateContextMenuListener, tw4.t4 t4Var) {
        Context context = this.f197253d;
        if ((context instanceof MMFragmentActivity) && ((MMFragmentActivity) context).isSwiping()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "is swiping, PASS openContextMenuForAdapterView", null);
            return;
        }
        this.f197256g = t4Var;
        tw4.g4 g4Var = this.f197259m;
        g4Var.clear();
        ContextMenu.ContextMenuInfo adapterContextMenuInfo = new AdapterView.AdapterContextMenuInfo(view, i16, j16);
        onCreateContextMenuListener.onCreateContextMenu(g4Var, view, adapterContextMenuInfo);
        Iterator it = ((ArrayList) g4Var.f367632d).iterator();
        while (it.hasNext()) {
            ((tw4.h4) ((MenuItem) it.next())).f367668x = adapterContextMenuInfo;
        }
        this.f197255f = new k5(this);
        this.f197254e.M1 = true;
        d();
    }

    public void c(View view, View.OnCreateContextMenuListener onCreateContextMenuListener, tw4.t4 t4Var) {
        this.f197256g = t4Var;
        if (view instanceof AbsListView) {
            ((AbsListView) view).setOnItemLongClickListener(new f5(this, onCreateContextMenuListener));
        } else if (view instanceof MMWebView) {
            view.setOnLongClickListener(new h5(this, onCreateContextMenuListener));
        } else {
            view.setOnLongClickListener(new j5(this, onCreateContextMenuListener));
        }
    }

    public Dialog d() {
        if (this.f197255f != null) {
            this.f197258i.clear();
            tw4.g4 g4Var = new tw4.g4(this.f197253d);
            this.f197258i = g4Var;
            this.f197255f.onCreateMMMenu(g4Var);
        }
        if (this.f197258i.z()) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            return null;
        }
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f197254e;
        i1Var.f198461i = this.f197255f;
        i1Var.f198469q = this.f197256g;
        i1Var.f198453d = this.f197257h;
        i1Var.E = this.f197260n;
        i1Var.u();
        return null;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i16, long j16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(adapterView);
        arrayList.add(view);
        arrayList.add(Integer.valueOf(i16));
        arrayList.add(Long.valueOf(j16));
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/tools/MMListMenuHelper", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", this, array);
        tw4.h4 h4Var = (tw4.h4) ((ArrayList) this.f197258i.f367632d).get(i16);
        boolean zC = h4Var.c();
        com.tencent.mm.ui.widget.dialog.i1 i1Var = this.f197254e;
        if (zC) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSubMenuHelper", "onItemClick menu item has listener", null);
            if (i1Var.i()) {
                i1Var.t();
            }
            ie0.a.h(this, "com/tencent/mm/ui/tools/MMListMenuHelper", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
            return;
        }
        tw4.t4 t4Var = this.f197256g;
        if (t4Var != null) {
            t4Var.onMMMenuItemSelected(h4Var, i16);
        }
        if (i1Var.i()) {
            i1Var.t();
        }
        ie0.a.h(this, "com/tencent/mm/ui/tools/MMListMenuHelper", "android/widget/AdapterView$OnItemClickListener", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V");
    }
}
