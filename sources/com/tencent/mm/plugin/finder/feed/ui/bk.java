package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class bk extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f103978d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bk(FinderTestNumFormat finderTestNumFormat) {
        super(0);
        this.f103978d = finderTestNumFormat;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMEditText) this.f103978d.getContext().findViewById(R.id.by7);
    }
}
