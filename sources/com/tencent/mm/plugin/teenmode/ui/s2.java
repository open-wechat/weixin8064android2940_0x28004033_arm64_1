package com.tencent.mm.plugin.teenmode.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import wq4.sq2;

/* loaded from: classes.dex */
public final class s2 implements c75.x {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f163227d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.g0 f163228e;

    public s2(ArrayList arrayList, kotlin.jvm.internal.g0 g0Var) {
        this.f163227d = arrayList;
        this.f163228e = g0Var;
    }

    @Override // c75.x
    public void y1(androidx.recyclerview.widget.c2 adapter, View view, int i16, androidx.recyclerview.widget.h3 h3Var) {
        boolean z16;
        p2 p2Var;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        p2 p2Var2 = (p2) holder.f20435i;
        boolean z17 = p2Var2.f163196e;
        boolean z18 = !z17;
        p2Var2.f163196e = z18;
        ArrayList arrayList = this.f163227d;
        kotlin.jvm.internal.g0 g0Var = this.f163228e;
        sq2 sq2Var = p2Var2.f163195d;
        if (i16 != 0) {
            if (z18) {
                g0Var.f292780d |= sq2Var.getLong(0);
                p2 p2Var3 = (p2) ph5.n0.X(arrayList);
                if (p2Var3 != null) {
                    p2Var3.f163196e = false;
                }
                adapter.notifyItemChanged(0);
            } else {
                g0Var.f292780d &= ~sq2Var.getLong(0);
                if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
                    z16 = true;
                    if (z16) {
                        p2Var.f163196e = false;
                        g0Var.f292780d = p2Var.f163195d.getLong(0);
                    }
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        if (((p2) it.next()).f163196e) {
                            z16 = false;
                            break;
                        }
                    }
                    z16 = true;
                    if (z16 && (p2Var = (p2) ph5.n0.X(arrayList)) != null) {
                        p2Var.f163196e = false;
                        g0Var.f292780d = p2Var.f163195d.getLong(0);
                    }
                }
            }
            adapter.notifyItemChanged(i16);
        } else if (z18) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : arrayList) {
                if (!kotlin.jvm.internal.o.b((p2) obj, p2Var2)) {
                    arrayList2.add(obj);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                ((p2) it5.next()).f163196e = false;
            }
            adapter.notifyDataSetChanged();
            g0Var.f292780d = sq2Var.getLong(0);
        } else {
            g0Var.f292780d = 0L;
            adapter.notifyItemChanged(0);
        }
        StringBuilder sb6 = new StringBuilder("itemClick: pos=");
        sb6.append(i16);
        sb6.append(", wording=");
        sb6.append(sq2Var.getString(1));
        sb6.append(", oldSelected=");
        sb6.append(z17);
        sb6.append(", newSelected=");
        sb6.append(p2Var2.f163196e);
        sb6.append(", tmpSelectedContentFlag=");
        long j16 = g0Var.f292780d;
        wk5.a.a(2);
        String string = Long.toString(j16, 2);
        kotlin.jvm.internal.o.f(string, "toString(...)");
        sb6.append(string);
        com.tencent.mm.sdk.platformtools.m2.j("FinderTeenModeContentManageUIC", sb6.toString(), null);
    }
}
