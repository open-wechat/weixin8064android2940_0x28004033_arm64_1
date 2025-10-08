package com.tencent.mm.plugin.announcement;

import androidx.core.widget.NestedScrollView;

/* loaded from: classes7.dex */
public class f implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NestedScrollView f70350d;

    /* renamed from: e */
    public final /* synthetic */ ChatroomNoticeUI f70351e;

    public f(ChatroomNoticeUI chatroomNoticeUI, NestedScrollView nestedScrollView) {
        this.f70351e = chatroomNoticeUI;
        this.f70350d = nestedScrollView;
    }

    @Override // java.lang.Runnable
    public void run() {
        ChatroomNoticeUI chatroomNoticeUI = this.f70351e;
        chatroomNoticeUI.P.setVisibility(8);
        this.f70350d.setScrollY(0);
        chatroomNoticeUI.X = true;
        chatroomNoticeUI.a7(true);
    }
}
