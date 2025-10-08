package rs2;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;
import wq4.hl5;

/* loaded from: classes9.dex */
public class a2 extends js2.f {

    /* renamed from: b */
    public final /* synthetic */ c2 f348973b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a2(c2 c2Var) {
        super(c2Var);
        this.f348973b = c2Var;
    }

    @Override // js2.f
    public void b(Context context, js2.e eVar, js2.g gVar, Object... objArr) {
        LinearLayout linearLayout;
        b2 b2Var = (b2) eVar;
        c2 c2Var = this.f348973b;
        if (c2Var.f348994r) {
            b2Var.f348986a.setOnClickListener(new y1(this, context));
        } else {
            b2Var.f348986a.setVisibility(8);
        }
        LinearLayout linearLayout2 = new LinearLayout(context);
        for (int i16 = 0; i16 < c2Var.f348993q.size(); i16++) {
            hl5 hl5Var = (hl5) c2Var.f348993q.get(i16);
            if (i16 % 2 != 0) {
                linearLayout = (LinearLayout) linearLayout2.findViewById(R.id.q9h);
                linearLayout.setVisibility(0);
                linearLayout.setTag(Integer.valueOf(i16));
                linearLayout.setOutlineProvider(new t55.a(true, true, is4.a.b(context, 4)));
                linearLayout.setClipToOutline(true);
                ((TextView) linearLayout2.findViewById(R.id.q9j)).setText(hl5Var.f400890d);
            } else {
                linearLayout2 = (LinearLayout) LayoutInflater.from(context).inflate(R.layout.dfb, (ViewGroup) null);
                float fB = is4.a.b(context, 4);
                if (linearLayout2 != null) {
                    linearLayout2.setOutlineProvider(new t55.a(true, true, fB));
                }
                if (linearLayout2 != null) {
                    linearLayout2.setClipToOutline(true);
                }
                LinearLayout linearLayout3 = (LinearLayout) linearLayout2.findViewById(R.id.q9g);
                linearLayout3.setTag(Integer.valueOf(i16));
                linearLayout3.setOutlineProvider(new t55.a(true, true, is4.a.b(context, 4)));
                linearLayout3.setClipToOutline(true);
                ((TextView) linearLayout2.findViewById(R.id.q9i)).setText(hl5Var.f400890d);
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.setMargins(0, is4.a.b(context, 8), 0, 0);
                linearLayout2.setLayoutParams(layoutParams);
                View viewFindViewById = linearLayout2.findViewById(R.id.q9h);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(4);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/fts/ui/item/FTSWXPayRelatedFuncDataItem$FTSWXPayServiceNotifyContentViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/fts/ui/item/FTSWXPayRelatedFuncDataItem$FTSWXPayServiceNotifyContentViewItem", "fillingViewItem", "(Landroid/content/Context;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem$FTSViewHolder;Lcom/tencent/mm/plugin/fts/api/ui/item/FTSDataItem;[Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                b2Var.f348987b.addView(linearLayout2);
                linearLayout = linearLayout3;
            }
            linearLayout.setOnClickListener(new z1(this, linearLayout, context));
        }
        b2Var.f348987b.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
    }

    @Override // js2.f
    public View c(Context context, ViewGroup viewGroup, View view) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dfc, viewGroup, false);
        LinearLayout linearLayout = (LinearLayout) viewInflate.findViewById(R.id.q9e);
        LinearLayout linearLayout2 = (LinearLayout) viewInflate.findViewById(R.id.q9f);
        float fB = is4.a.b(context, 8);
        if (linearLayout != null) {
            linearLayout.setOutlineProvider(new t55.a(true, true, fB));
        }
        if (linearLayout != null) {
            linearLayout.setClipToOutline(true);
        }
        float fB2 = is4.a.b(context, 8);
        if (linearLayout2 != null) {
            linearLayout2.setOutlineProvider(new t55.a(true, true, fB2));
        }
        if (linearLayout2 != null) {
            linearLayout2.setClipToOutline(true);
        }
        b2 b2Var = this.f348973b.f348996t;
        b2Var.f348986a = (LinearLayout) viewInflate.findViewById(R.id.q9e);
        b2Var.f348987b = (LinearLayout) viewInflate.findViewById(R.id.q__);
        viewInflate.setTag(b2Var);
        return viewInflate;
    }

    @Override // js2.f
    public boolean d(Context context, View view, js2.g gVar, Object... objArr) {
        return false;
    }
}
