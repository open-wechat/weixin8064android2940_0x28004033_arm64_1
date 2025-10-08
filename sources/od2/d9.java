package od2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.LinkedList;
import wq4.df1;

/* loaded from: classes.dex */
public final class d9 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public di5.a f318091d;

    /* renamed from: e, reason: collision with root package name */
    public final LinkedList f318092e = new LinkedList();

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f318092e.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        return ((a9) this.f318092e.get(i16)).f317992c;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) {
        df1 df1Var;
        df1 df1Var2;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (!(holder instanceof b9)) {
            if (holder instanceof z8) {
                return;
            }
            return;
        }
        b9 b9Var = (b9) holder;
        String string = null;
        a9 a9Var = i16 >= 0 && i16 < getItemCount() ? (a9) this.f318092e.get(i16) : null;
        boolean z16 = a9Var != null && a9Var.f317990a;
        CheckBox checkBox = b9Var.f318031d;
        checkBox.setChecked(z16);
        if (a9Var != null && a9Var.f317993d) {
            checkBox.setEnabled(true);
            b9Var.itemView.setOnClickListener(new c9(a9Var, b9Var, this));
        } else {
            checkBox.setEnabled(false);
            b9Var.itemView.setOnClickListener(null);
        }
        String string2 = (a9Var == null || (df1Var2 = a9Var.f317991b) == null) ? null : df1Var2.getString(1);
        TextView textView = b9Var.f318032e;
        textView.setText(string2);
        if (a9Var != null && (df1Var = a9Var.f317991b) != null) {
            string = df1Var.getString(0);
        }
        textView.setTag(string);
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        if (i16 == 2) {
            View viewInflate = View.inflate(parent.getContext(), R.layout.f45080b20, null);
            kotlin.jvm.internal.o.d(viewInflate);
            return new z8(this, viewInflate);
        }
        View viewInflate2 = View.inflate(parent.getContext(), R.layout.f45081b21, null);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new b9(this, viewInflate2);
    }
}
