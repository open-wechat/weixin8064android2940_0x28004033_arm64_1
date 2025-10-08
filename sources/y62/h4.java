package y62;

import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class h4 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.bib;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j4 item = (j4) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        ImageView imageView = (ImageView) holder.n(R.id.gqo);
        TextView textView = (TextView) holder.n(R.id.gqp);
        String string = item.f430961d.getString(1);
        if (string == null) {
            string = "";
        }
        textView.setText(string);
        kotlinx.coroutines.x0 x0Var = holder.f20430d;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, null, null, new g4(item, imageView, null), 3, null);
        }
    }
}
