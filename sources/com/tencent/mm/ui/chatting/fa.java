package com.tencent.mm.ui.chatting;

import android.content.Intent;
import android.os.Parcelable;
import android.os.ResultReceiver;

/* loaded from: classes7.dex */
public final class fa extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ia f188542d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa(ia iaVar) {
        super(0);
        this.f188542d = iaVar;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = this.f188542d.getIntent();
        kotlin.jvm.internal.o.g(intent, "<this>");
        Parcelable parcelableExtra = intent.getParcelableExtra("key_HalfScreenActionReceiver");
        ResultReceiver resultReceiver = parcelableExtra instanceof ResultReceiver ? (ResultReceiver) parcelableExtra : null;
        if (resultReceiver != null) {
            return new i15.b(resultReceiver);
        }
        return null;
    }
}
