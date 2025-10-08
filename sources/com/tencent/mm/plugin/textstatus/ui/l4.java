package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164131d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(TextStatusCardFeedsActivity textStatusCardFeedsActivity) {
        super(0);
        this.f164131d = textStatusCardFeedsActivity;
    }

    @Override // di5.a
    public Object invoke() {
        View viewFindViewById = this.f164131d.findViewById(R.id.ovw);
        viewFindViewById.setOnClickListener(k4.f164104d);
        return viewFindViewById;
    }
}
