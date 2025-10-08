package ap2;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.ArrayList;
import qp4.m1;
import wq4.n62;

/* loaded from: classes.dex */
public final class z extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f8584d = new ArrayList();

    /* renamed from: e, reason: collision with root package name */
    public di5.l f8585e;

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f8584d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        x holder = (x) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        String string = holder.itemView.getContext().getString(R.string.ejq);
        ArrayList arrayList = this.f8584d;
        holder.f8580d.setText(m1.g(string, ((n62) arrayList.get(i16)).getInteger(6) * 1000));
        boolean z16 = true;
        String string2 = ((n62) arrayList.get(i16)).getString(1);
        TextView textView = holder.f8581e;
        textView.setText(string2);
        CharSequence text = textView.getText();
        if (text != null && text.length() != 0) {
            z16 = false;
        }
        if (z16) {
            textView.setText(holder.itemView.getContext().getResources().getString(R.string.ejo, ((n62) arrayList.get(i16)).getString(12)));
        }
        holder.itemView.setOnClickListener(new y(this, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.b1q, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new x(this, viewInflate);
    }
}
