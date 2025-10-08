package k22;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.ui.qg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.regex.Pattern;
import pp2.w5;
import wq4.o71;

/* loaded from: classes.dex */
public final class o extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f285827e = Pattern.compile("<_wc_custom_link_>(.*?)</_wc_custom_link_>");

    @Override // c75.r
    public int e() {
        return R.layout.e6i;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        l22.e item = (l22.e) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        o71 o71Var = (o71) item.f295304d.getCustom(6);
        if (o71Var == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = holder.itemView.getLayoutParams();
        Context context = holder.f20431e;
        layoutParams.width = qg.a(context).f196354a;
        holder.itemView.setLayoutParams(layoutParams);
        TextView textView = (TextView) holder.n(R.id.s0t);
        bv4.m mVarC = n0.c(w5.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        w5 w5Var = (w5) mVarC;
        String string = o71Var.getString(0);
        if (string == null) {
            string = "";
        }
        textView.setText(w5.u5(w5Var, string, (int) textView.getTextSize(), false, f285827e, context.getResources().getColor(R.color.Link_100), null, 36, null));
        int i18 = o71Var.getInteger(1) != 0 ? 0 : 8;
        View viewN = holder.n(R.id.f3x);
        if (viewN == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsUploadGuideConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiLbsItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/activity/poi/convert/FinderPoiLbsUploadGuideConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/finder/activity/poi/data/FinderPoiLbsItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
