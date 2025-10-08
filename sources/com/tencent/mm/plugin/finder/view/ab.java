package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ab extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderHotCommentLayout f123793d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ab(FinderHotCommentLayout finderHotCommentLayout) {
        super(0);
        this.f123793d = finderHotCommentLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f123793d.findViewById(R.id.ehe);
    }
}
