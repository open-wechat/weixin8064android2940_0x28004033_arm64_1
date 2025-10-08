package rs2;

import android.content.Context;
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
public class p extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ r f349118b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(r rVar) {
        super(rVar);
        this.f349118b = rVar;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        q qVar = (q) eVar;
        r rVar = this.f349118b;
        e3.a(rVar.f349142v, qVar.f349130b);
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(qVar.f349131c, rVar.f349143w);
        e3.a(rVar.f349144x, qVar.f349132d);
        if (x8.K0(rVar.f349145y)) {
            qVar.f349133e.setVisibility(8);
        } else {
            qVar.f349133e.setVisibility(0);
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).aa(qVar.f349133e, rVar.f349145y);
        }
        View view = qVar.f349129a;
        if (rVar.f283906d) {
            view.setBackgroundResource(R.drawable.bfj);
        } else {
            view.setBackgroundResource(R.drawable.ap3);
        }
        if (rVar.f283904b == 0) {
            View view2 = qVar.f349135g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSConvTalkerHeaderDataItem$FTSConvTalkerHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/fts/ui/item/FTSConvTalkerHeaderDataItem$FTSConvTalkerHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View view3 = qVar.f349135g;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSConvTalkerHeaderDataItem$FTSConvTalkerHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/fts/ui/item/FTSConvTalkerHeaderDataItem$FTSConvTalkerHeaderViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        qVar.f349134f.setVisibility(0);
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.bbz, viewGroup, false);
        q qVar = this.f349118b.C;
        qVar.f349130b = (TextView) viewInflate.findViewById(R.id.gy3);
        qVar.f349131c = (ImageView) viewInflate.findViewById(R.id.a9p);
        qVar.f349132d = (TextView) viewInflate.findViewById(R.id.gy4);
        qVar.f349133e = (ImageView) viewInflate.findViewById(R.id.a9r);
        qVar.f349134f = (TextView) viewInflate.findViewById(R.id.hcv);
        qVar.f349129a = viewInflate.findViewById(R.id.mem);
        qVar.f349135g = viewInflate.findViewById(R.id.knz);
        viewInflate.setTag(qVar);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
