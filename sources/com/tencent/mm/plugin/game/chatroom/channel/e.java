package com.tencent.mm.plugin.game.chatroom.channel;

import bu2.y;
import com.tencent.mm.game.report.g;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes9.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatChannelPage f130341d;

    public e(ChatChannelPage chatChannelPage) {
        this.f130341d = chatChannelPage;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatChannelPage chatChannelPage = this.f130341d;
        boolean z16 = y.f((MMActivity) chatChannelPage.f130317d) && y.g();
        chatChannelPage.f130322i.setVisibility(z16 ? 0 : 8);
        if (z16 && chatChannelPage.f130322i.getTag() == null) {
            chatChannelPage.f130322i.setTag(1);
            g.f64197a.g(20L, 1L, chatChannelPage.f130319f, chatChannelPage.f130318e, 0L, "", 0L, 0);
        }
    }
}
