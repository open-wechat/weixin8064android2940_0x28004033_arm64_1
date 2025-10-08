package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l3 f108790d;

    public w2(l3 l3Var) {
        this.f108790d = l3Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$showBottomLink$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", rg0.j1.u().d().v(com.tencent.mm.storage.y2.USERINFO_HELP_AND_FEEDBACK_ENTRY_URL_STRING_SYNC, ""));
        intent.putExtra("convertActivityFromTranslucent", true);
        oq4.l.j(this.f108790d.f3734d.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/plugin/FinderLiveAnchorAfterPlugin$showBottomLink$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
