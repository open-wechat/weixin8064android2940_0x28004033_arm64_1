package com.tencent.mm.ui.conversation;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.autogen.mmdata.rpt.KFContactSessionSearchLogStruct;
import com.tencent.mm.plugin.fts.ui.FTSKefuBoxUI;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class da implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f194746d;

    public da(OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f194746d = openImKefuServiceConversationFmUI;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        Intent intent = new Intent(this.f194746d.getContext(), (Class<?>) FTSKefuBoxUI.class);
        intent.putExtra("box_search_type", 2);
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f194746d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(openImKefuServiceConversationFmUI, arrayList.toArray(), "com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI$initView$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        openImKefuServiceConversationFmUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(openImKefuServiceConversationFmUI, "com/tencent/mm/ui/conversation/OpenImKefuServiceConversationUI$OpenImKefuServiceConversationFmUI$initView$2", "onMenuItemClick", "(Landroid/view/MenuItem;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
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
