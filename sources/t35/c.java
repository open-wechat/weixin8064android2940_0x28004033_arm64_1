package t35;

import android.content.Context;
import android.view.ContextMenu;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import bv4.n0;
import c75.s0;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import tw4.t4;

/* loaded from: classes3.dex */
public abstract class c extends c75.r implements View.OnCreateContextMenuListener {
    @Override // c75.r
    public void i(RecyclerView recyclerView, s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        View view = new View(holder.itemView.getContext());
        View view2 = holder.itemView;
        ViewGroup viewGroup = view2 instanceof ViewGroup ? (ViewGroup) view2 : null;
        if (viewGroup != null) {
            viewGroup.addView(view);
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = 0;
            layoutParams.height = 0;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/tipsbar/convert/BaseTipsBarConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/tipsbar/convert/BaseTipsBarConvert", "onCreateViewHolder", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void n(View longClickView, int i16, com.tencent.mm.ui.tipsbar.d tipsBarContext, t4 t4Var) {
        kotlin.jvm.internal.o.g(longClickView, "longClickView");
        kotlin.jvm.internal.o.g(tipsBarContext, "tipsBarContext");
        longClickView.setOnLongClickListener(new b(i16, this, t4Var, tipsBarContext, longClickView));
    }

    public void o(s0 holder, u35.a item, int i16, int i17, boolean z16, List list) {
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        kq1.a aVar = (kq1.a) ((lq1.v) n0.c(lq1.v.class));
        aVar.pe(holder.itemView, "group_msg_set_top_bar");
        aVar.ae(holder.itemView, 40, 26356);
        aVar.Xd(holder.itemView, item.b());
        super.h(holder, item, i16, i17, z16, list);
    }

    @Override // android.view.View.OnCreateContextMenuListener
    public void onCreateContextMenu(ContextMenu contextMenu, View view, ContextMenu.ContextMenuInfo contextMenuInfo) {
        Context context;
        if (contextMenu != null) {
            contextMenu.add(0, 0, 0, (view == null || (context = view.getContext()) == null) ? null : context.getString(R.string.so));
        }
    }
}
