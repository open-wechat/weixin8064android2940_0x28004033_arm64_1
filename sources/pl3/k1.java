package pl3;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.k5;
import java.util.List;

/* loaded from: classes.dex */
public final class k1 extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.f45413dw2;
    }

    @Override // c75.r
    public void h(c75.s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        i1 item = (i1) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View view = holder.itemView;
        TextView textView = (TextView) view.findViewById(R.id.k3s);
        com.tencent.mm.vfs.x1 x1Var = item.f328229d;
        textView.setText(x1Var.f199918b);
        long j16 = x1Var.f199921e;
        if (x1Var.f199922f) {
            ((WeImageView) view.findViewById(R.id.rkn)).setVisibility(0);
            ((TextView) view.findViewById(R.id.mzv)).setText("\u6587\u4ef6\u5939");
            ((TextView) view.findViewById(R.id.o7z)).setText(qp4.m1.e(j16));
        } else {
            String strZ = x1Var.f199923g.z(x1Var.f199917a, false);
            TextView textView2 = (TextView) view.findViewById(R.id.o7z);
            StringBuilder sb6 = new StringBuilder();
            sb6.append(x1Var instanceof k5 ? "Link-" : "");
            sb6.append(qp4.m1.e(j16));
            sb6.append(" wxam:");
            sb6.append(com.tencent.mm.sdk.platformtools.y1.g(strZ));
            textView2.setText(sb6.toString());
            ((WeImageView) view.findViewById(R.id.rkn)).setVisibility(4);
            long j17 = x1Var.f199919c;
            if (j17 < 1048576) {
                ((TextView) view.findViewById(R.id.mzv)).setText(x8.e0(j17));
            } else if (j17 < 1073741824) {
                ((TextView) view.findViewById(R.id.mzv)).setText(x8.g0(j17));
            } else {
                ((TextView) view.findViewById(R.id.mzv)).setText(x8.d0(j17, 10.0d));
            }
        }
        if (item.f328231f) {
            ((LinearLayout) view.findViewById(R.id.hhb)).setBackgroundResource(R.color.Green_100);
        } else {
            ((LinearLayout) view.findViewById(R.id.hhb)).setBackgroundResource(R.color.f35331b);
        }
    }
}
