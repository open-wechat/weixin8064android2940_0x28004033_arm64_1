package com.tencent.mm.plugin.ball.service;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.ball.model.BallInfo;

/* loaded from: classes13.dex */
public class p0 implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d */
    public final /* synthetic */ zh1.c0 f87794d;

    /* renamed from: e */
    public final /* synthetic */ BallInfo f87795e;

    public p0(i4 i4Var, zh1.c0 c0Var, BallInfo ballInfo) {
        this.f87794d = c0Var;
        this.f87795e = ballInfo;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        if (iPCBoolean == null || !iPCBoolean.f64400d) {
            return;
        }
        this.f87794d.M0(this.f87795e);
    }
}
