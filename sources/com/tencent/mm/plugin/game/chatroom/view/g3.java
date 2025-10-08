package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import com.tencent.mm.plugin.game.autogen.chatroom.MsgOptions;
import com.tencent.mm.plugin.game.autogen.chatroom.TopicInfo;
import java.util.List;

/* loaded from: classes9.dex */
public class g3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f130725d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TopicInfo f130726e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i3 f130727f;

    public g3(i3 i3Var, long j16, TopicInfo topicInfo) {
        this.f130727f = i3Var;
        this.f130725d = j16;
        this.f130726e = topicInfo;
    }

    @Override // java.lang.Runnable
    public void run() {
        i3 i3Var = this.f130727f;
        for (ChatroomMsgPack chatroomMsgPack : i3Var.f130760e) {
            if (chatroomMsgPack.seq == this.f130725d) {
                if (chatroomMsgPack.msg_options == null) {
                    chatroomMsgPack.msg_options = new MsgOptions();
                }
                chatroomMsgPack.msg_options.topic_info = this.f130726e;
                List list = i3Var.f130760e;
                list.set(list.indexOf(chatroomMsgPack), chatroomMsgPack);
                return;
            }
        }
    }
}
