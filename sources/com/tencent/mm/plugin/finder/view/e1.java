package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ECProductCardView f124096d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(ECProductCardView eCProductCardView) {
        super(0);
        this.f124096d = eCProductCardView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f124096d.findViewById(R.id.l7a);
    }
}
