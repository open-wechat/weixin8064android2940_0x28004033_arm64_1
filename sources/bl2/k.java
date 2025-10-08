package bl2;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.finder.shortcuts.FinderShortcutsDrawer;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes2.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderShortcutsDrawer f16925d;

    public k(FinderShortcutsDrawer finderShortcutsDrawer) {
        this.f16925d = finderShortcutsDrawer;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        boolean z16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (z16) {
            ie0.a.h(this, "com/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i16 = FinderShortcutsDrawer.f118925z;
        FinderShortcutsDrawer finderShortcutsDrawer = this.f16925d;
        finderShortcutsDrawer.getClass();
        bv4.m mVarC = n0.c(p.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        Context context = finderShortcutsDrawer.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ((p) mVarC).aa(context, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/shortcuts/FinderShortcutsDrawer$initView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
