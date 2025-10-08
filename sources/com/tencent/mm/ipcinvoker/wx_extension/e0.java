package com.tencent.mm.ipcinvoker.wx_extension;

import com.tencent.mm.ipcinvoker.wx_extension.service.IPCRunCgiRespWrapper;

/* loaded from: classes8.dex */
public class e0 implements v {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f64428a;

    public e0(f0 f0Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f64428a = rVar;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        IPCRunCgiRespWrapper iPCRunCgiRespWrapper = new IPCRunCgiRespWrapper();
        iPCRunCgiRespWrapper.f64455d = i16;
        iPCRunCgiRespWrapper.f64456e = i17;
        iPCRunCgiRespWrapper.f64457f = str;
        iPCRunCgiRespWrapper.f64458g = oVar;
        this.f64428a.a(iPCRunCgiRespWrapper);
    }
}
