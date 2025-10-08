package k22;

import android.content.Context;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import java.util.List;

/* loaded from: classes.dex */
public final class c0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.dje;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.f item = (l22.f) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.qni);
        Context context = holder.f20431e;
        String str = item.f295311d;
        if (textView != null) {
            ((w90.e) ((x90.x) n0.c(x90.x.class))).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, str));
        }
        if (textView != null) {
            textView.setTextColor(context.getResources().getColor(R.color.abw));
        }
        oj.o0(textView.getPaint(), 0.1f);
        m2.j("Finder.FinderPoiTagConvert", "item hash:" + item.hashCode() + ", tag:" + str, null);
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        TextView textView = (TextView) holder.n(R.id.qni);
        if (textView != null) {
            textView.setTextSize(1, is4.a.q(holder.f20431e) * 12.0f);
        }
    }
}
