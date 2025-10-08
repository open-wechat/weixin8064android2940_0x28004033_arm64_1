package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class ua implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveMoreOptionSettingUI f104782d;

    public ua(FinderLiveMoreOptionSettingUI finderLiveMoreOptionSettingUI) {
        this.f104782d = finderLiveMoreOptionSettingUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        FinderLiveMoreOptionSettingUI finderLiveMoreOptionSettingUI = this.f104782d;
        if (finderLiveMoreOptionSettingUI.getContext() instanceof MMActivity) {
            Intent intent2 = !(finderLiveMoreOptionSettingUI.getContext() instanceof Activity) ? intent : null;
            if (intent2 != null) {
                intent2.addFlags(268435456);
            }
            intent.setClassName(finderLiveMoreOptionSettingUI.getContext(), "com.tencent.mm.plugin.finder.feed.ui.FinderSettingGameRankUI");
            AppCompatActivity context = finderLiveMoreOptionSettingUI.getContext();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI$onCreate$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI$onCreate$3", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLiveMoreOptionSettingUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
