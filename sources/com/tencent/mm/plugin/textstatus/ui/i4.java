package com.tencent.mm.plugin.textstatus.ui;

import com.tencent.mm.R;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes3.dex */
public final class i4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164059d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        super(0);
        this.f164059d = textStatusCardFeedsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (WxRecyclerView) this.f164059d.findViewById(R.id.m8u);
    }
}
