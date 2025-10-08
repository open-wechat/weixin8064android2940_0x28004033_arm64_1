package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.choosemsgfile.ui.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes13.dex */
public class p implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u f90171a;

    public p(u uVar) {
        this.f90171a = uVar;
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.logic.ui.v
    public void a(boolean z16, fo1.a aVar, h3 h3Var) {
        if (aVar == null) {
            m2.e("MicroMsg.ChooseMsgFileUIController", "[onCheck] item is null, err", null);
            return;
        }
        m2.j("MicroMsg.ChooseMsgFileUIController", "[onCheck] isChecked:%b", Boolean.valueOf(z16));
        u uVar = this.f90171a;
        if (z16) {
            synchronized (aVar) {
                aVar.f232277e = 1;
            }
            go1.b bVarA = u.a(uVar);
            long jF = aVar.f();
            synchronized (bVarA) {
                Set set = bVarA.f254803d;
                if (set != null) {
                    ((HashSet) set).add(Long.valueOf(jF));
                }
            }
            n nVar = new n(this, aVar, h3Var);
            f0 f0Var = uVar.f90147b;
            eo1.b.a(aVar, nVar, f0Var.getContext() instanceof c65.b ? (c65.b) f0Var.getContext() : null);
        } else {
            synchronized (aVar) {
                aVar.f232277e = 0;
            }
            u.a(uVar).f(aVar.f());
            uVar.f90147b.X5().e(aVar.f());
            if (uVar.f90147b.X5().c()) {
                x3.h(new o(this));
            }
            uVar.f90147b.m2();
        }
        if (h3Var != null && ((fo1.a) ((fo1.o) h3Var).f232304e.getTag()).equals(aVar)) {
            aVar.l(h3Var);
        }
    }
}
