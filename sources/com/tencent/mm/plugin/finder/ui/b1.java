package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderBaseConversationFragment f121258d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(FinderBaseConversationFragment finderBaseConversationFragment) {
        super(0);
        this.f121258d = finderBaseConversationFragment;
    }

    @Override // di5.a
    public Object invoke() {
        int i16 = FinderBaseConversationFragment.B;
        View view = this.f121258d.f193371h;
        kotlin.jvm.internal.o.d(view);
        return y32.h.a(view.findViewById(R.id.eb9));
    }
}
