package hh2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import md2.j4;
import md2.k4;
import ph5.n0;
import sf2.j5;

/* loaded from: classes7.dex */
public final class p implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f261660d;

    public p(z zVar) {
        this.f261660d = zVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) {
        i1 i1VarE1;
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return true;
        }
        int i17 = i16 - iX;
        z zVar = this.f261660d;
        j5 j5Var = (j5) n0.Y(zVar.f261706p, i17);
        if (!(j5Var instanceof BaseFinderFeed)) {
            return true;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        if (!j4.f304079a.C(baseFinderFeed) || (i1VarE1 = k4.f304092a.e1(zVar.f261691a, baseFinderFeed, 1005, zVar.f261704n, new o(zVar, i17, j5Var, adapter, i16))) == null) {
            return true;
        }
        i1VarE1.u();
        return true;
    }
}
