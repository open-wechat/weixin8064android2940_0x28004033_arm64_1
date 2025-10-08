package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.autogen.events.NotifyNewMsgEvent;
import com.tencent.mm.plugin.game.autogen.chatroom.ChatroomMsgPack;

/* loaded from: classes9.dex */
public class e3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f130691d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f130692e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f130693f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i3 f130694g;

    public e3(i3 i3Var, int i16, boolean z16, boolean z17) {
        this.f130694g = i3Var;
        this.f130691d = i16;
        this.f130692e = z16;
        this.f130693f = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        i3 i3Var = this.f130694g;
        long j16 = this.f130691d == 1 ? i3Var.f130770r.f130565m2 : i3Var.f130770r.D2;
        if (j16 > 0) {
            int i16 = 0;
            if (i3Var.f130770r.f130577y2.size() > 0) {
                for (int size = i3Var.f130770r.f130577y2.size() - 1; size >= 0 && ((ChatroomMsgPack) i3Var.f130770r.f130577y2.get(size)).seq > j16 && !i3.v(i3Var, (ChatroomMsgPack) i3Var.f130770r.f130577y2.get(size)); size--) {
                    i16++;
                }
            } else {
                if (i3Var.f130760e.size() <= 0) {
                    return;
                }
                for (int size2 = i3Var.f130760e.size() - 1; size2 >= 0 && ((ChatroomMsgPack) i3Var.f130760e.get(size2)).seq > j16 && !i3.v(i3Var, (ChatroomMsgPack) i3Var.f130760e.get(size2)); size2--) {
                    i16++;
                }
            }
            if (this.f130692e) {
                NotifyNewMsgEvent notifyNewMsgEvent = new NotifyNewMsgEvent();
                notifyNewMsgEvent.f51896g.f214381a = i16;
                notifyNewMsgEvent.e();
            }
            if (this.f130693f) {
                GameChatListView.l1(i3Var.f130770r, i16);
            }
        }
    }
}
