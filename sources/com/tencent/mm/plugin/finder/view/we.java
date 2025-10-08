package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class we extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPopupBubbleView f125256d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public we(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f125256d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f125256d.findViewById(R.id.nqr);
    }
}
