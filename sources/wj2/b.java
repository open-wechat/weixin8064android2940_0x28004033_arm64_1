package wj2;

import android.content.res.Resources;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import c75.c;
import c75.r;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import fj0.d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import wq4.yt5;

/* loaded from: classes.dex */
public final class b extends r {
    @Override // c75.r
    public int e() {
        return R.layout.f45127dn3;
    }

    @Override // c75.r
    public void h(s0 holder, c cVar, int i16, int i17, boolean z16, List list) throws Resources.NotFoundException {
        a item = (a) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        super.h(holder, item, i16, i17, z16, list);
        ImageView imageView = (ImageView) holder.itemView.findViewById(R.id.cl7);
        TextView textView = (TextView) holder.itemView.findViewById(R.id.cjm);
        p1 p1Var = p1.f319052a;
        d dVarE = p1Var.e();
        yt5 yt5Var = item.f392504d;
        gj0.c cVarB = dVarE.b(new z3(yt5Var.getString(0), f40.f119621e), p1Var.h(o1.C));
        o.d(imageView);
        cVarB.c(imageView);
        String string = holder.f20431e.getResources().getString(R.string.nq_, Integer.valueOf(yt5Var.getInteger(2)));
        o.f(string, "getString(...)");
        if (textView != null) {
            textView.setText(string);
        }
        if (yt5Var.getInteger(2) > 0) {
            View view = holder.itemView;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/redpacket/FinderRedPacketCoverConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/redpacket/CoverConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/redpacket/FinderRedPacketCoverConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/redpacket/CoverConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        } else {
            View view2 = holder.itemView;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Float.valueOf(0.3f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/redpacket/FinderRedPacketCoverConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/redpacket/CoverConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/finder/redpacket/FinderRedPacketCoverConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/redpacket/CoverConvertData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        }
        if (textView == null) {
            return;
        }
        textView.setVisibility(item.f392505e ? 0 : 4);
    }
}
