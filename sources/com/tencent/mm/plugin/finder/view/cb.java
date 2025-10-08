package com.tencent.mm.plugin.finder.view;

import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class cb extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderHotCommentLayout f123931d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(FinderHotCommentLayout finderHotCommentLayout) {
        super(0);
        this.f123931d = finderHotCommentLayout;
    }

    @Override // di5.a
    public Object invoke() {
        return (TextView) this.f123931d.findViewById(R.id.ehh);
    }
}
