package k22;

import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import java.util.List;
import wq4.o71;

/* loaded from: classes.dex */
public final class m extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45124du4;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.e item = (l22.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        TextView textView = (TextView) holder.n(R.id.s0t);
        o71 o71Var = (o71) item.f295304d.getCustom(6);
        textView.setText(o71Var != null ? o71Var.getString(0) : null);
    }
}
