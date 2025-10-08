package com.tencent.mm.plugin.finder.feed.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes6.dex */
public final class ak extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderTestNumFormat f103945d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ak(FinderTestNumFormat finderTestNumFormat) {
        super(0);
        this.f103945d = finderTestNumFormat;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMEditText) this.f103945d.getContext().findViewById(R.id.roa);
    }
}
