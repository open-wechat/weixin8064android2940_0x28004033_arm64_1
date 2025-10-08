package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes9.dex */
public final class r3 implements aw2.x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ JoinRoomExternalConfirmView f130873a;

    public r3(JoinRoomExternalConfirmView joinRoomExternalConfirmView) {
        this.f130873a = joinRoomExternalConfirmView;
    }

    @Override // aw2.x
    public void a(View view, Bitmap bitmap) {
        if (bitmap == null) {
            return;
        }
        JoinRoomExternalConfirmView joinRoomExternalConfirmView = this.f130873a;
        joinRoomExternalConfirmView.f130596f.f256141b.post(new q3(joinRoomExternalConfirmView, bitmap));
    }

    @Override // aw2.x
    public void b(String str, View view) {
    }
}
