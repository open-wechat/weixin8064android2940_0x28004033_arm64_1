package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.plugin.topstory.ui.widget.TopStoryTipsPopupWindow;

/* loaded from: classes6.dex */
public final class t1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TopStoryTipsPopupWindow f165102d;

    public t1(TopStoryTipsPopupWindow topStoryTipsPopupWindow) {
        this.f165102d = topStoryTipsPopupWindow;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f165102d.dismiss();
    }
}
