package qd2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import v52.d5;
import wq4.ny2;
import wq4.zw2;

/* loaded from: classes2.dex */
public final class l extends c75.r {
    @Override // c75.r
    public int e() {
        return R.layout.ajw;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String string;
        String string2;
        m item = (m) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        View viewN = holder.n(R.id.ofy);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/view/convert/GameSelectConvert", "initLines", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/view/convert/GameSelectConvert", "initLines", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (i16 == 0) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/view/convert/GameSelectConvert", "initLines", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/view/convert/GameSelectConvert", "initLines", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        TextView textView = (TextView) holder.n(R.id.gpb);
        ImageView imageView = (ImageView) holder.n(R.id.gln);
        TextView textView2 = (TextView) holder.n(R.id.gjf);
        ny2 ny2Var = item.f335603d;
        zw2 zw2Var = (zw2) ny2Var.getCustom(1);
        if (zw2Var == null || (string = zw2Var.getString(1)) == null) {
            string = "";
        }
        textView.setText(string);
        zw2 zw2Var2 = (zw2) ny2Var.getCustom(1);
        textView2.setVisibility(zw2Var2 != null && zw2Var2.getInteger(13) == 1 ? 0 : 8);
        if (!z16) {
            zw2 zw2Var3 = (zw2) ny2Var.getCustom(1);
            String str = (zw2Var3 == null || (string2 = zw2Var3.getString(2)) == null) ? "" : string2;
            bv4.m mVarC = n0.c(d5.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            d5.M8((d5) mVarC, str, imageView, null, 4, null);
        }
        holder.itemView.setTag(R.id.e6a, textView.getText());
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
    }
}
