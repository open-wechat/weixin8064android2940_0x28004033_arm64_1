package com.tencent.mm.ui;

import android.view.View;

/* loaded from: classes7.dex */
public class ki implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f195884d;

    /* renamed from: e */
    public final /* synthetic */ SingleChatInfoUI f195885e;

    public ki(SingleChatInfoUI singleChatInfoUI, int i16) {
        this.f195885e = singleChatInfoUI;
        this.f195884d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        SingleChatInfoUI singleChatInfoUI = this.f195885e;
        View viewX = ((com.tencent.mm.ui.base.preference.b) singleChatInfoUI.f185480e).x(this.f195884d, singleChatInfoUI.getListView());
        if (viewX != null) {
            h15.a.a(singleChatInfoUI.getContext(), viewX);
        }
    }
}
