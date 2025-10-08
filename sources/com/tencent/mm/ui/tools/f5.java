package com.tencent.mm.ui.tools;

import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class f5 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnCreateContextMenuListener f197117d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ m5 f197118e;

    public f5(m5 m5Var, View.OnCreateContextMenuListener onCreateContextMenuListener) {
        this.f197118e = m5Var;
        this.f197117d = onCreateContextMenuListener;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        m5 m5Var = this.f197118e;
        m5Var.f197259m.clear();
        AdapterView.AdapterContextMenuInfo adapterContextMenuInfo = new AdapterView.AdapterContextMenuInfo(view, i16, j16);
        this.f197117d.onCreateContextMenu(m5Var.f197259m, view, adapterContextMenuInfo);
        Iterator it = ((ArrayList) m5Var.f197259m.f367632d).iterator();
        while (it.hasNext()) {
            ((tw4.h4) ((MenuItem) it.next())).f367668x = adapterContextMenuInfo;
        }
        m5Var.f197255f = new e5(this);
        m5Var.f197254e.M1 = true;
        m5Var.d();
        return true;
    }
}
