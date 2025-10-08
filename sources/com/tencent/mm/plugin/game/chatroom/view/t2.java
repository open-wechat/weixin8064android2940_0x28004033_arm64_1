package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.autogen.events.NewUserNoticeEvent;
import dl.gl;

/* loaded from: classes9.dex */
public class t2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f130893d;

    public t2(u2 u2Var, String str) {
        this.f130893d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        NewUserNoticeEvent newUserNoticeEvent = new NewUserNoticeEvent();
        gl glVar = newUserNoticeEvent.f51881g;
        glVar.f212937a = 3;
        glVar.f212939c = this.f130893d;
        newUserNoticeEvent.e();
    }
}
