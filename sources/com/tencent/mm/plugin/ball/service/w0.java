package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCInteger;

/* loaded from: classes13.dex */
public class w0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zh1.v f87833d;

    public w0(i4 i4Var, zh1.v vVar) {
        this.f87833d = vVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        zh1.v vVar = this.f87833d;
        if (vVar != null) {
            vVar.a(iPCInteger.f64404d);
        }
    }
}
