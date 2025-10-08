package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;

/* loaded from: classes2.dex */
public final class m9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaPreviewUI f121819d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m9(FinderMediaPreviewUI finderMediaPreviewUI) {
        super(0);
        this.f121819d = finderMediaPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderMediaLayout) this.f121819d.findViewById(R.id.fs6);
    }
}
