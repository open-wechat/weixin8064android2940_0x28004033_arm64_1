package ki2;

import ah0.v;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.order.OrderTabFragment;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.RefreshLoadMoreLayout;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;
import s65.o3;

/* loaded from: classes10.dex */
public final class k extends o3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ OrderTabFragment f289928a;

    public k(OrderTabFragment orderTabFragment) {
        this.f289928a = orderTabFragment;
    }

    @Override // s65.o3
    public void b(int i16) {
        View viewFindViewById;
        TextView textView;
        TextView textView2;
        m2.j("MicroMsg.UIComponentFragment", "onLoadMoreBegin", null);
        OrderTabFragment orderTabFragment = this.f289928a;
        if (!orderTabFragment.f115317u) {
            RefreshLoadMoreLayout refreshLoadMoreLayout = orderTabFragment.f115311o;
            if (refreshLoadMoreLayout == null) {
                o.o("rlLayout");
                throw null;
            }
            View f200111x = refreshLoadMoreLayout.getF200111x();
            if (f200111x != null && (textView = (TextView) f200111x.findViewById(R.id.ili)) != null) {
                textView.setText(R.string.f47781el3);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout2 = orderTabFragment.f115311o;
            if (refreshLoadMoreLayout2 == null) {
                o.o("rlLayout");
                throw null;
            }
            View f200111x2 = refreshLoadMoreLayout2.getF200111x();
            TextView textView3 = f200111x2 != null ? (TextView) f200111x2.findViewById(R.id.ili) : null;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            RefreshLoadMoreLayout refreshLoadMoreLayout3 = orderTabFragment.f115311o;
            if (refreshLoadMoreLayout3 == null) {
                o.o("rlLayout");
                throw null;
            }
            View f200111x3 = refreshLoadMoreLayout3.getF200111x();
            viewFindViewById = f200111x3 != null ? f200111x3.findViewById(R.id.ilg) : null;
            if (viewFindViewById == null) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/order/OrderTabFragment$onViewCreated$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/order/OrderTabFragment$onViewCreated$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        mi2.f fVar = orderTabFragment.f115316t;
        if (fVar == null) {
            o.o("feedLoader");
            throw null;
        }
        v.V(new mi2.d(fVar));
        RefreshLoadMoreLayout refreshLoadMoreLayout4 = orderTabFragment.f115311o;
        if (refreshLoadMoreLayout4 == null) {
            o.o("rlLayout");
            throw null;
        }
        View f200111x4 = refreshLoadMoreLayout4.getF200111x();
        if (f200111x4 != null && (textView2 = (TextView) f200111x4.findViewById(R.id.ili)) != null) {
            textView2.setText(R.string.f47779el1);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout5 = orderTabFragment.f115311o;
        if (refreshLoadMoreLayout5 == null) {
            o.o("rlLayout");
            throw null;
        }
        View f200111x5 = refreshLoadMoreLayout5.getF200111x();
        TextView textView4 = f200111x5 != null ? (TextView) f200111x5.findViewById(R.id.ili) : null;
        if (textView4 != null) {
            textView4.setVisibility(0);
        }
        RefreshLoadMoreLayout refreshLoadMoreLayout6 = orderTabFragment.f115311o;
        if (refreshLoadMoreLayout6 == null) {
            o.o("rlLayout");
            throw null;
        }
        View f200111x6 = refreshLoadMoreLayout6.getF200111x();
        viewFindViewById = f200111x6 != null ? f200111x6.findViewById(R.id.ilg) : null;
        if (viewFindViewById == null) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/order/OrderTabFragment$onViewCreated$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/order/OrderTabFragment$onViewCreated$2", "onLoadMoreBegin", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
