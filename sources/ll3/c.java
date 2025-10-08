package ll3;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.ad5;

/* loaded from: classes10.dex */
public final class c extends r {
    @Override // c75.r
    public int e() {
        return R.layout.cfq;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String str;
        d item = (d) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        ad5 ad5Var = item.f298702f;
        int i18 = item.f298701e;
        if (i18 == 0) {
            str = "[\u7f6e\u9876] " + ad5Var.f394670e;
        } else {
            str = i18 == 2 ? "\u914d\u7f6e\u7b56\u7565" : i18 == 3 ? "\u914d\u7f6e\u503c" : ad5Var.f394670e;
        }
        ((TextView) holder.itemView.findViewById(R.id.odf)).setText(str);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.own);
        if (ad5Var.f394671f != 3) {
            textView.setVisibility(8);
        } else {
            textView.setText(item.f298703g);
            textView.setVisibility(0);
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }
}
