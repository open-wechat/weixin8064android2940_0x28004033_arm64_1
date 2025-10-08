package com.tencent.mm.plugin.game.chatroom.view;

import android.graphics.Bitmap;

/* loaded from: classes9.dex */
public final class q3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JoinRoomExternalConfirmView f130866d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f130867e;

    public q3(JoinRoomExternalConfirmView joinRoomExternalConfirmView, Bitmap bitmap) {
        this.f130866d = joinRoomExternalConfirmView;
        this.f130867e = bitmap;
    }

    @Override // java.lang.Runnable
    public final void run() {
        JoinRoomExternalConfirmView joinRoomExternalConfirmView = this.f130866d;
        joinRoomExternalConfirmView.f130596f.f256141b.getLayoutParams().width = joinRoomExternalConfirmView.getWidth();
        joinRoomExternalConfirmView.f130596f.f256141b.getLayoutParams().height = joinRoomExternalConfirmView.getHeight();
        joinRoomExternalConfirmView.f130596f.f256141b.requestLayout();
        Bitmap bitmap = this.f130867e;
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        joinRoomExternalConfirmView.f130596f.f256141b.setImageBitmap(bitmap);
    }
}
