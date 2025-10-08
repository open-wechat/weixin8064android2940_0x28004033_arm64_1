package com.tencent.mm.plugin.announcement;

import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes7.dex */
public class b implements t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f70341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChatroomNoticeUI f70342b;

    public b(ChatroomNoticeUI chatroomNoticeUI, int i16) {
        this.f70342b = chatroomNoticeUI;
        this.f70341a = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        int i16 = ChatroomNoticeUI.f70316y0;
        ChatroomNoticeUI chatroomNoticeUI = this.f70342b;
        if (chatroomNoticeUI.Z) {
            chatroomNoticeUI.enableOptionMenu(true);
        } else {
            chatroomNoticeUI.enableOptionMenu(false);
        }
        chatroomNoticeUI.j7(this.f70341a == 5 ? 9 : 7);
    }
}
