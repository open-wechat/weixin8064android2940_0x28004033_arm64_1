package dg3;

import android.text.format.DateUtils;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import wq4.il;
import wq4.zk;

/* loaded from: classes4.dex */
public final class g0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.a1v;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        d item = (d) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ((ImageView) holder.itemView.findViewById(R.id.d1x)).setVisibility(i16 == 0 ? 0 : 8);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.f42865lp0);
        il ilVar = item.f211162d;
        zk zkVar = ilVar.f401685d;
        textView.setText(zkVar != null ? zkVar.f416072e : null);
        TextView textView2 = (TextView) holder.itemView.findViewById(R.id.f42867lp2);
        long j16 = ilVar.f401686e;
        Locale locale = Locale.US;
        long j17 = j16 * 1000;
        textView2.setText(DateUtils.isToday(j17) ? new SimpleDateFormat("HH:mm", locale).format(new Date(j17)) : new SimpleDateFormat("MM/dd HH:mm", locale).format(new Date(j17)));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
