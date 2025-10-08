package com.tencent.luggage.sdk.launching;

import android.os.Bundle;
import android.os.Parcelable;
import com.tencent.luggage.sdk.launching.OnWXAppResultXPCWrapper;

/* loaded from: classes8.dex */
public class m extends h {

    /* renamed from: e */
    public final /* synthetic */ OnWXAppResultXPCWrapper f29135e;

    public m(OnWXAppResultXPCWrapper onWXAppResultXPCWrapper) {
        this.f29135e = onWXAppResultXPCWrapper;
    }

    @Override // com.tencent.luggage.sdk.launching.h
    public void a(Parcelable parcelable) {
        Bundle bundle = new Bundle(1);
        bundle.putParcelable("parcel", new OnWXAppResultXPCWrapper.SafeParcelableWrapper(parcelable));
        this.f29135e.f29123e.send(-1, bundle);
    }
}
