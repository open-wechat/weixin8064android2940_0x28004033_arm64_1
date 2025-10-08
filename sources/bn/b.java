package bn;

import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.r;
import c75.s0;
import java.util.List;
import kotlin.jvm.internal.o;
import t75.k;
import t75.l;
import yw0.n;

/* loaded from: classes7.dex */
public final class b extends r {

    /* renamed from: e, reason: collision with root package name */
    public n f17100e;

    @Override // c75.r
    public View c(RecyclerView recyclerView) {
        o.g(recyclerView, "recyclerView");
        if (this.f17100e == null) {
            ((l) ((k) n0.c(k.class))).Ca();
            in.o oVar = new in.o();
            oVar.f271185b = null;
            this.f17100e = oVar;
        }
        n nVar = this.f17100e;
        if (nVar == null) {
            return null;
        }
        Context context = recyclerView.getContext();
        o.f(context, "getContext(...)");
        return ((in.o) nVar).a(context);
    }

    @Override // c75.r
    public s0 d(RecyclerView recyclerView, View convertView) {
        o.g(recyclerView, "recyclerView");
        o.g(convertView, "convertView");
        return new a(convertView, this.f17100e);
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        n nVar;
        c item = (c) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        if ((holder instanceof a) && (nVar = ((a) holder).f17099o) != null) {
            nVar.b(null);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
