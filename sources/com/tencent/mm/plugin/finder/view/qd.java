package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes2.dex */
public final class qd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMentionTitleView f124835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qd(FinderMentionTitleView finderMentionTitleView) {
        super(0);
        this.f124835d = finderMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (WeImageView) this.f124835d.findViewById(R.id.frp);
    }
}
