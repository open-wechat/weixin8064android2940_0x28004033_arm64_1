package rg2;

import android.view.View;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import md2.j4;
import md2.k4;
import sf2.j5;

/* loaded from: classes2.dex */
public final class q0 implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345787d;

    public q0(z1 z1Var) {
        this.f345787d = z1Var;
    }

    @Override // c75.y
    public boolean e(androidx.recyclerview.widget.c2 adapter, View view, int i16, h3 h3Var) {
        com.tencent.mm.ui.widget.dialog.i1 i1VarE1;
        c75.s0 holder = (c75.s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return true;
        }
        int i17 = i16 - iX;
        z1 z1Var = this.f345787d;
        j5 j5Var = (j5) ph5.n0.Y(z1Var.f345887m, i17);
        if (!(j5Var instanceof BaseFinderFeed)) {
            return true;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        if (!j4.f304079a.C(baseFinderFeed) || (i1VarE1 = k4.f304092a.e1(z1Var.f345863a, baseFinderFeed, 1005, z1Var.f345869d, new p0(z1Var, i17, j5Var, adapter, i16))) == null) {
            return true;
        }
        i1VarE1.u();
        return true;
    }
}
