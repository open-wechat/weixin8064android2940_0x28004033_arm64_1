package qe2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes3.dex */
public final class y0 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f336320d = new LinkedList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f336320d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.ato, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new x0(this, viewInflate);
    }

    @Override // androidx.recyclerview.widget.c2
    /* renamed from: v, reason: merged with bridge method [inline-methods] */
    public void onBindViewHolder(x0 holder, int i16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f336320d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        w0 w0Var = (w0) obj;
        holder.f336311d.setText(w0Var.f336301a);
        holder.f336312e.setText(w0Var.f336302b);
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16, List payloads) {
        x0 holder = (x0) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(payloads, "payloads");
        onBindViewHolder(holder, i16);
    }
}
