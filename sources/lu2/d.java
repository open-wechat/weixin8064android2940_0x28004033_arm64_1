package lu2;

import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.chatroom.view.GameChatEmojiView;

/* loaded from: classes9.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ e f300626d;

    /* renamed from: e */
    public final /* synthetic */ IEmojiInfo f300627e;

    /* renamed from: f */
    public final /* synthetic */ ChatroomMsgPack f300628f;

    public d(e eVar, IEmojiInfo iEmojiInfo, ChatroomMsgPack chatroomMsgPack) {
        this.f300626d = eVar;
        this.f300627e = iEmojiInfo;
        this.f300628f = chatroomMsgPack;
    }

    @Override // java.lang.Runnable
    public final void run() {
        GameChatEmojiView gameChatEmojiView = this.f300626d.f300634p0;
        if (gameChatEmojiView != null) {
            ChatroomMsgPack chatroomMsgPack = this.f300628f;
            long j16 = chatroomMsgPack.seq;
            IEmojiInfo iEmojiInfo = this.f300627e;
            gameChatEmojiView.b(iEmojiInfo, j16, iEmojiInfo.k() && v55.s0.d(chatroomMsgPack.seq, chatroomMsgPack.from_username));
        }
    }
}
