package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class td extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMentionTitleView f125080d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public td(FinderMentionTitleView finderMentionTitleView) {
        super(0);
        this.f125080d = finderMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f125080d.findViewById(R.id.kbq);
    }
}
