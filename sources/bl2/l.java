package bl2;

import android.view.View;
import com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.drawer.RecyclerViewDrawer;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderShortcutsDrawer f16926d;

    public l(FinderShortcutsDrawer finderShortcutsDrawer) {
        this.f16926d = finderShortcutsDrawer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        FinderShortcutsDrawer finderShortcutsDrawer = this.f16926d;
        finderShortcutsDrawer.getClass();
        RecyclerViewDrawer.o(finderShortcutsDrawer, false, 1, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
