package com.tencent.mm.plugin.choosemsgfile.logic.ui;

import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.choosemsgfile.ui.f0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes13.dex */
public class h implements v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l f90155a;

    public h(l lVar) {
        this.f90155a = lVar;
    }

    @Override // com.tencent.mm.plugin.choosemsgfile.logic.ui.v
    public void a(boolean z16, fo1.a aVar, h3 h3Var) {
        if (aVar == null) {
            m2.e("MicroMsg.ChooseMsgFileListUIController", "[onCheck] item is null, err", null);
            return;
        }
        m2.j("MicroMsg.ChooseMsgFileListUIController", "[onCheck] isChecked :%b", Boolean.valueOf(z16));
        l lVar = this.f90155a;
        if (z16) {
            synchronized (aVar) {
                aVar.f232277e = 1;
            }
            go1.b bVarA = l.a(lVar);
            long jF = aVar.f();
            synchronized (bVarA) {
                Set set = bVarA.f254803d;
                if (set != null) {
                    ((HashSet) set).add(Long.valueOf(jF));
                }
            }
            f fVar = new f(this, aVar, h3Var);
            f0 f0Var = lVar.f90147b;
            eo1.b.a(aVar, fVar, f0Var.getContext() instanceof c65.b ? (c65.b) f0Var.getContext() : null);
        } else {
            synchronized (aVar) {
                aVar.f232277e = 0;
            }
            l.a(lVar).f(aVar.f());
            lVar.f90147b.X5().e(aVar.f());
            if (lVar.f90147b.X5().c()) {
                x3.h(new g(this));
            }
            lVar.f90147b.m2();
        }
        if (h3Var == null) {
            return;
        }
        aVar.l(h3Var);
    }
}
