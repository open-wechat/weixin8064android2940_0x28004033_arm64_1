package com.tencent.mm.feature.lite;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public class f1 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f63216a;

    public f1(g1 g1Var, com.tencent.mm.ipcinvoker.r rVar) {
        this.f63216a = rVar;
    }

    @Override // i40.f0
    public void fail() {
        this.f63216a.a(new IPCBoolean(false));
    }

    @Override // i40.f0
    public void success() {
        this.f63216a.a(new IPCBoolean(true));
    }
}
