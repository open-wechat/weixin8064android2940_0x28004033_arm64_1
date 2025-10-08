package com.tencent.mm.plugin.appbrand.ipc;

import android.os.Parcelable;

/* loaded from: classes10.dex */
public final class r0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.ipcinvoker.r f74021d;

    public r0(com.tencent.mm.ipcinvoker.r rVar) {
        this.f74021d = rVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Parcelable data = (Parcelable) obj;
        kotlin.jvm.internal.o.g(data, "data");
        com.tencent.mm.ipcinvoker.r rVar = this.f74021d;
        if (rVar != null) {
            rVar.a(data);
        }
    }
}
