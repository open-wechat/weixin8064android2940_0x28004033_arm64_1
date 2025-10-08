package com.tencent.mm.plugin.websearch;

import android.os.Bundle;

/* loaded from: classes9.dex */
public class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f171704a;

    /* renamed from: b, reason: collision with root package name */
    public final String f171705b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f171706c;

    /* renamed from: d, reason: collision with root package name */
    public final String f171707d;

    /* renamed from: e, reason: collision with root package name */
    public final Bundle f171708e;

    public z(int i16, String str, boolean z16, String str2, Bundle bundle) {
        this.f171704a = i16;
        this.f171705b = str;
        this.f171706c = z16;
        this.f171707d = str2;
        this.f171708e = bundle;
    }

    public String toString() {
        return "NetReqResult{webviewId=" + this.f171704a + ", data='" + this.f171705b + "', isNewQuery=" + this.f171706c + ", reqId='" + this.f171707d + "', extData=" + this.f171708e + '}';
    }
}
