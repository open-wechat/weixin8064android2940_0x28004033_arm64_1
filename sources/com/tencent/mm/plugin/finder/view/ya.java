package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ya extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHotCommentLayout f125365d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ya(FinderHotCommentLayout finderHotCommentLayout) {
        super(0);
        this.f125365d = finderHotCommentLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (HotCommentSpacingTextView) this.f125365d.findViewById(R.id.ehb);
    }
}
