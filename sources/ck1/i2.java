package ck1;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.brandservice.ui.SearchOrRecommendBizUI;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class i2 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SearchOrRecommendBizUI f24483d;

    public i2(SearchOrRecommendBizUI searchOrRecommendBizUI) {
        this.f24483d = searchOrRecommendBizUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/brandservice/ui/SearchOrRecommendBizUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        SearchOrRecommendBizUI searchOrRecommendBizUI = this.f24483d;
        searchOrRecommendBizUI.f88609g.clearFocus();
        searchOrRecommendBizUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/brandservice/ui/SearchOrRecommendBizUI$4", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
