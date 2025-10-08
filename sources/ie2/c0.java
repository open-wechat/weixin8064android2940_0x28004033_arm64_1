package ie2;

import android.content.Context;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.pa;
import java.util.ArrayList;
import java.util.Collections;
import qb2.fd;
import wq4.tc1;

/* loaded from: classes3.dex */
public final class c0 implements c {

    /* renamed from: a, reason: collision with root package name */
    public View f269505a;

    /* renamed from: b, reason: collision with root package name */
    public TextView f269506b;

    @Override // ie2.c
    public Integer b() {
        return Integer.valueOf(R.id.b1u);
    }

    @Override // ie2.c
    public View c(View rootView, fd liveMsg, he2.o0 widget) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(liveMsg, "liveMsg");
        kotlin.jvm.internal.o.g(widget, "widget");
        View viewFindViewById = rootView.findViewById(R.id.f41135er2);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f269505a = viewFindViewById;
        View viewFindViewById2 = rootView.findViewById(R.id.b1u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById2;
        this.f269506b = textView;
        textView.setTextColor(rootView.getContext().getResources().getColor(R.color.f36366ab0));
        View view = this.f269505a;
        if (view == null) {
            kotlin.jvm.internal.o.o("bulletContent");
            throw null;
        }
        view.setBackground(a3.f181960a.getResources().getDrawable(R.drawable.a1k));
        View viewFindViewById3 = rootView.findViewById(R.id.f40211b23);
        if (viewFindViewById3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeV2BulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/finder/live/widget/bulletcommet/item/LiveLikeV2BulletItem", "getView", "(Landroid/view/View;Lcom/tencent/mm/plugin/finder/live/model/IFinderLiveMsg;Lcom/tencent/mm/plugin/finder/live/widget/bulletcommet/FinderLiveBulletCommentWidgetNew;)Landroid/view/View;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        bv4.m mVarC = bv4.n0.c(pa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pa paVar = (pa) mVarC;
        Context context = rootView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        TextView textView2 = this.f269506b;
        if (textView2 == null) {
            kotlin.jvm.internal.o.o("bulletContentTv");
            throw null;
        }
        TextPaint paint = textView2.getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        String strI = liveMsg.i();
        if (strI == null) {
            strI = "";
        }
        String string = pa.Ub(paVar, context, paint, strI, 0, 8, null).toString();
        Object objB = liveMsg.B();
        if (objB != null && (objB instanceof tc1)) {
            String str = string + ' ' + ((tc1) objB).getString(1);
            TextView textView3 = this.f269506b;
            if (textView3 == null) {
                kotlin.jvm.internal.o.o("bulletContentTv");
                throw null;
            }
            textView3.setText(str);
            he2.l.f260848a.c(2, false);
            m2.j("LiveLikeV2BulletItem", "show bullet: " + str, null);
        }
        return rootView;
    }

    @Override // ie2.c
    public int getLayoutId() {
        return R.layout.dex;
    }
}
