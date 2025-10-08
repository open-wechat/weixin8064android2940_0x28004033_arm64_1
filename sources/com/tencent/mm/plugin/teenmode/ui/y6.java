package com.tencent.mm.plugin.teenmode.ui;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;

/* loaded from: classes7.dex */
public final class y6 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TeenModePrivatePwdUI f163290d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y6(TeenModePrivatePwdUI teenModePrivatePwdUI) {
        super(0);
        this.f163290d = teenModePrivatePwdUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Integer.valueOf(this.f163290d.getIntent().getIntExtra(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, 2));
    }
}
