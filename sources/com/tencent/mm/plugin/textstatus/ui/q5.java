package com.tencent.mm.plugin.textstatus.ui;

import android.os.ResultReceiver;

/* loaded from: classes7.dex */
public final class q5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusDoWhatActivityV2 f164265d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(TextStatusDoWhatActivityV2 textStatusDoWhatActivityV2) {
        super(0);
        this.f164265d = textStatusDoWhatActivityV2;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f164265d.getIntent().getParcelableExtra("CALLBACK");
    }
}
