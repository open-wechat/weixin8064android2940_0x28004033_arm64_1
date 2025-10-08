package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class ta implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMoreOptionSettingUI f104751d;

    public ta(FinderLiveMoreOptionSettingUI finderLiveMoreOptionSettingUI) {
        this.f104751d = finderLiveMoreOptionSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderLiveMoreOptionSettingUI finderLiveMoreOptionSettingUI = this.f104751d;
        if (finderLiveMoreOptionSettingUI.getContext() instanceof MMActivity) {
            Intent intent2 = !(finderLiveMoreOptionSettingUI.getContext() instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.putExtra("KEY_CAN_MODEI_ALIAS", true);
            intent.putExtra("KEY_SOURCE", 2);
            intent.putExtra("KEY_IS_FROM_SETTING", true);
            intent.setClassName(finderLiveMoreOptionSettingUI.getContext(), "com.tencent.mm.plugin.finder.feed.ui.FinderSelectIdentityUI");
            finderLiveMoreOptionSettingUI.getContext().startActivityForResult(intent, 1001);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
