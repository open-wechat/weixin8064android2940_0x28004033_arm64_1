package com.tencent.mm.plugin.finder.lottery.history;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.h3;
import bv4.n0;
import c75.s0;
import com.tencent.mm.plugin.finder.presenter.contract.BaseFinderLotteryContract;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import dz0.d2;
import dz0.pa;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import pp2.k9;
import s65.m0;
import sf2.y2;

/* loaded from: classes.dex */
public final class m extends m0 {

    /* renamed from: a, reason: collision with root package name */
    public final HashSet f113931a = new HashSet();

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n f113932b;

    public m(n nVar) {
        this.f113932b = nVar;
    }

    @Override // s65.m0
    public boolean d() {
        return true;
    }

    @Override // s65.m0
    public void e(View parent, List exposedHolders) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(exposedHolders, "exposedHolders");
        Iterator it = exposedHolders.iterator();
        while (it.hasNext()) {
            h3 h3Var = (h3) it.next();
            if (h3Var instanceof s0) {
                Object obj = ((s0) h3Var).f20435i;
                if (obj instanceof y2) {
                    HashSet hashSet = this.f113931a;
                    y2 y2Var = (y2) obj;
                    if (!hashSet.contains(Long.valueOf(y2Var.hashCode()))) {
                        fk2.p pVar = fk2.p.f230534a;
                        fk2.k kVar = fk2.p.f230540g;
                        Context context = parent.getContext();
                        kotlin.jvm.internal.o.f(context, "getContext(...)");
                        String strE = np2.c.e(context);
                        String string = y2Var.f355685d.getString(0);
                        if (string == null) {
                            string = "";
                        }
                        kVar.c(strE, string, "");
                        pa paVar = (pa) n0.c(pa.class);
                        BaseFinderLotteryContract.ViewCallback viewCallback = this.f113932b.f115639f;
                        kotlin.jvm.internal.o.d(viewCallback);
                        k9 k9VarWc = ((d2) paVar).Wc(viewCallback.f115642d);
                        fk2.k.b(kVar, k9VarWc != null ? ((jz) k9VarWc).J3() : null, 4L, null, 4, null);
                        hashSet.add(Long.valueOf(y2Var.hashCode()));
                    }
                }
            }
        }
    }
}
