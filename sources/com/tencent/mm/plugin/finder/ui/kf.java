package com.tencent.mm.plugin.finder.ui;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class kf implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderSettingDetailInfoUI f121758d;

    public kf(FinderSettingDetailInfoUI finderSettingDetailInfoUI) {
        this.f121758d = finderSettingDetailInfoUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/ui/FinderSettingDetailInfoUI$updateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderSettingDetailInfoUI finderSettingDetailInfoUI = this.f121758d;
        if (finderSettingDetailInfoUI.f121074m != null) {
            Intent intent = new Intent();
            b32.s1 s1Var = finderSettingDetailInfoUI.f121075n;
            kotlin.jvm.internal.o.d(s1Var);
            intent.putStringArrayListExtra("key_url_list", ph5.c0.d(s1Var.getAvatarUrl()));
            intent.putExtra("key_preview_avatar", true);
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).gc(finderSettingDetailInfoUI, intent);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/ui/FinderSettingDetailInfoUI$updateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
