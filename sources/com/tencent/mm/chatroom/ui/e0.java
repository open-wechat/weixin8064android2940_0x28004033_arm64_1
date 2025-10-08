package com.tencent.mm.chatroom.ui;

import com.tencent.mm.chatroom.ui.ChatroomInfoUI;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI.AnonymousClass3 f61208d;

    public e0(ChatroomInfoUI.AnonymousClass3 anonymousClass3) {
        this.f61208d = anonymousClass3;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomInfoUI.AnonymousClass3 anonymousClass3 = this.f61208d;
        ChatroomInfoUI chatroomInfoUI = ChatroomInfoUI.this;
        chatroomInfoUI.f60765g = true;
        chatroomInfoUI.d7();
        ChatroomInfoUI chatroomInfoUI2 = ChatroomInfoUI.this;
        if (chatroomInfoUI2.f60775t != null) {
            chatroomInfoUI2.f60767i = chatroomInfoUI2.getPreferenceScreen();
            ChatroomInfoUI chatroomInfoUI3 = ChatroomInfoUI.this;
            ((com.tencent.mm.ui.base.preference.h0) chatroomInfoUI3.f60767i).v(chatroomInfoUI3.f60775t);
            zw.f fVar = ChatroomInfoUI.this.f60775t.L;
            if (fVar != null) {
                ((xp4.t1) fVar).f426124k = true;
                Iterator it = ((xp4.t1) fVar).f426117d.values().iterator();
                while (it.hasNext()) {
                    ((com.tencent.mm.ui.base.preference.h0) ChatroomInfoUI.this.f60767i).v((Preference) it.next());
                }
            }
        }
    }
}
