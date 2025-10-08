package com.tencent.mm.plugin.announcement;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ChatroomNoticeUI f70355d;

    public h(ChatroomNoticeUI chatroomNoticeUI) {
        this.f70355d = chatroomNoticeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomNoticeUI chatroomNoticeUI = this.f70355d;
        ChatroomNoticeUI.e7(chatroomNoticeUI);
        chatroomNoticeUI.enableOptionMenu(0, true);
        chatroomNoticeUI.Z = true;
    }
}
