package fq4;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public abstract class j extends xm.c {
    @Override // c75.r
    public int e() {
        return R.layout.ebl;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        String title;
        xm.d item = (xm.d) cVar;
        o.g(holder, "holder");
        o.g(item, "item");
        View view = holder.itemView;
        TextView textView = (TextView) view.findViewById(R.id.tvd);
        yn4.a aVar = (yn4.a) item.f424775d;
        if (aVar == null || (title = aVar.getTitle()) == null) {
            title = "";
        }
        textView.setText(title);
        FrameLayout frameLayout = (FrameLayout) view.findViewById(R.id.tvc);
        o.f(frameLayout, "getShareReviewAttachContainer(...)");
        n(frameLayout, aVar.k(), i16, i17);
        if (frameLayout.getChildCount() == 0) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(0);
        }
        View viewFindViewById = view.findViewById(R.id.d0v);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/pluginsdk/ui/sharereview/ShareReviewBaseConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/chatting/basis/MsgItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/sharereview/ShareReviewBaseConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/chatting/basis/MsgItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        if (aVar.p() && aVar.m()) {
            view.setBackgroundResource(R.drawable.clm);
            return;
        }
        if (aVar.p()) {
            view.setBackgroundResource(R.drawable.f37706cs0);
            return;
        }
        if (!aVar.m()) {
            view.setBackgroundColor(holder.f20431e.getResources().getColor(R.color.f35332c));
            return;
        }
        view.setBackgroundResource(R.drawable.cpm);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(4);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/pluginsdk/ui/sharereview/ShareReviewBaseConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/chatting/basis/MsgItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/pluginsdk/ui/sharereview/ShareReviewBaseConvert", "onBindViewHolder", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/chatting/basis/MsgItemData;IIZLjava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        o.g(recyclerView, "recyclerView");
        o.g(holder, "holder");
        FrameLayout frameLayout = (FrameLayout) holder.itemView.findViewById(R.id.tvc);
        o.f(frameLayout, "getShareReviewAttachContainer(...)");
        o(frameLayout, i16);
    }

    public abstract void n(FrameLayout frameLayout, g73.d dVar, int i16, int i17);

    public abstract void o(FrameLayout frameLayout, int i16);
}
