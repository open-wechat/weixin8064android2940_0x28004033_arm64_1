package od2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import java.util.LinkedList;
import wq4.lv1;

/* loaded from: classes3.dex */
public final class r3 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final LinkedList f318515d = new LinkedList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318515d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        q3 holder = (q3) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        LinkedList linkedList = this.f318515d;
        Object obj = linkedList.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        lv1 lv1Var = (lv1) obj;
        String string = holder.itemView.getContext().getString(R.string.lub, Integer.valueOf(lv1Var.getInteger(3)));
        TextView textView = holder.f318483d;
        textView.setText(string);
        textView.setVisibility((i16 < 1 || ((lv1) linkedList.get(i16 - 1)).getInteger(3) != lv1Var.getInteger(3)) ? 0 : 4);
        holder.f318485f.setText(lv1Var.getString(1));
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarE = p1Var.e();
        oe2.z3 z3Var = new oe2.z3(lv1Var.getString(2), f40.f119622f);
        ImageView imageView = holder.f318484e;
        kotlin.jvm.internal.o.f(imageView, "<get-rightIv>(...)");
        dVarE.c(z3Var, imageView, p1Var.h(oe2.o1.f319037s));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.aqm, parent, false);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return new q3(this, viewInflate);
    }
}
