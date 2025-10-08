package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.plugin.fts.ui.FTSKefuBoxUI;
import com.tencent.mm.ui.conversation.AppBrandServiceConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class d implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppBrandServiceConversationUI.AppBrandServiceConversationFmUI f194723d;

    public d(AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI) {
        this.f194723d = appBrandServiceConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public boolean onMenuItemClick(MenuItem menuItem) {
        Intent intent = new Intent(this.f194723d.getContext(), (Class<?>) FTSKefuBoxUI.class);
        intent.putExtra("box_search_type", 1);
        AppBrandServiceConversationUI.AppBrandServiceConversationFmUI appBrandServiceConversationFmUI = this.f194723d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(appBrandServiceConversationFmUI, arrayList.toArray(), "com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        appBrandServiceConversationFmUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(appBrandServiceConversationFmUI, "com/tencent/mm/ui/conversation/AppBrandServiceConversationUI$AppBrandServiceConversationFmUI$1", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        KFContactSessionSearchLogStruct kFContactSessionSearchLogStruct = new KFContactSessionSearchLogStruct();
        kFContactSessionSearchLogStruct.q(ts2.j.f366824c);
        kFContactSessionSearchLogStruct.f55709d = 2L;
        kFContactSessionSearchLogStruct.f55710e = ts2.j.f366823b;
        kFContactSessionSearchLogStruct.p(ts2.j.f366825d);
        kFContactSessionSearchLogStruct.f55712g = ts2.j.f366826e;
        kFContactSessionSearchLogStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTSKefuBoxReporter", "report 29105 " + kFContactSessionSearchLogStruct.m(), null);
        return true;
    }
}
