package ie2;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;
import qb2.fd;
import wq4.pp1;

/* loaded from: classes.dex */
public final class f0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269516a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269517b;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) throws JSONException {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269516a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f269517b = (TextView) viewFindViewById2;
        View viewFindViewById3 = rootView.findViewById(R.id.reo);
        StringBuilder sb6 = new StringBuilder("show MMFinder_LiveAppMsg_Type_LOCAL_SELF_ENTER ");
        Object objB = liveMsg.B();
        if (objB == null) {
            objB = "";
        }
        sb6.append(ah0.b0.g(objB));
        m2.j("LiveSelfEnterBulletItem", sb6.toString(), null);
        Object objB2 = liveMsg.B();
        pp1 pp1Var = objB2 instanceof pp1 ? (pp1) objB2 : null;
        if (pp1Var != null) {
            if (pp1Var.getInteger(0) == 5) {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Rb(24, 1);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view = this.f269516a;
                if (view == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                view.setOnClickListener(d0.f269508d);
                View view2 = this.f269516a;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                view2.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.d0f));
            } else {
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Rb(24, 2);
                View view3 = this.f269516a;
                if (view3 == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                view3.setOnClickListener(e0.f269510d);
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveSelfEnterBulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view4 = this.f269516a;
                if (view4 == null) {
                    kotlin.jvm.internal.o.o("bulletContent");
                    throw null;
                }
                view4.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
            }
            TextView textView = this.f269517b;
            if (textView == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            textView.setText(pp1Var.getString(1));
        }
        TextView textView2 = this.f269517b;
        if (textView2 != null) {
            textView2.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
            return rootView;
        }
        kotlin.jvm.internal.o.o("bulletContentTv");
        throw null;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.dqy;
    }
}
