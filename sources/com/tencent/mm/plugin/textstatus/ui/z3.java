package com.tencent.mm.plugin.textstatus.ui;

import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class z3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164478d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z3(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        super(0);
        this.f164478d = textStatusCardFeedsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ImageView) this.f164478d.findViewById(R.id.hl8);
    }
}
