package hg3;

import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.span.a0;
import java.util.List;

/* loaded from: classes3.dex */
public final class x extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.a1q;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        y item = (y) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.ohd);
        if (textView == null) {
            return;
        }
        x90.x xVar = (x90.x) n0.c(x90.x.class);
        String str = item.f261515d.f398251d;
        if (str == null) {
            str = "";
        }
        ((w90.e) xVar).getClass();
        textView.setText(a0.i(holder.f20431e, str));
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.ohd);
        if (textView != null) {
            textView.setTextSize(1, is4.a.q(holder.f20431e) * 14.0f);
        }
    }
}
