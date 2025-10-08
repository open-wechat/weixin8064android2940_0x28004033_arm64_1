package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;
import com.tencent.mm.ui.widget.pulldown.NestedBounceView;

/* loaded from: classes7.dex */
public final class p6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164240d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p6(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f164240d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        return (NestedBounceView) this.f164240d.findViewById(R.id.k6l);
    }
}
