package com.tencent.mm.plugin.fts.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FTSAddFriendUI f129801d;

    public l(FTSAddFriendUI fTSAddFriendUI) {
        this.f129801d = fTSAddFriendUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/fts/ui/FTSAddFriendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f129801d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/fts/ui/FTSAddFriendUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
