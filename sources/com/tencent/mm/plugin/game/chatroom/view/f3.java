package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import com.tencent.mm.plugin.game.autogen.chatroom.VoteInfo;
import java.util.List;

/* loaded from: classes9.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f130702d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ VoteInfo f130703e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i3 f130704f;

    public f3(i3 i3Var, long j16, VoteInfo voteInfo) {
        this.f130704f = i3Var;
        this.f130702d = j16;
        this.f130703e = voteInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        i3 i3Var = this.f130704f;
        for (ChatroomMsgPack chatroomMsgPack : i3Var.f130760e) {
            if (chatroomMsgPack.seq == this.f130702d) {
                if (chatroomMsgPack.msg_options == null) {
                    chatroomMsgPack.msg_options = new MsgOptions();
                }
                chatroomMsgPack.msg_options.vote_info = this.f130703e;
                List list = i3Var.f130760e;
                list.set(list.indexOf(chatroomMsgPack), chatroomMsgPack);
                return;
            }
        }
    }
}
