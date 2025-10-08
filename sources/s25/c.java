package s25;

import android.content.res.Resources;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class c extends r {
    @Override // c75.r
    public int e() {
        return R.layout.e_v;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        j item = (j) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        View view = holder.itemView;
        view.setTag(R.id.t6n, 1);
        ((LinearLayout) view.findViewById(R.id.ciy)).setBackgroundResource(R.drawable.f38116q7);
        WeImageView weImageView = (WeImageView) view.findViewById(R.id.mj_);
        o.f(weImageView, "getSelectIcon(...)");
        TextView textView = (TextView) view.findViewById(R.id.g_u);
        o.f(textView, "getFoldTip(...)");
        t25.c cVar2 = item.f351532h;
        w25.c cVar3 = cVar2 instanceof w25.c ? (w25.c) cVar2 : null;
        boolean z17 = cVar3 != null ? cVar3.f388674i : false;
        int i18 = cVar3 != null ? cVar3.f388675j : 0;
        if (z17) {
            weImageView.setRotation(0.0f);
            textView.setText(textView.getResources().getString(R.string.b1p, Integer.valueOf(i18)));
        } else {
            weImageView.setRotation(180.0f);
            Resources resources = textView.getResources();
            textView.setText(resources != null ? resources.getString(R.string.b1q) : null);
        }
        textView.post(new b(textView));
    }
}
