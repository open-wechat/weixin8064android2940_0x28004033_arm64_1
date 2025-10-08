package com.tencent.mm.plugin.appbrand.launching;

import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes8.dex */
public final class zc implements com.tencent.luggage.sdk.launching.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ AtomicReference f80582a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f80583b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ cd f80584c;

    public zc(AtomicReference atomicReference, String str, cd cdVar) {
        this.f80582a = atomicReference;
        this.f80583b = str;
        this.f80584c = cdVar;
    }

    @Override // com.tencent.luggage.sdk.launching.i
    public void a(Parcelable parcelable) {
        IPCBoolean iPCBoolean = (IPCBoolean) parcelable;
        AtomicReference atomicReference = this.f80582a;
        j11.z0 z0Var = (j11.z0) atomicReference.get();
        if (z0Var == null || dd.f79685a.a(z0Var)) {
            atomicReference.set(null);
        } else {
            ah0.v.V(new yc(z0Var, iPCBoolean));
            atomicReference.set(null);
        }
        com.tencent.mm.ipcinvoker.d0.i(this.f80583b, this.f80584c);
    }
}
