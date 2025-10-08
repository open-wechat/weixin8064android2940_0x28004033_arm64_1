package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes7.dex */
public class a4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c4 f186730d;

    public a4(c4 c4Var) {
        this.f186730d = c4Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent();
        c4 c4Var = this.f186730d;
        CopyOnWriteArraySet copyOnWriteArraySet = ((com.tencent.mm.ui.chatting.adapter.k) ((hx4.w) c4Var.f186878a.f315255c.a(hx4.w.class))).U;
        if (copyOnWriteArraySet != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(copyOnWriteArraySet);
            Collections.sort(arrayList, new z3(this));
            long[] jArr = new long[arrayList.size()];
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                jArr[i16] = ((g73.a) it.next()).f236580a;
                i16++;
            }
            intent.putExtra("k_outside_expose_proof_item_list", jArr);
            c4Var.f186878a.g().setResult(-1, intent);
        } else {
            c4Var.f186878a.g().setResult(0, intent);
        }
        intent.putExtra("k_is_group_chat", c4Var.f186878a.B());
        c4Var.f186878a.d();
        return false;
    }
}
