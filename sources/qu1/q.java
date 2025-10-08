package qu1;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.h3;
import c75.n0;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public final class q extends n0 {

    /* renamed from: s */
    public final y f340217s;

    /* renamed from: t */
    public final LinkedList f340218t;

    public q(y clickListener) {
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
        this.f340217s = clickListener;
        this.f340218t = new LinkedList();
        this.f20418q = true;
    }

    @Override // c75.n0
    public void C(h3 h3Var, int i16) {
        g holder = (g) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f340218t.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.h((i) obj);
    }

    @Override // c75.n0
    public void F(h3 h3Var, int i16, List payloads) {
        g holder = (g) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        Object obj = this.f340218t.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        holder.h((i) obj);
    }

    @Override // c75.n0
    public h3 I(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        return new o(parent, this.f340217s);
    }

    @Override // c75.n0
    public h3 i0(View view) {
        kotlin.jvm.internal.o.g(view, "view");
        return new r(view);
    }

    @Override // c75.n0
    public int v() {
        return this.f340218t.size();
    }
}
