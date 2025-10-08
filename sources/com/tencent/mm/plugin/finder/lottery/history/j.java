package com.tencent.mm.plugin.finder.lottery.history;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import qp4.m1;
import sf2.w2;
import wq4.x05;
import wq4.yy3;

/* loaded from: classes.dex */
public final class j extends r {
    @Override // c75.r
    public int e() {
        return R.layout.atr;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        w2 item = (w2) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        yy3 yy3Var = item.f355646d;
        LinkedList list2 = yy3Var.getList(1);
        kotlin.jvm.internal.o.f(list2, "getRecord_list(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = list2.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((x05) next).getInteger(0) == 2) {
                arrayList.add(next);
            }
        }
        int size = arrayList.size();
        LinkedList list3 = yy3Var.getList(1);
        kotlin.jvm.internal.o.f(list3, "getRecord_list(...)");
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : list3) {
            if (((x05) obj).getInteger(0) == 1) {
                arrayList2.add(obj);
            }
        }
        int size2 = arrayList2.size();
        Context context = holder.f20431e;
        if (size > 0 || size2 > 0) {
            StringBuilder sb6 = new StringBuilder();
            if (size > 0) {
                sb6.append(context.getString(R.string.nkb, Integer.valueOf(size)));
            }
            if (sb6.length() > 0) {
                sb6.append(",");
            }
            if (size2 > 0) {
                sb6.append(context.getString(R.string.nk9, Integer.valueOf(size2)));
            }
            ((TextView) holder.n(R.id.ir6)).setText(context.getString(R.string.nk_, sb6.toString()));
        } else {
            ((TextView) holder.n(R.id.ir6)).setText("");
        }
        ((TextView) holder.n(R.id.irm)).setText(context.getString(R.string.dqq, m1.g(context.getString(R.string.dqs), yy3Var.getInteger(2) * 1000)));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
