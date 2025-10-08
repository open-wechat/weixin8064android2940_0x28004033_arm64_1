package com.tencent.mm.ui.chatting.viewitems;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class kl extends ViewOutlineProvider {
    public kl(ChattingItemDyeingTemplate chattingItemDyeingTemplate) {
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), is4.a.h(com.tencent.mm.sdk.platformtools.a3.f181960a, R.dimen.f36457bh));
    }
}
