package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class sk implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final sk f127772d = new sk();

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$setSearchEntranceClick$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        Context context = view.getContext();
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmfindersupport-bin/newreadtemplate?t=page/outer_page/switch_recommendation");
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        oq4.l.j(context, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeActionBarUIC$setSearchEntranceClick$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
