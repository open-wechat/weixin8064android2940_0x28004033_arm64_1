package vi2;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.ad;
import java.util.List;
import wq4.vr2;

/* loaded from: classes2.dex */
public final class t4 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public List f382389d;

    /* renamed from: e */
    public final di5.p f382390e;

    public t4(List dataList, di5.p onItemClick) {
        kotlin.jvm.internal.o.g(dataList, "dataList");
        kotlin.jvm.internal.o.g(onItemClick, "onItemClick");
        this.f382389d = dataList;
        this.f382390e = onItemClick;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return this.f382389d.size();
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 h3Var, int i16) {
        u4 holder = (u4) h3Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        vr2 vr2Var = (vr2) this.f382389d.get(i16);
        String str = "#" + vr2Var.getString(0);
        TextView textView = holder.f382419d;
        if (textView != null) {
            textView.setText(str);
        }
        holder.itemView.setOnClickListener(new s4(this, vr2Var, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        View viewInflate = ad.b(parent.getContext()).inflate(R.layout.b64, parent, false);
        kotlin.jvm.internal.o.d(viewInflate);
        return new u4(viewInflate);
    }
}
