package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class tk0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderVisitorRoleChooserPlugin f108432d;

    public tk0(FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin) {
        this.f108432d = finderVisitorRoleChooserPlugin;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderVisitorRoleChooserPlugin$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin = this.f108432d;
        LiveBottomSheetPanel liveBottomSheetPanel = finderVisitorRoleChooserPlugin.f105890e;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        di5.l lVar = finderVisitorRoleChooserPlugin.f105893h;
        if (lVar != null) {
            finderVisitorRoleChooserPlugin.b(false);
            lVar.invoke(Integer.valueOf(k12.b.f285577e.u1().getInteger(4)));
            finderVisitorRoleChooserPlugin.f105893h = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderVisitorRoleChooserPlugin$initView$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
