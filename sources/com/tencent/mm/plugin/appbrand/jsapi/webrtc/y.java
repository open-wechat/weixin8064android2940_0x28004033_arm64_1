package com.tencent.mm.plugin.appbrand.jsapi.webrtc;

import com.tencent.cso.CsoLoader;
import com.tencent.mm.vfs.w6;

/* loaded from: classes8.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ e0 f78935d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(e0 e0Var) {
        super(0);
        this.f78935d = e0Var;
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        e0 e0Var = this.f78935d;
        if (w6.k((String) ((oh5.n) e0Var.f78887r).getValue())) {
            CsoLoader.g((String) ((oh5.n) e0Var.f78887r).getValue());
            z16 = true;
        } else {
            z16 = false;
        }
        return Boolean.valueOf(z16);
    }
}
