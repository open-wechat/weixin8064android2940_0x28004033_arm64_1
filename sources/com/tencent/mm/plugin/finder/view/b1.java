package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ECProductCardView f123846d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(ECProductCardView eCProductCardView) {
        super(0);
        this.f123846d = eCProductCardView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f123846d.findViewById(R.id.tpo);
    }
}
