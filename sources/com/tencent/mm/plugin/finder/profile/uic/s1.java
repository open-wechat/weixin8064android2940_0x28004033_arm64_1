package com.tencent.mm.plugin.finder.profile.uic;

import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes2.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ x1 f117307d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(x1 x1Var) {
        super(0);
        this.f117307d = x1Var;
    }

    @Override // di5.a
    public Object invoke() {
        x1 x1Var = this.f117307d;
        Iterator it = x1Var.B3().iterator();
        int i16 = 0;
        while (true) {
            if (!it.hasNext()) {
                i16 = -1;
                break;
            }
            if (((sf2.j5) it.next()) instanceof sf2.e5) {
                break;
            }
            i16++;
        }
        ArrayList arrayListB3 = x1Var.B3();
        ArrayList arrayList = new ArrayList();
        for (Object obj : arrayListB3) {
            if (obj instanceof sf2.e5) {
                arrayList.add(obj);
            }
        }
        int size = arrayList.size();
        androidx.recyclerview.widget.c2 adapter = x1Var.getRecyclerView().getAdapter();
        if (adapter != null) {
            adapter.notifyItemRangeChanged(i16, size, new oh5.l(0, null));
        }
        return oh5.f0.f319900a;
    }
}
