package pl3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.List;

/* loaded from: classes.dex */
public final class h0 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.eal;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        f0 item = (f0) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View view = holder.itemView;
        TextView textView = (TextView) view.findViewById(R.id.k3s);
        StringBuilder sb6 = new StringBuilder("BlockMs: ");
        c cVar2 = item.f328193e;
        sb6.append(cVar2.f328167b);
        sb6.append(' ');
        sb6.append(ph5.z.J(cVar2.f328168c));
        textView.setText(sb6.toString());
        ((TextView) view.findViewById(R.id.o7z)).setText(qp4.m1.e(cVar2.f328166a));
    }
}
