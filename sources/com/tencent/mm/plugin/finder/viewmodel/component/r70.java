package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;

/* loaded from: classes2.dex */
public final class r70 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderThumbPlayerProxy f127640d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r70(FinderThumbPlayerProxy finderThumbPlayerProxy) {
        super(1);
        this.f127640d = finderThumbPlayerProxy;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xm2.o9 view = (xm2.o9) obj;
        kotlin.jvm.internal.o.g(view, "view");
        View videoView = view.getVideoView();
        FinderThumbPlayerProxy finderThumbPlayerProxy = this.f127640d;
        return Boolean.valueOf(finderThumbPlayerProxy == null || !kotlin.jvm.internal.o.b(videoView, finderThumbPlayerProxy));
    }
}
