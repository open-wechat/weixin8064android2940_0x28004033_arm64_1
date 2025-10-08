package com.tencent.mm.plugin.textstatus.ui;

import android.os.ResultReceiver;

/* loaded from: classes7.dex */
public final class n7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusEditActivity f164196d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n7(TextStatusEditActivity textStatusEditActivity) {
        super(0);
        this.f164196d = textStatusEditActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f164196d.getIntent().getParcelableExtra("CALLBACK");
    }
}
