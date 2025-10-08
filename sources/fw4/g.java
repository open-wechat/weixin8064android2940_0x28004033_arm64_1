package fw4;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.recyclerview.widget.c2;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes3.dex */
public final class g extends c2 {

    /* renamed from: d, reason: collision with root package name */
    public final List f233945d;

    /* renamed from: e, reason: collision with root package name */
    public final View.OnClickListener f233946e;

    public g(List dataList, View.OnClickListener clickListener) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(clickListener, "clickListener");
        this.f233945d = dataList;
        this.f233946e = clickListener;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f233945d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(h3 h3Var, int i16) {
        h holder = (h) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        String strValueOf = String.valueOf(((Number) this.f233945d.get(i16)).intValue());
        Button button = holder.f233948d;
        button.setText(strValueOf);
        button.setOnClickListener(this.f233946e);
    }

    @Override // androidx.recyclerview.widget.c2
    public h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(R.layout.f44039c5, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new h(viewInflate);
    }
}
