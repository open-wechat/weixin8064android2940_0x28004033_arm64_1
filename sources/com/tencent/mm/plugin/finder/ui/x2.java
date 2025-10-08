package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class x2 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderConversationFragment f122233d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x2(FinderConversationFragment finderConversationFragment) {
        super(0);
        this.f122233d = finderConversationFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderConversationFragment.I;
        View view = this.f122233d.f193371h;
        kotlin.jvm.internal.o.d(view);
        return y32.h.a(view.findViewById(R.id.eb9));
    }
}
