package com.tencent.mm.plugin.finder.view;

import android.widget.LinearLayout;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class sd extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMentionTitleView f125000d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd(FinderMentionTitleView finderMentionTitleView) {
        super(0);
        this.f125000d = finderMentionTitleView;
    }

    @Override // di5.a
    public Object invoke() {
        return (LinearLayout) this.f125000d.findViewById(R.id.gaf);
    }
}
