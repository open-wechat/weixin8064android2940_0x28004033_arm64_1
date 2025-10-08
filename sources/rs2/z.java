package rs2;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.fts.ui.e3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class z extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ a0 f349197b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(a0 a0Var) {
        super(a0Var);
        this.f349197b = a0Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        y yVar = (y) eVar;
        View view = yVar.f349188a;
        a0 a0Var = this.f349197b;
        e3.g(view, a0Var.f283906d);
        yVar.f349189b.setText(((a0) gVar).f348970s);
        yVar.f349190c.setImageResource(R.raw.fts_more_button_icon);
        if (a0Var.f283904b == 0 || !a0Var.f348968q) {
            View view2 = yVar.f349191d;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSCreateTalkerMessageDataItem$FTSCreateTalkerMessageViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/item/FTSCreateTalkerMessageDataItem$FTSCreateTalkerMessageViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view3 = yVar.f349191d;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSCreateTalkerMessageDataItem$FTSCreateTalkerMessageViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/item/FTSCreateTalkerMessageDataItem$FTSCreateTalkerMessageViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bc1, viewGroup, false);
        y yVar = new y(this.f349197b);
        yVar.f349189b = (TextView) viewInflate.findViewById(R.id.o_q);
        yVar.f349190c = (ImageView) viewInflate.findViewById(R.id.h6y);
        yVar.f349191d = viewInflate.findViewById(R.id.knz);
        yVar.f349188a = viewInflate.findViewById(R.id.mem);
        viewInflate.setTag(yVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) throws ClassNotFoundException {
        Intent intent = new Intent();
        a0 a0Var = this.f349197b;
        intent.putExtra("key_talker_query", a0Var.f283907e.f233102d[0]);
        intent.putExtra("key_query", a0Var.f283907e.f233102d[1]);
        intent.putExtra("Search_Scene", a0Var.f283910h);
        if (x8.K0(a0Var.f348969r)) {
            es2.n.p(context, ".ui.FTSTalkerMessageUI", intent);
        } else {
            intent.putExtra("key_conv", a0Var.f348969r);
            intent.putExtra("detail_type", 1);
            es2.n.p(context, ".ui.FTSConvTalkerMessageUI", intent);
        }
        return true;
    }
}
