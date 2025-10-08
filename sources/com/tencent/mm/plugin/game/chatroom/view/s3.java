package com.tencent.mm.plugin.game.chatroom.view;

import com.tencent.mm.plugin.game.autogen.chatroom.BackgroundInfo;

/* loaded from: classes9.dex */
public final class s3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BackgroundInfo f130877d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ JoinRoomExternalConfirmView f130878e;

    public s3(BackgroundInfo backgroundInfo, JoinRoomExternalConfirmView joinRoomExternalConfirmView) {
        this.f130877d = backgroundInfo;
        this.f130878e = joinRoomExternalConfirmView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aw2.y.a().e(null, this.f130877d.background_url, null, new r3(this.f130878e));
    }
}
