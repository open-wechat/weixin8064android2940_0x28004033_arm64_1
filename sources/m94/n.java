package m94;

import android.view.View;
import bv4.n0;
import com.tencent.liteapp.ui.WxaLiteAppBaseView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import java.util.ArrayList;
import java.util.Collections;
import wa0.h0;
import xa0.g0;

/* loaded from: classes.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.ILiteAppUICallback f303655d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f303656e;

    public n(LiteAppCenter.ILiteAppUICallback iLiteAppUICallback, int i16) {
        this.f303655d = iLiteAppUICallback;
        this.f303656e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final View viewFindViewById;
        g0 g0Var = (g0) n0.c(g0.class);
        final View view = (View) this.f303655d;
        final h0 h0Var = (h0) g0Var;
        h0Var.getClass();
        if (view.getRootView() == null || (viewFindViewById = view.getRootView().findViewById(R.id.og_)) == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(this.f303656e);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/feature/topstory/TopStoryUIService", "showNavBarShadow", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/feature/topstory/TopStoryUIService", "showNavBarShadow", "(Landroid/view/View;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: wa0.h0$$b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                View view3 = viewFindViewById;
                h0 h0Var2 = h0Var;
                h0Var2.getClass();
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(view3);
                View view4 = view;
                arrayList2.add(view4);
                arrayList2.add(view2);
                Object[] array = arrayList2.toArray();
                arrayList2.clear();
                ie0.a.b("com/tencent/mm/feature/topstory/TopStoryUIService", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", h0Var2, array);
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/feature/topstory/TopStoryUIService", "lambda$showNavBarShadow$0", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(view3, "com/tencent/mm/feature/topstory/TopStoryUIService", "lambda$showNavBarShadow$0", "(Landroid/view/View;Landroid/view/View;Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                if (view4 instanceof WxaLiteAppBaseView) {
                    h0Var2.sa(((WxaLiteAppBaseView) view4).getAppUuid(), "onNavBarShadowManuallyHidden", null);
                }
                ie0.a.h(h0Var2, "com/tencent/mm/feature/topstory/TopStoryUIService", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            }
        });
    }
}
