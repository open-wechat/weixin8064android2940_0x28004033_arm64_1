package com.tencent.mm.plugin.game.chatroom.channel;

import android.view.View;
import com.tencent.mm.game.report.g;
import com.tencent.mm.ui.widget.dialog.o3;
import eu2.h;
import java.util.ArrayList;
import rg0.j1;

/* loaded from: classes9.dex */
public class b implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatChannelPage f130338d;

    public b(ChatChannelPage chatChannelPage) {
        this.f130338d = chatChannelPage;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/channel/ChatChannelPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.game.report.f fVar = g.f64197a;
        ChatChannelPage chatChannelPage = this.f130338d;
        fVar.g(20L, 2L, chatChannelPage.f130319f, chatChannelPage.f130318e, 0L, "", 0L, 0);
        if (!chatChannelPage.f130330t) {
            chatChannelPage.f130330t = true;
            j1.d().g(new h(null, "", "", 2, 19527));
            chatChannelPage.f130329s = new o3(chatChannelPage.f130317d, 0, 0, true, true);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/channel/ChatChannelPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
