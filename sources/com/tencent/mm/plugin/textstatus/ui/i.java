package com.tencent.mm.plugin.textstatus.ui;

import android.graphics.Color;

/* loaded from: classes7.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CustomStatusView f164054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(CustomStatusView customStatusView) {
        super(0);
        this.f164054d = customStatusView;
    }

    @Override // di5.a
    public Object invoke() {
        CustomStatusView customStatusView = this.f164054d;
        return ph5.c0.i(new b(customStatusView.getSwitchIconSizeDefault(), customStatusView.getSwitchIconSizeInBreath(), Color.argb(13, 255, 255, 255), Color.argb(20, 255, 255, 255), customStatusView.D, null, 32, null), new b(customStatusView.getSwitchIconSizeInBreath(), customStatusView.getSwitchIconSizeOutBreath(), Color.argb(20, 255, 255, 255), Color.argb(20, 255, 255, 255), customStatusView.D, null, 32, null), new b(customStatusView.getSwitchIconSizeOutBreath(), customStatusView.getSwitchIconSizeDefault(), Color.argb(20, 255, 255, 255), Color.argb(13, 255, 255, 255), customStatusView.D, null, 32, null));
    }
}
