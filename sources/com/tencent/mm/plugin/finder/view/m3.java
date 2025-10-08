package com.tencent.mm.plugin.finder.view;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;

/* loaded from: classes2.dex */
public final class m3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCollapsibleTextView f124605d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(FinderCollapsibleTextView finderCollapsibleTextView) {
        super(0);
        this.f124605d = finderCollapsibleTextView;
    }

    @Override // di5.a
    public Object invoke() {
        return (MMNeat7extView) this.f124605d.findViewById(R.id.c19);
    }
}
