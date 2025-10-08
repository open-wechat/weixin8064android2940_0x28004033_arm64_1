package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.hk1;
import wq4.xx2;
import wq4.yx2;

/* loaded from: classes3.dex */
public final class u20 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x20 f113260d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u20(x20 x20Var) {
        super(0);
        this.f113260d = x20Var;
    }

    @Override // di5.a
    public Object invoke() {
        LinkedList list;
        x20 x20Var = this.f113260d;
        hk1 hk1Var = x20Var.f113609r;
        if (hk1Var != null) {
            yx2 yx2Var = (yx2) hk1Var.getCustom(0);
            if (yx2Var != null && (list = yx2Var.getList(0)) != null) {
                ArrayList arrayList = new ArrayList(ph5.d0.q(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new qd2.p(1, (xx2) it.next(), x20Var.f113611t, null, null, null, 56, null));
                }
                StringBuilder sb6 = new StringBuilder("size: ");
                sb6.append(arrayList.size());
                sb6.append(" teamInfo is null : ");
                sb6.append(x20Var.f113610s == null);
                com.tencent.mm.sdk.platformtools.m2.j(x20Var.f113595d, sb6.toString(), null);
                boolean z16 = !arrayList.isEmpty();
                WxRecyclerAdapter wxRecyclerAdapter = x20Var.f113607p;
                ArrayList arrayList2 = x20Var.f113608q;
                if (z16) {
                    int size = arrayList2.size();
                    arrayList2.addAll(arrayList);
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyItemRangeInserted(size, arrayList.size());
                    }
                }
                if (((zd2.v0) x20Var.f113594c.P0(zd2.v0.class)).Q && !x20Var.f113605n) {
                    hk1 hk1Var2 = x20Var.f113609r;
                    arrayList2.add(new qd2.p(0, null, null, null, null, hk1Var2 != null ? hk1Var2.getString(3) : null, 30, null));
                    if (wxRecyclerAdapter != null) {
                        wxRecyclerAdapter.notifyItemInserted(arrayList2.size());
                    }
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
