package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public class g3 implements pp4.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f178676a;

    public g3(IPCInstallApp iPCInstallApp, com.tencent.mm.ipcinvoker.r rVar) {
        this.f178676a = rVar;
    }

    @Override // pp4.d
    public void a(boolean z16) {
        com.tencent.mm.ipcinvoker.r rVar = this.f178676a;
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
