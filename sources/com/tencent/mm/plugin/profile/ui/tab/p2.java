package com.tencent.mm.plugin.profile.ui.tab;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class p2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ v2 f145310d;

    public p2(v2 v2Var) {
        this.f145310d = v2Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFriend$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        v vVar = ((d0) this.f145310d.f145395c).f145184a;
        vVar.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "click friend also read", null);
        fg3.b bVar = new fg3.b();
        bVar.f229204a = 2102;
        bVar.f229205b = false;
        fg3.a.f229200a.a(bVar);
        Intent intent = new Intent();
        intent.putExtra("hide_option_menu", true);
        intent.putExtra("rawUrl", vVar.f145377p.f400831e.f399093m);
        intent.putExtra("useJs", true);
        intent.putExtra("geta8key_scene", 3);
        oq4.l.j(vVar.f145371g, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView$updateFriend$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
