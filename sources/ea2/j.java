package ea2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import d05.u;
import java.util.List;
import oe2.m1;
import oe2.p3;
import oe2.r4;
import oe2.z3;
import pp2.f5;

/* loaded from: classes3.dex */
public final class j extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dez;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        ga2.g item = (ga2.g) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        m1 m1Var = new m1((ij0.e) ((oh5.n) ((p3) ((r4) u.f207372a.e(f5.class).c(r4.class))).H).getValue());
        z52.h hVar = item.f236965d;
        gj0.c cVarA = m1Var.a(new z3(hVar.field_thumbnailFileUrl, f40.f119622f));
        View viewFindViewById = holder.itemView.findViewById(R.id.q6q);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        ((gj0.b) cVarA).c((ImageView) viewFindViewById);
        ((TextView) holder.itemView.findViewById(R.id.grl)).setText(hVar.field_name);
        ((TextView) holder.itemView.findViewById(R.id.q6z)).setText(String.valueOf((int) hVar.field_price));
    }
}
