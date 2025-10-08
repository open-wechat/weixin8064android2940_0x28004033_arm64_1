package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.plugin.fts.ui.l2;
import com.tencent.mm.plugin.fts.ui.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;

/* loaded from: classes9.dex */
public class f0 extends js2.f {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ g0 f349040b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var) {
        super(g0Var);
        this.f349040b = g0Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        View.OnClickListener onClickListener;
        e0 e0Var = (e0) eVar;
        g0 g0Var = this.f349040b;
        e3.b(g0Var.f349047q, e0Var.f349021b);
        e3.b(g0Var.f349048r, e0Var.f349022c);
        TextView textView = e0Var.f349022c;
        if (textView != null && (onClickListener = g0Var.f349049s) != null) {
            textView.setOnClickListener(onClickListener);
            String strG = g0Var.g();
            Set set = m2.f129808a;
            ((rd5.t0) rd5.t0.f344539d).j(new l2(1, strG), 100L);
        }
        if (g0Var.f283904b == 0) {
            View view = e0Var.f349023d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSHeaderDataItem$FTSHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/fts/ui/item/FTSHeaderDataItem$FTSHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view2 = e0Var.f349023d;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSHeaderDataItem$FTSHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/item/FTSHeaderDataItem$FTSHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        View view3 = e0Var.f349020a;
        if (g0Var.f283906d) {
            view3.setBackgroundResource(R.drawable.bfj);
        } else {
            view3.setBackgroundResource(R.drawable.f38748ap3);
        }
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bc_, viewGroup, false);
        e0 e0Var = (e0) this.f349040b.m();
        e0Var.f349021b = (TextView) viewInflate.findViewById(R.id.gzf);
        e0Var.f349022c = (TextView) viewInflate.findViewById(R.id.gyu);
        e0Var.f349023d = viewInflate.findViewById(R.id.knz);
        e0Var.f349020a = viewInflate.findViewById(R.id.mem);
        viewInflate.setTag(e0Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
