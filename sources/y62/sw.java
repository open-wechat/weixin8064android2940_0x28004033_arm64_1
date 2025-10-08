package y62;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.shopping.view.FinderLiveShoppingCouponCardView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import org.json.JSONException;
import wq4.e42;
import wq4.jy4;
import wq4.wy6;

/* loaded from: classes3.dex */
public final class sw implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gx f431737d;

    public sw(gx gxVar) {
        this.f431737d = gxVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        LinkedList list;
        wy6 wy6Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/ShopCouponBubbleController$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        gx gxVar = this.f431737d;
        e42 e42Var = (e42) gxVar.f430780o.getValue();
        if (e42Var != null && (list = e42Var.getList(1)) != null) {
            bv4.m mVarC = bv4.n0.c(yc2.p0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            yc2.p0 p0Var = (yc2.p0) mVarC;
            yc2.u3 u3Var = yc2.u3.W;
            lf0.g gVar = new lf0.g();
            e42 e42Var2 = (e42) gxVar.f430780o.getValue();
            gVar.h("extra_report_json", (e42Var2 == null || (wy6Var = (wy6) e42Var2.getCustom(0)) == null) ? null : wy6Var.getString(4));
            yc2.p0.Zb(p0Var, u3Var, null, null, null, null, null, 0, 0L, gVar, null, null, null, false, null, 16126, null);
            uk2.c cVar = gxVar.f430779n;
            if (cVar != null && !list.isEmpty()) {
                bv4.m mVarC2 = bv4.n0.c(yc2.p0.class);
                kotlin.jvm.internal.o.f(mVarC2, "getService(...)");
                yc2.p0 p0Var2 = (yc2.p0) mVarC2;
                yc2.u3 u3Var2 = yc2.u3.X;
                lf0.g gVar2 = new lf0.g();
                jy4 jy4Var = (jy4) ph5.n0.X(list);
                gVar2.h("extra_report_json", jy4Var != null ? jy4Var.getString(5) : null);
                yc2.p0.Zb(p0Var2, u3Var2, null, null, null, null, null, 0, 0L, gVar2, null, null, null, false, null, 16126, null);
                View view2 = cVar.f373616a;
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/shopping/FinderLiveCouponCardListWidget", "show", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/finder/shopping/FinderLiveCouponCardListWidget", "show", "(Ljava/util/List;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                jy4 data = (jy4) ph5.n0.V(list);
                uk2.b bVar = new uk2.b(cVar);
                FinderLiveShoppingCouponCardView finderLiveShoppingCouponCardView = cVar.f373617b;
                finderLiveShoppingCouponCardView.getClass();
                kotlin.jvm.internal.o.g(data, "data");
                ((TextView) finderLiveShoppingCouponCardView.findViewById(R.id.obc)).setText(data.getString(0));
                ((TextView) finderLiveShoppingCouponCardView.findViewById(R.id.owj)).setText(data.getString(4));
                LinearLayout linearLayout = (LinearLayout) finderLiveShoppingCouponCardView.findViewById(R.id.tyl);
                linearLayout.removeAllViews();
                TextView textView = (TextView) finderLiveShoppingCouponCardView.findViewById(R.id.tyk);
                LinkedList<String> list2 = data.getList(1);
                kotlin.jvm.internal.o.f(list2, "getSub_title(...)");
                for (String str : list2) {
                    TextView textView2 = new TextView(finderLiveShoppingCouponCardView.getContext());
                    textView2.setText(str);
                    textView2.setTextSize(0, textView.getTextSize());
                    textView2.setTextColor(textView.getTextColors().getDefaultColor());
                    linearLayout.addView(textView2, new LinearLayout.LayoutParams(-2, -2));
                }
                ((TextView) finderLiveShoppingCouponCardView.findViewById(R.id.b2z)).setOnClickListener(new zk2.t3(bVar, data));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/ShopCouponBubbleController$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
