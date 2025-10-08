package com.tencent.mm.feature.lite;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes12.dex */
public class o0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i40.f0 f63302d;

    public o0(i iVar, i40.f0 f0Var) {
        this.f63302d = f0Var;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        boolean z16 = ((IPCBoolean) obj).f64400d;
        i40.f0 f0Var = this.f63302d;
        if (z16) {
            f0Var.fail();
        } else {
            f0Var.success();
        }
    }
}
