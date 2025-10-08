package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class fo extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ HorizontalVideoSeekBarLayout f124213d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fo(HorizontalVideoSeekBarLayout horizontalVideoSeekBarLayout) {
        super(0);
        this.f124213d = horizontalVideoSeekBarLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f124213d.getContentView().findViewById(R.id.kx4);
    }
}
