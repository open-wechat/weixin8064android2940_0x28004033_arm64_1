package com.tencent.mm.plugin.finder.view;

import android.widget.FrameLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class wn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125284d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f125284d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        FrameLayout frameLayout = new FrameLayout(this.f125284d.getContext());
        frameLayout.setBackground(frameLayout.getContext().getResources().getDrawable(R.drawable.f38342cz2));
        frameLayout.setVisibility(4);
        return frameLayout;
    }
}
