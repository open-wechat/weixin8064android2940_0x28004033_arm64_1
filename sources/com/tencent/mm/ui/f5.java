package com.tencent.mm.ui;

import android.graphics.Bitmap;
import android.view.View;
import com.tencent.mm.autogen.events.GameMsgDownloadImgEvent;

/* loaded from: classes9.dex */
public class f5 implements xu0.k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GameMsgDownloadImgEvent f195459a;

    public f5(FindMoreFriendsUI findMoreFriendsUI, GameMsgDownloadImgEvent gameMsgDownloadImgEvent) {
        this.f195459a = gameMsgDownloadImgEvent;
    }

    @Override // xu0.k
    public void a(String str, View view, Bitmap bitmap, Object... objArr) {
        GameMsgDownloadImgEvent gameMsgDownloadImgEvent = this.f195459a;
        dl.te teVar = gameMsgDownloadImgEvent.f51712g;
        teVar.f214156a = 2;
        teVar.f214157b = str;
        gameMsgDownloadImgEvent.e();
    }
}
