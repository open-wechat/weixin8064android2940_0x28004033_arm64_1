package db3;

import android.view.View;
import android.widget.ProgressBar;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class a {
    public a(kotlin.jvm.internal.i iVar) {
    }

    public final void a(s0 holder, xa3.q item) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        holder.itemView.setSelected(item.f421953h);
        View viewN = holder.n(R.id.k1_);
        if (!item.f421953h) {
            ((ProgressBar) holder.itemView.findViewById(R.id.kp6)).setProgress(0);
            View viewFindViewById = holder.itemView.findViewById(R.id.k1m);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN2 = holder.n(R.id.k1l);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewN2, arrayList3.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN2.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewN2, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        if (item.f421952g != 0) {
            View viewFindViewById2 = holder.itemView.findViewById(R.id.k1m);
            ArrayList arrayList4 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList4.add(8);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList5 = new ArrayList();
            arrayList5.add(0);
            Collections.reverse(arrayList5);
            ie0.a.d(viewN, arrayList5.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList5.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById3 = holder.itemView.findViewById(R.id.k1m);
            ArrayList arrayList6 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList6.add(0);
            Collections.reverse(arrayList6);
            ie0.a.d(viewFindViewById3, arrayList6.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList6.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList7 = new ArrayList();
            arrayList7.add(8);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN, arrayList7.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewN3 = holder.n(R.id.k1l);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(0);
        Collections.reverse(arrayList8);
        ie0.a.d(viewN3, arrayList8.toArray(), "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN3.setVisibility(((Integer) arrayList8.get(0)).intValue());
        ie0.a.f(viewN3, "com/tencent/mm/plugin/mv/ui/convert/MusicMVVideoItemConverter$Companion", "handleSelection", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/mv/model/MusicMVVideoConvertData;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
