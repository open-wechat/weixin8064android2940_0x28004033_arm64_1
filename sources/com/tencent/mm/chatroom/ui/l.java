package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nt0.y7 f61347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61348e;

    public l(ChatroomInfoUI chatroomInfoUI, nt0.y7 y7Var) {
        this.f61348e = chatroomInfoUI;
        this.f61347d = y7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ((nt0.w6) nt0.x7.a()).a(this.f61348e.G.field_chatroomname, "", this.f61347d);
    }

    public String toString() {
        return super.toString() + "|getContactCallBack2";
    }
}
