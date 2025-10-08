package x54;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.List;
import kotlin.jvm.internal.o;
import r44.f0;

/* loaded from: classes7.dex */
public final class c extends r {
    @Override // c75.r
    public int e() {
        return R.layout.cyn;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        a item = (a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.oku);
        if (textView != null) {
            textView.setOnClickListener(new b(holder));
            textView.setVisibility(f0.f341985a.M(tf1.a.a()) != null ? 8 : 0);
            oj.p0(textView.getPaint());
        }
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
    }

    @Override // c75.r
    public void l(s0 holder) {
        o.g(holder, "holder");
        holder.toString();
    }
}
