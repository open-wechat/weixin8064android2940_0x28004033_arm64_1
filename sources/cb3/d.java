package cb3;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes9.dex */
public final class d extends c2 {

    /* renamed from: d */
    public final c f21763d;

    /* renamed from: e */
    public final ArrayList f21764e;

    public d(c itemClickListener) {
        kotlin.jvm.internal.o.g(itemClickListener, "itemClickListener");
        this.f21763d = itemClickListener;
        this.f21764e = new ArrayList();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f21764e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        b holder = (b) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        ArrayList arrayList = this.f21764e;
        CharSequence charSequence = (CharSequence) arrayList.get(i16);
        TextView textView = holder.f21762d;
        textView.setText(charSequence);
        textView.setContentDescription((CharSequence) arrayList.get(i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.c4h, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new b(this, viewInflate);
    }

    public final void v(List list) {
        kotlin.jvm.internal.o.g(list, "list");
        ArrayList arrayList = this.f21764e;
        arrayList.clear();
        arrayList.addAll(list);
        notifyDataSetChanged();
    }
}
