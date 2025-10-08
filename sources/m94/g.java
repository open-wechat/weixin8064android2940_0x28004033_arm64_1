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
public final class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LiteAppCenter.ILiteAppUICallback f303650d;

    public g(LiteAppCenter.ILiteAppUICallback iLiteAppUICallback) {
        this.f303650d = iLiteAppUICallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        g0 g0Var = (g0) n0.c(g0.class);
        View rootView = ((WxaLiteAppBaseView) this.f303650d).getRootView();
        ((h0) g0Var).getClass();
        View viewFindViewById = rootView.findViewById(R.id.og_);
        if (viewFindViewById != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/feature/topstory/TopStoryUIService", "hideNavBarShadow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/feature/topstory/TopStoryUIService", "hideNavBarShadow", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }
}
