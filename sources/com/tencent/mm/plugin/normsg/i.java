package com.tencent.mm.plugin.normsg;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class i implements com.tencent.mm.ipcinvoker.s {
    public i(u uVar) {
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public /* bridge */ /* synthetic */ void a(Object obj) {
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void b(Exception exc) {
        m2.j("MicroMsg.NormsgSourceImpl", "wkat rpc failed %s", exc.toString());
    }

    @Override // com.tencent.mm.ipcinvoker.s
    public void d() {
    }
}
