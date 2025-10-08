package fl3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.List;

/* loaded from: classes.dex */
public final class r extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f231466d;

    public r(List datas) {
        kotlin.jvm.internal.o.g(datas, "datas");
        this.f231466d = datas;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f231466d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        q holder = (q) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.itemView.findViewById(R.id.lxr);
        List list = this.f231466d;
        textView.setText(((s) list.get(i16)).f231473a);
        holder.itemView.setTag(R.id.nwn, ((s) list.get(i16)).f231473a);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.cex, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new q(viewInflate);
    }
}
