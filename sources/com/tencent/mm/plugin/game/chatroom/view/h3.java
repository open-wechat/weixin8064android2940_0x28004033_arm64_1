package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class h3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i3 f130740d;

    public h3(i3 i3Var) {
        this.f130740d = i3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        i3 i3Var = this.f130740d;
        Iterator it = ((HashSet) i3Var.f130764i).iterator();
        while (it.hasNext()) {
            lu2.x xVar = (lu2.x) it.next();
            ChatroomMsgPack chatroomMsgPack = xVar.f300713m;
            if (chatroomMsgPack != null) {
                long j16 = chatroomMsgPack.seq;
                long j17 = i3Var.f130770r.C2;
                if (j16 == j17) {
                    xVar.R = j17;
                    xVar.q();
                    i3Var.f130770r.C2 = -1L;
                }
            }
        }
    }
}
