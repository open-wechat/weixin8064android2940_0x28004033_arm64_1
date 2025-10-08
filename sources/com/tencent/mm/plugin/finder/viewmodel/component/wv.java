package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class wv implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f128227d;

    public wv(Context context) {
        this.f128227d = context;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/viewmodel/component/FinderPrivateMsgSecurityRemindApi$showSecurityRemindHalfIfNeeded$bm$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", "https://support.weixin.qq.com/cgi-bin/mmsupportacctnodeweb-bin/pages/egQdjE6IEL6Ss12z");
        oq4.l.j(this.f128227d, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/viewmodel/component/FinderPrivateMsgSecurityRemindApi$showSecurityRemindHalfIfNeeded$bm$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
