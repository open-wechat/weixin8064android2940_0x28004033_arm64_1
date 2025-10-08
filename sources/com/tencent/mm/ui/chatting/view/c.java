package com.tencent.mm.ui.chatting.view;

import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ChattingAvatarImageView f190329d;

    public c(ChattingAvatarImageView chattingAvatarImageView) {
        this.f190329d = chattingAvatarImageView;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        int[] iArr = new int[2];
        this.f190329d.getLocationOnScreen(iArr);
        int dimensionPixelSize = a3.f181964e.getDimensionPixelSize(R.dimen.dv);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        layoutParams.rightMargin = dimensionPixelSize;
        layoutParams.leftMargin = dimensionPixelSize;
        ChattingAvatarImageView chattingAvatarImageView = this.f190329d;
        int i16 = ChattingAvatarImageView.f190272p;
        View contentView = chattingAvatarImageView.f144093i.getContentView();
        contentView.measure(0, 0);
        boolean z16 = iArr[0] > lk.e(this.f190329d.getContext(), R.dimen.ci);
        if (iArr[1] < nk.a(this.f190329d.getContext()) + nk.h(this.f190329d.getContext()) + contentView.getMeasuredHeight()) {
            ChattingAvatarImageView chattingAvatarImageView2 = this.f190329d;
            chattingAvatarImageView2.f190274n = true;
            chattingAvatarImageView2.f144093i.a(chattingAvatarImageView2, 0, 2, layoutParams, z16, true, false);
        } else {
            ChattingAvatarImageView chattingAvatarImageView3 = this.f190329d;
            chattingAvatarImageView3.f190274n = false;
            chattingAvatarImageView3.f144093i.a(chattingAvatarImageView3, 0, 1, layoutParams, z16, true, false);
        }
        this.f190329d.post(new b(this, iArr));
    }
}
