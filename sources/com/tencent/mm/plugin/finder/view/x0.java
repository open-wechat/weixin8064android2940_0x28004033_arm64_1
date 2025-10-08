package com.tencent.mm.plugin.finder.view;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ECProductCardView f125289d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(ECProductCardView eCProductCardView) {
        super(0);
        this.f125289d = eCProductCardView;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f125289d.findViewById(R.id.l74);
    }
}
