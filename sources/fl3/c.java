package fl3;

import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.tav.coremedia.TimeUtil;
import java.util.List;

/* loaded from: classes4.dex */
public final class c extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.cey;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j item = (j) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.itemView.findViewById(R.id.odf);
        o oVar = item.f231393d;
        textView.setText(oVar.y0());
        ((TextView) holder.itemView.findViewById(R.id.cut)).setText(oVar.D0());
        ((TextView) holder.itemView.findViewById(R.id.o7z)).setText(qp4.m1.d(TimeUtil.YYYY2MM2DD_HH1MM1SS, oVar.E0() / 1000));
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.f43661ot3);
        if (textView2 != null) {
            textView2.setOnClickListener(new a(item));
        }
        ((Button) holder.itemView.findViewById(R.id.ct6)).setOnClickListener(new b(item));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
