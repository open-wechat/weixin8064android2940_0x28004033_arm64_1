package od2;

import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.l76;

/* loaded from: classes.dex */
public final class i3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f318264d = new LinkedList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318264d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        g3 holder = (g3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f318264d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        l76 l76Var = (l76) obj;
        holder.f318190d.setText(l76Var.getString(0));
        holder.f318191e.setText(l76Var.getString(1));
        int integer = (l76Var.getInteger(3) * l76Var.getInteger(6)) / l76Var.getInteger(4);
        int integer2 = l76Var.getInteger(6);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(integer);
        sb6.append('/');
        sb6.append(integer2);
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(sb6.toString());
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(holder.itemView.getContext().getResources().getColor(R.color.f35393an));
        if (l76Var.getInteger(3) == l76Var.getInteger(4)) {
            d0Var.b(foregroundColorSpan, 0, d0Var.length(), 17);
        } else {
            d0Var.b(foregroundColorSpan, 0, String.valueOf(integer).length(), 17);
        }
        holder.f318192f.setText(d0Var);
        holder.itemView.setOnClickListener(new h3(this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.aqn, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new g3(this, viewInflate);
    }
}
