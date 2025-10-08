package com.tencent.mm.plugin.finder.feed.ui;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Iterator;
import java.util.List;
import wq4.al2;

/* loaded from: classes2.dex */
public final class o6 extends s65.m0 {

    /* renamed from: a */
    public final /* synthetic */ y6 f104584a;

    public o6(y6 y6Var) {
        this.f104584a = y6Var;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        sf2.j5 j5Var;
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            androidx.recyclerview.widget.h3 h3Var = (androidx.recyclerview.widget.h3) it.next();
            y6 y6Var = this.f104584a;
            RecyclerView recyclerView = y6Var.getRecyclerView();
            int iT0 = recyclerView != null ? recyclerView.t0(h3Var.itemView) : 0;
            c75.s0 s0Var = h3Var instanceof c75.s0 ? (c75.s0) h3Var : null;
            long itemId = (s0Var == null || (j5Var = (sf2.j5) s0Var.f20435i) == null) ? 0L : j5Var.getItemId();
            j6 j6Var = y6Var.f104913e;
            MMFragmentActivity activity = j6Var.f104429d;
            kotlin.jvm.internal.o.g(activity, "activity");
            jz jzVar = (jz) d05.z.f207384a.a(activity).e(jz.class);
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            int i16 = j6Var.f104431f == 2 ? 1 : 2;
            String str = (String) ph5.n0.X(j6Var.f104439q);
            if (str == null) {
                str = "";
            }
            String str2 = str;
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3.Sa((fk2.f3) mVarC, al2VarJ3, j6Var.f104438p, 2, i16, str2, j6Var.f104437o, 0, itemId, iT0, 64, null);
        }
    }
}
