package com.tencent.mm.chatroom.ui;

import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class d6 extends com.tencent.xweb.h1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RoomAnnouncementUI f61200a;

    public d6(RoomAnnouncementUI roomAnnouncementUI) {
        this.f61200a = roomAnnouncementUI;
    }

    @Override // com.tencent.xweb.h1
    public boolean C(WebView webView, String str) {
        if (!str.equals("weixin://chatroom/upgradeagree")) {
            return false;
        }
        RoomAnnouncementUI roomAnnouncementUI = this.f61200a;
        u7.a(roomAnnouncementUI, roomAnnouncementUI.f60905g, roomAnnouncementUI.f60904f);
        return true;
    }
}
