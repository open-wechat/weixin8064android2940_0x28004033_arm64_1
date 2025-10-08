package com.tencent.mm.plugin.textstatus.ui;

import android.os.ResultReceiver;

/* loaded from: classes7.dex */
public final class kf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusTransparentActivity f164125d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kf(TextStatusTransparentActivity textStatusTransparentActivity) {
        super(0);
        this.f164125d = textStatusTransparentActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f164125d.getIntent().getParcelableExtra("CALLBACK");
    }
}
