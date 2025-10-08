package gq;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class t0 extends r0 {

    /* renamed from: f, reason: collision with root package name */
    public final int f255268f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(View itemView, int i16) {
        super(itemView, null);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        this.f255268f = i16;
    }

    @Override // gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        View view = this.itemView;
        kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.view.ViewGroup");
        Iterator it = ji5.p.l(0, ((ViewGroup) view).getChildCount()).iterator();
        while (it.hasNext()) {
            int iB = ((ph5.x0) it).b();
            View view2 = this.itemView;
            kotlin.jvm.internal.o.e(view2, "null cannot be cast to non-null type android.view.ViewGroup");
            View childAt = ((ViewGroup) view2).getChildAt(iB);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(childAt, arrayList.toArray(), "com/tencent/mm/emoji/panel/adapter/SimilarEmojiFullPageViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            childAt.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(childAt, "com/tencent/mm/emoji/panel/adapter/SimilarEmojiFullPageViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View viewFindViewById = this.itemView.findViewById(this.f255268f);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/emoji/panel/adapter/SimilarEmojiFullPageViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/emoji/panel/adapter/SimilarEmojiFullPageViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
