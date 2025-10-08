package com.tencent.mm.plugin.finder.live.plugin;

import android.view.View;
import com.tencent.mm.ui.widget.LiveBottomSheetPanel;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sk0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderVisitorRoleChooserPlugin f108294d;

    public sk0(FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin) {
        this.f108294d = finderVisitorRoleChooserPlugin;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderVisitorRoleChooserPlugin$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderVisitorRoleChooserPlugin finderVisitorRoleChooserPlugin = this.f108294d;
        LiveBottomSheetPanel liveBottomSheetPanel = finderVisitorRoleChooserPlugin.f105890e;
        if (liveBottomSheetPanel != null) {
            LiveBottomSheetPanel.b(liveBottomSheetPanel, null, 1, null);
        }
        di5.l lVar = finderVisitorRoleChooserPlugin.f105893h;
        if (lVar != null) {
            int integer = k12.b.f285577e.u1().getInteger(4);
            finderVisitorRoleChooserPlugin.b(false);
            lVar.invoke(Integer.valueOf(integer));
            finderVisitorRoleChooserPlugin.f105893h = null;
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderVisitorRoleChooserPlugin$initView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
