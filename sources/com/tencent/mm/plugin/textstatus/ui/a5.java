package com.tencent.mm.plugin.textstatus.ui;

import android.os.ResultReceiver;

/* loaded from: classes7.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ TextStatusDoWhatActivity f163771d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(TextStatusDoWhatActivity textStatusDoWhatActivity) {
        super(0);
        this.f163771d = textStatusDoWhatActivity;
    }

    @Override // di5.a
    public Object invoke() {
        return (ResultReceiver) this.f163771d.getIntent().getParcelableExtra("CALLBACK");
    }
}
