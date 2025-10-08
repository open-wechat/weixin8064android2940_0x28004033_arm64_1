package com.tencent.mm.plugin.finder.ui;

import com.tencent.mm.R;
import com.tencent.mm.view.HardTouchableLayout;

/* loaded from: classes2.dex */
public final class f9 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ FinderMediaPreviewUI f121450d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f9(FinderMediaPreviewUI finderMediaPreviewUI) {
        super(0);
        this.f121450d = finderMediaPreviewUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (HardTouchableLayout) this.f121450d.findViewById(R.id.by6);
    }
}
