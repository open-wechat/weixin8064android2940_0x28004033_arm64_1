package gq;

import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import vj.b7;

/* loaded from: classes10.dex */
public final class d extends b0 {

    /* renamed from: h */
    public final View f255184h;

    /* renamed from: i */
    public final View f255185i;

    /* renamed from: m */
    public final View f255186m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(View itemView, j0 j0Var) {
        super(itemView, j0Var);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        View viewFindViewById = itemView.findViewById(R.id.da5);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255184h = viewFindViewById;
        View viewFindViewById2 = itemView.findViewById(R.id.da3);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f255185i = viewFindViewById2;
        View viewFindViewById3 = itemView.findViewById(R.id.d_z);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f255186m = viewFindViewById3;
    }

    @Override // gq.b0, gq.r0
    public void h(dq.u0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        super.h(item);
        dq.g gVar = (dq.g) this.f255256e;
        if (gVar != null) {
            b7 b7VarO1 = gVar.f215331b.o1();
            int i16 = b7VarO1 == null ? -1 : c.f255179a[b7VarO1.ordinal()];
            if (i16 == -1 || i16 == 1) {
                View view = this.f255184h;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 2 || i16 == 3) {
                View view2 = this.f255184h;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = this.f255185i;
                ArrayList arrayList3 = new ArrayList();
                arrayList3.add(0);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f255186m;
                ArrayList arrayList4 = new ArrayList();
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(view4, arrayList4.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(view4, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            if (i16 == 4 || i16 == 5) {
                View view5 = this.f255184h;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view5, arrayList5.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view5.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view5, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view6 = this.f255185i;
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(8);
                Collections.reverse(arrayList6);
                ie0.a.d(view6, arrayList6.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view6.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(view6, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view7 = this.f255186m;
                ArrayList arrayList7 = new ArrayList();
                arrayList7.add(0);
                Collections.reverse(arrayList7);
                ie0.a.d(view7, arrayList7.toArray(), "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view7.setVisibility(((Integer) arrayList7.get(0)).intValue());
                ie0.a.f(view7, "com/tencent/mm/emoji/panel/adapter/EmojiLoadingPanelViewHolder", "onBind", "(Lcom/tencent/mm/emoji/model/panel/PanelItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
    }
}
