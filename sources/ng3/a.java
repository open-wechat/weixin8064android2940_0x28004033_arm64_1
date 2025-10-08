package ng3;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import wq4.d95;

/* loaded from: classes8.dex */
public final class a extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f44785a12;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        hg3.a item = (hg3.a) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        vu0.a aVarB = vu0.a.b();
        d95 d95Var = item.f261464d;
        aVarB.g(d95Var.f397238d.f415801f, (ImageView) holder.n(R.id.ak7));
        ((TextView) holder.n(R.id.ak9)).setText(d95Var.f397238d.f415799d);
        ((TextView) holder.n(R.id.ak8)).setText(d95Var.f397239e);
        ImageView imageView = (ImageView) holder.n(R.id.ak_);
        int i18 = d95Var.f397238d.f415802g;
        if (i18 == 1) {
            imageView.setImageResource(R.drawable.c6r);
        } else if (i18 != 2) {
            imageView.setVisibility(8);
        } else {
            imageView.setImageResource(R.drawable.c6t);
        }
        lf0.g gVarA = item.a();
        gVarA.o("EventType", 5);
        gVarA.o("Pos", i16);
        sl3.r rVar = sl3.r.f357268a;
        String string = gVarA.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        rVar.a(0, string, new hg3.d(item), new hg3.e(item));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
    }
}
