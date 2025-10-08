package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class m4 implements androidx.lifecycle.k0 {

    /* renamed from: d */
    public final /* synthetic */ r4 f112476d;

    public m4(r4 r4Var) {
        this.f112476d = r4Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        WxRecyclerAdapter wxRecyclerAdapter;
        String str = (String) obj;
        r4 r4Var = this.f112476d;
        Iterator it = r4Var.f112996i.iterator();
        int i16 = 0;
        while (it.hasNext()) {
            Object next = it.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            if (((qd2.p) next).f335611d == 2 && (wxRecyclerAdapter = r4Var.f112995h) != null) {
                wxRecyclerAdapter.notifyItemChanged(i16, str);
            }
            i16 = i17;
        }
    }
}
