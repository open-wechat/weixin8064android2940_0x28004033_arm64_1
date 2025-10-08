package com.tencent.mm.plugin.finder.live.plugin;

import android.content.Context;
import wq4.nx2;

/* loaded from: classes3.dex */
public final class e30 implements u30 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v40 f106465a;

    public e30(v40 v40Var) {
        this.f106465a = v40Var;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public boolean a(qd2.t data) {
        kotlin.jvm.internal.o.g(data, "data");
        if (!(data instanceof qd2.u)) {
            return false;
        }
        nx2 nx2Var = ((qd2.u) data).f335638v;
        if (nx2Var.getByteString(1) == null) {
            return false;
        }
        com.tencent.mm.protobuf.g byteString = nx2Var.getByteString(1);
        return (byteString != null ? byteString.f181696a.length : 0) > 0;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.u30
    public ul0 b(qd2.t promoteData) {
        kotlin.jvm.internal.o.g(promoteData, "promoteData");
        v40 v40Var = this.f106465a;
        Context context = v40Var.f3734d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        return new ki(context, v40Var.S0(), v40Var.f108629r, v40Var.f108626J, promoteData);
    }
}
