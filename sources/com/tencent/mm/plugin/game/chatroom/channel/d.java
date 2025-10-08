package com.tencent.mm.plugin.game.chatroom.channel;

import android.content.res.Resources;
import com.tencent.mm.game.report.g;
import com.tencent.mm.plugin.game.autogen.chatroom.Channel;
import com.tencent.mm.sdk.platformtools.m2;
import ea.i;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class d implements ea.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatChannelPage f130340d;

    public d(ChatChannelPage chatChannelPage) {
        this.f130340d = chatChannelPage;
    }

    @Override // ea.c
    public void W1(i iVar) {
    }

    @Override // ea.c
    public void j1(i iVar) throws JSONException, Resources.NotFoundException {
        String str;
        m2.j("GameChatRoom.ChatChannelPage", "select tab:%d", Integer.valueOf(iVar.f219939e));
        ChatChannelPage chatChannelPage = this.f130340d;
        chatChannelPage.mViewPager.setCurrentItem(iVar.f219939e);
        ChatChannelPage.b(chatChannelPage, iVar, true);
        ChatChannelFragment chatChannelFragment = (ChatChannelFragment) chatChannelPage.f130323m.getItem(iVar.f219939e);
        if (chatChannelPage.f130324n != null && chatChannelFragment != null) {
            Channel channel = chatChannelFragment.f130303g;
            if (channel.read_only) {
                str = channel.cant_send_reason;
            } else {
                if (channel.channel_id == 0) {
                    str = "";
                } else {
                    str = "# " + chatChannelFragment.f130303g.name;
                }
            }
            chatChannelPage.f130324n.a(!chatChannelFragment.f130303g.read_only, str);
            Channel channel2 = chatChannelFragment.f130303g;
            chatChannelPage.f130324n.b(!(channel2.channel_id == 0), channel2, false);
        }
        chatChannelPage.f130325o = chatChannelFragment.f130303g.channel_id;
        if (!chatChannelPage.f130326p) {
            g.f64197a.o(iVar.f219935a instanceof Integer ? ((Integer) r0).intValue() : 1, 2L, chatChannelPage.f130319f, chatChannelPage.f130318e, chatChannelPage.f130325o);
        }
        chatChannelPage.f130326p = false;
    }

    @Override // ea.c
    public void m2(i iVar) {
        ChatChannelPage.b(this.f130340d, iVar, false);
    }
}
