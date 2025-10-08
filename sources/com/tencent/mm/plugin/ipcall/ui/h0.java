package com.tencent.mm.plugin.ipcall.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class h0 implements AdapterView.OnItemLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m0 f134367d;

    public h0(m0 m0Var) {
        this.f134367d = m0Var;
    }

    @Override // android.widget.AdapterView.OnItemLongClickListener
    public boolean onItemLongClick(AdapterView adapterView, View view, int i16, long j16) {
        m0 m0Var = this.f134367d;
        j3 j3Var = m0Var.f134455b;
        if (j3Var.f134405q == null) {
            j3Var.t();
        }
        ListView listView = (ListView) adapterView;
        bz2.l lVar = (bz2.l) m0Var.f134455b.f134405q.get(i16 - listView.getHeaderViewsCount());
        int headerViewsCount = i16 - listView.getHeaderViewsCount();
        if (lVar != null) {
            IPCallAddressUI iPCallAddressUI = m0Var.f134457d;
            LayoutInflater.from(iPCallAddressUI);
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) iPCallAddressUI, 1, false);
            ArrayList arrayList = new ArrayList();
            new ArrayList();
            k0 k0Var = new k0(m0Var);
            l0 l0Var = new l0(m0Var, lVar, headerViewsCount);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                tw4.h4 h4Var = (tw4.h4) ((MenuItem) it.next());
                h4Var.f367668x = null;
                h4Var.f367669y = null;
            }
            arrayList.clear();
            ArrayList arrayList2 = new ArrayList();
            tw4.h4 h4Var2 = new tw4.h4(iPCallAddressUI, 0, 0);
            h4Var2.f367663s = R.string.f46338t0;
            arrayList2.add(h4Var2);
            if (arrayList2.size() == 0) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMSubMenuHelper", "show, menu empty", null);
            } else {
                i1Var.f198461i = k0Var;
                i1Var.f198469q = l0Var;
                i1Var.f198453d = null;
                i1Var.E = null;
                i1Var.u();
            }
        }
        return true;
    }
}
