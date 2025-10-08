package com.tencent.mm.plugin.announcement;

/* loaded from: classes7.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f70364d;

    public m(n nVar) {
        this.f70364d = nVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        n nVar = this.f70364d;
        nVar.f70366a.setResult(0);
        nVar.f70366a.finish();
        ChatroomNoticeUI chatroomNoticeUI = nVar.f70366a;
        int i16 = ChatroomNoticeUI.f70316y0;
        chatroomNoticeUI.j7(11);
    }
}
