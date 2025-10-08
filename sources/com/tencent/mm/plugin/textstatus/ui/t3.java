package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;

/* loaded from: classes10.dex */
public final class t3 extends ViewOutlineProvider {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f164341a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f164342b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f164343c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusCardFeedsActivity f164344d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f164345e;

    public t3(int i16, int i17, float f16, TextStatusCardFeedsActivity textStatusCardFeedsActivity, int i18) {
        this.f164341a = i16;
        this.f164342b = i17;
        this.f164343c = f16;
        this.f164344d = textStatusCardFeedsActivity;
        this.f164345e = i18;
    }

    @Override // android.view.ViewOutlineProvider
    public void getOutline(View view, Outline outline) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(outline, "outline");
        if (view.getWidth() != 0 && view.getHeight() != 0) {
            float f16 = this.f164343c;
            view.setScaleX((((this.f164341a / view.getWidth()) - 1.0f) * f16) + 1.0f);
            view.setScaleY((((this.f164342b / view.getHeight()) - 1.0f) * f16) + 1.0f);
            if (f16 >= 0.6f) {
                l3 l3Var = TextStatusCardFeedsActivity.f163539p;
                this.f164344d.N6().setAlpha(((f16 - 0.6f) / 0.4f) * 1.0f);
            }
        }
        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), this.f164345e);
    }
}
