package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class xn extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f125347d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xn(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f125347d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f125347d.getSeekTimeLayout().findViewById(R.id.ohr);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        return textView;
    }
}
