package od2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class y2 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public LinkedList f318712d = new LinkedList();

    /* renamed from: e, reason: collision with root package name */
    public di5.l f318713e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318712d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        w2 holder = (w2) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        Object obj = this.f318712d.get(i16);
        kotlin.jvm.internal.o.f(obj, "get(...)");
        v2 v2Var = (v2) obj;
        String str = v2Var.f318632b.f381744c;
        if (str == null) {
            str = "";
        }
        holder.f318654d.setText(str);
        boolean z16 = v2Var.f318634d;
        ImageView imageView = holder.f318655e;
        if (z16) {
            imageView.setVisibility(0);
        } else {
            imageView.setVisibility(8);
        }
        holder.itemView.setOnClickListener(new x2(v2Var, this));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b0c, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new w2(this, viewInflate);
    }
}
