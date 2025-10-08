package bi2;

import android.view.View;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import c75.s0;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import md2.j4;
import md2.k4;
import ph5.n0;
import sf2.j5;
import wq4.al2;

/* loaded from: classes3.dex */
public final class l implements c75.y {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f16323d;

    public l(x xVar) {
        this.f16323d = xVar;
    }

    @Override // c75.y
    public boolean e(c2 adapter, View view, int i16, h3 h3Var) {
        s0 holder = (s0) h3Var;
        kotlin.jvm.internal.o.g(adapter, "adapter");
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(holder, "holder");
        int iX = ((WxRecyclerAdapter) adapter).X();
        if (i16 < iX) {
            return true;
        }
        int i17 = i16 - iX;
        x xVar = this.f16323d;
        j5 j5Var = (j5) n0.Y(xVar.f16367q, i17);
        if (!(j5Var instanceof BaseFinderFeed)) {
            return true;
        }
        BaseFinderFeed baseFinderFeed = (BaseFinderFeed) j5Var;
        if (!j4.f304079a.C(baseFinderFeed)) {
            return true;
        }
        k4 k4Var = k4.f304092a;
        MMActivity mMActivity = xVar.f16351a;
        al2 al2Var = xVar.f16366p;
        if (al2Var == null) {
            kotlin.jvm.internal.o.o("contextObj");
            throw null;
        }
        i1 i1VarE1 = k4Var.e1(mMActivity, baseFinderFeed, 1005, al2Var, new k(xVar, i17, j5Var, adapter, i16));
        if (i1VarE1 == null) {
            return true;
        }
        i1VarE1.u();
        return true;
    }
}
