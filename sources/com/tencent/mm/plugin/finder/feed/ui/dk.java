package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class dk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f104190d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk(FinderTestNumFormat finderTestNumFormat) {
        super(0);
        this.f104190d = finderTestNumFormat;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMEditText) this.f104190d.getContext().findViewById(R.id.ev6);
    }
}
