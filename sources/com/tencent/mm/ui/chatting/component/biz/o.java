package com.tencent.mm.ui.chatting.component.biz;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes3.dex */
public class o extends ViewOutlineProvider {
    public o(a aVar) {
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), is4.a.b(view.getContext(), 114) >> 1);
    }
}
