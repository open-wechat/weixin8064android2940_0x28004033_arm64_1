package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ln extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ HorizontalVideoPreviewLayout f124588d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln(HorizontalVideoPreviewLayout horizontalVideoPreviewLayout) {
        super(0);
        this.f124588d = horizontalVideoPreviewLayout;
    }

    @Override // di5.a
    public Object invoke() {
        TextView textView = (TextView) this.f124588d.getSeekTimeLayout().findViewById(R.id.f40631co4);
        kotlin.jvm.internal.o.d(textView);
        com.tencent.mm.ui.sj.a(textView);
        return textView;
    }
}
