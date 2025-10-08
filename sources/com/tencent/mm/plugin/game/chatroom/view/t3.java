package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.autogen.events.ChatRoomJoinOrQuitEvent;
import com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView;

/* loaded from: classes9.dex */
public class t3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatRoomJoinOrQuitEvent f130894d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MyChatRoomListView.AnonymousClass2 f130895e;

    public t3(MyChatRoomListView.AnonymousClass2 anonymousClass2, ChatRoomJoinOrQuitEvent chatRoomJoinOrQuitEvent) {
        this.f130895e = anonymousClass2;
        this.f130894d = chatRoomJoinOrQuitEvent;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0036, code lost:
    
        r1 = r0.f130939d;
        ((java.util.concurrent.CopyOnWriteArrayList) r1).remove(((java.util.concurrent.CopyOnWriteArrayList) r1).get(r2));
        r0.notifyItemRemoved(r2);
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() {
        /*
            r5 = this;
            com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView$2 r0 = r5.f130895e
            com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView r0 = com.tencent.mm.plugin.game.chatroom.view.MyChatRoomListView.this
            com.tencent.mm.plugin.game.chatroom.view.x3 r0 = r0.Z1
            com.tencent.mm.autogen.events.ChatRoomJoinOrQuitEvent r1 = r5.f130894d
            dl.c2 r1 = r1.f51384g
            java.lang.String r1 = r1.f212459b
            monitor-enter(r0)
            r2 = 0
        Le:
            java.util.List r3 = r0.f130939d     // Catch: java.lang.Throwable -> L4d
            java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3     // Catch: java.lang.Throwable -> L4d
            int r3 = r3.size()     // Catch: java.lang.Throwable -> L4d
            if (r2 >= r3) goto L4b
            java.util.List r3 = r0.f130939d     // Catch: java.lang.Throwable -> L4d
            java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L4d
            fu2.a r3 = (fu2.a) r3     // Catch: java.lang.Throwable -> L4d
            com.tencent.mm.plugin.game.autogen.chatroom.ChatroomData r3 = com.tencent.mm.plugin.game.chatroom.view.j1.b(r3)     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L48
            java.lang.String r3 = r3.chatroom_name     // Catch: java.lang.Throwable -> L4d
            boolean r4 = com.tencent.mm.sdk.platformtools.x8.f182599a     // Catch: java.lang.Throwable -> L4d
            if (r3 != 0) goto L30
            java.lang.String r3 = ""
        L30:
            boolean r3 = r3.equals(r1)     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L48
            java.util.List r1 = r0.f130939d     // Catch: java.lang.Throwable -> L4d
            r3 = r1
            java.util.concurrent.CopyOnWriteArrayList r3 = (java.util.concurrent.CopyOnWriteArrayList) r3     // Catch: java.lang.Throwable -> L4d
            java.lang.Object r3 = r3.get(r2)     // Catch: java.lang.Throwable -> L4d
            java.util.concurrent.CopyOnWriteArrayList r1 = (java.util.concurrent.CopyOnWriteArrayList) r1     // Catch: java.lang.Throwable -> L4d
            r1.remove(r3)     // Catch: java.lang.Throwable -> L4d
            r0.notifyItemRemoved(r2)     // Catch: java.lang.Throwable -> L4d
            goto L4b
        L48:
            int r2 = r2 + 1
            goto Le
        L4b:
            monitor-exit(r0)
            return
        L4d:
            r1 = move-exception
            monitor-exit(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.game.chatroom.view.t3.run():void");
    }
}
