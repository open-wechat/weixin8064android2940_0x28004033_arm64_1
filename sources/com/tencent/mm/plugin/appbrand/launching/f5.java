package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes8.dex */
public final class f5 implements com.tencent.luggage.sdk.launching.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ j11.w0 f79723a;

    public f5(j11.w0 w0Var) {
        this.f79723a = w0Var;
    }

    @Override // com.tencent.luggage.sdk.launching.i
    public void a(Parcelable parcelable) {
        ah0.v.V(new e5(this.f79723a, (IPCInteger) parcelable));
    }
}
