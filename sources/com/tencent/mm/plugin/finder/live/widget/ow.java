package com.tencent.mm.plugin.finder.live.widget;

import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.k91;

/* loaded from: classes.dex */
public final class ow implements com.tencent.mm.ui.rc {

    /* renamed from: a */
    public final /* synthetic */ List f112761a;

    /* renamed from: b */
    public final /* synthetic */ yw f112762b;

    public ow(List list, yw ywVar) {
        this.f112761a = list;
        this.f112762b = ywVar;
    }

    @Override // com.tencent.mm.ui.rc
    public final void a(int i16, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSwitchRoleDialog", "Add role resultCode " + i16 + " data " + intent, null);
        if (i16 == -1) {
            k91 k91Var = new k91();
            String str = "";
            if (intent == null || (stringExtra = intent.getStringExtra("KEY_ALIAS_VISITOR_NICKNAME")) == null) {
                stringExtra = "";
            }
            k91Var.set(0, stringExtra);
            if (intent == null || (stringExtra2 = intent.getStringExtra("KEY_ALIAS_VISITOR_AVATAR")) == null) {
                stringExtra2 = "";
            }
            k91Var.set(1, stringExtra2);
            if (intent != null && (stringExtra3 = intent.getStringExtra("KEY_ALIAS_VISITOR_USERNAME")) != null) {
                str = stringExtra3;
            }
            k91Var.set(3, str);
            k91Var.set(2, 2);
            List list = this.f112761a;
            if (list.size() > 0) {
                list.add(1, k91Var);
            } else {
                list.add(k91Var);
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(new qd2.e((k91) it.next()));
            }
            arrayList.addAll(arrayList2);
            RecyclerView recyclerView = this.f112762b.f113734m;
            if (recyclerView == null) {
                kotlin.jvm.internal.o.o("roleListView");
                throw null;
            }
            androidx.recyclerview.widget.c2 adapter = recyclerView.getAdapter();
            WxRecyclerAdapter wxRecyclerAdapter = adapter instanceof WxRecyclerAdapter ? (WxRecyclerAdapter) adapter : null;
            if (wxRecyclerAdapter != null) {
                wxRecyclerAdapter.A0(arrayList);
                wxRecyclerAdapter.notifyDataSetChanged();
            }
            LinkedList linkedList = new LinkedList(list);
            zd2.v0 v0Var = (zd2.v0) qb2.nc.f334681a.i(zd2.v0.class);
            if (v0Var != null) {
                v0Var.K3 = linkedList;
            }
            md2.k4.f304092a.T2(linkedList);
        }
    }
}
