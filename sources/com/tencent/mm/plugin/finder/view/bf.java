package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class bf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderPopupBubbleView f123879d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bf(FinderPopupBubbleView finderPopupBubbleView) {
        super(0);
        this.f123879d = finderPopupBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f123879d.findViewById(R.id.obc);
    }
}
