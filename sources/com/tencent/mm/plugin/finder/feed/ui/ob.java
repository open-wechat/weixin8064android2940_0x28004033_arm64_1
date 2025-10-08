package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class ob implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderLivePostSelectContactUI f104589d;

    public ob(FinderLivePostSelectContactUI finderLivePostSelectContactUI) {
        this.f104589d = finderLivePostSelectContactUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws ClassNotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSelectContactUI$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLivePostSelectContactUI.P;
        FinderLivePostSelectContactUI finderLivePostSelectContactUI = this.f104589d;
        finderLivePostSelectContactUI.getClass();
        Intent intent = new Intent();
        intent.setClassName(finderLivePostSelectContactUI, "com.tencent.mm.ui.contact.SelectContactUI");
        intent.putExtra("list_type", 1);
        intent.putExtra("titile", finderLivePostSelectContactUI.getString(R.string.eol));
        intent.putExtra("without_openim", true);
        com.tencent.mm.ui.contact.h5.e();
        intent.putExtra("list_attr", com.tencent.mm.ui.contact.h5.g(com.tencent.mm.ui.contact.h5.f193827c & (-16777217), 131072));
        intent.putExtra("already_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(finderLivePostSelectContactUI.H, ","));
        int i17 = finderLivePostSelectContactUI.f103612J;
        if (i17 <= 0) {
            i17 = 500;
        }
        intent.putExtra("max_limit_num", i17);
        intent.putExtra("Forbid_SelectChatRoom", true);
        intent.putExtra("always_select_contact", com.tencent.mm.sdk.platformtools.x8.c1(finderLivePostSelectContactUI.M, ","));
        finderLivePostSelectContactUI.startActivityForResult(intent, 2);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/FinderLivePostSelectContactUI$initView$1$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
