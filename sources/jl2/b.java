package jl2;

import android.content.DialogInterface;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class b extends c2 {

    /* renamed from: d */
    public final List f280869d;

    /* renamed from: e */
    public final DialogInterface.OnClickListener f280870e;

    /* renamed from: f */
    public DialogInterface f280871f;

    public b(List dataList, DialogInterface.OnClickListener onClickListener) {
        o.g(dataList, "dataList");
        this.f280869d = dataList;
        this.f280870e = onClickListener;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f280869d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        c holder = (c) h3Var;
        o.g(holder, "holder");
        TextView textView = holder.f280872d;
        if (textView != null) {
            textView.setText((CharSequence) this.f280869d.get(i16));
        }
        holder.itemView.setOnClickListener(new a(this, holder, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.a3m, parent, false);
        o.d(viewInflate);
        return new c(viewInflate);
    }
}
