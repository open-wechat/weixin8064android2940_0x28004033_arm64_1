package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164348d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f164348d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        return (CustomStatusView) this.f164348d.findViewById(R.id.cpa);
    }
}
