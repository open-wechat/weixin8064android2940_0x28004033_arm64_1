package com.tencent.mm.plugin.topstory.ui.home;

import com.tencent.mm.ui.widget.SwipeBackLayout;
import y45.t2;

/* loaded from: classes9.dex */
public class g implements t2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ TopStoryHomeAffinityUI f164989a;

    public g(TopStoryHomeAffinityUI topStoryHomeAffinityUI) {
        this.f164989a = topStoryHomeAffinityUI;
    }

    @Override // y45.t2
    public void a(int i16) {
        if (i16 == 1) {
            TopStoryHomeAffinityUI topStoryHomeAffinityUI = this.f164989a;
            tw4.f.c(topStoryHomeAffinityUI.getContext(), null);
            topStoryHomeAffinityUI.getSwipeBackLayout().d(true);
        }
    }

    @Override // y45.t2
    public void b(int i16, int i17, int i18, int i19, float f16) {
    }

    @Override // y45.t2
    public void c() {
        SwipeBackLayout swipeBackLayout = this.f164989a.getSwipeBackLayout();
        swipeBackLayout.post(new f(this, swipeBackLayout));
    }
}
