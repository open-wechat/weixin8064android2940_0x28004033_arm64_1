package rk2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.search.ui.FinderSearchBaseUI;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k implements View.OnTouchListener {

    /* renamed from: d */
    public final /* synthetic */ FinderSearchBaseUI f346762d;

    public k(FinderSearchBaseUI finderSearchBaseUI) {
        this.f346762d = finderSearchBaseUI;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        FinderSearchBaseUI finderSearchBaseUI = this.f346762d;
        finderSearchBaseUI.W6().getFtsEditText().d();
        finderSearchBaseUI.hideVKB();
        ie0.a.i(false, this, "com/tencent/mm/plugin/finder/search/ui/FinderSearchBaseUI$initContentView$2", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
