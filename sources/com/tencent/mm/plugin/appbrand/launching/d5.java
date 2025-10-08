package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCString;

/* loaded from: classes8.dex */
public final class d5 implements com.tencent.luggage.sdk.launching.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f79675a;

    public d5(j11.w0 w0Var) {
        this.f79675a = w0Var;
    }

    @Override // com.tencent.luggage.sdk.launching.i
    public void a(Parcelable parcelable) {
        ah0.v.V(new c5(this.f79675a, (IPCString) parcelable));
    }
}
