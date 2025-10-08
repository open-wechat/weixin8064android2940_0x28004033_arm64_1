package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ld extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderMentionTitleView f124574d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ld(FinderMentionTitleView finderMentionTitleView) {
        super(0);
        this.f124574d = finderMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f124574d.findViewById(R.id.r36);
    }
}
