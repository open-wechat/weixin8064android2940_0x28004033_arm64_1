package com.tencent.mm.chatroom.ui;

import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public class c6 extends com.tencent.xweb.s0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RoomAnnouncementUI f61167a;

    public c6(RoomAnnouncementUI roomAnnouncementUI) {
        this.f61167a = roomAnnouncementUI;
    }

    @Override // com.tencent.xweb.s0
    public boolean i(WebView webView, String str, String str2, com.tencent.xweb.z zVar) {
        tw4.e1.s(this.f61167a, str2, null, new b6(this));
        zVar.a();
        return true;
    }
}
