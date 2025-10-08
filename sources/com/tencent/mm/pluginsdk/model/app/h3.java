package com.tencent.mm.pluginsdk.model.app;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;

/* loaded from: classes6.dex */
public class h3 implements pp4.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ipcinvoker.r f178685a;

    public h3(IPCInstallApp iPCInstallApp, com.tencent.mm.ipcinvoker.r rVar) {
        this.f178685a = rVar;
    }

    @Override // pp4.d
    public void a(boolean z16) {
        com.tencent.mm.ipcinvoker.r rVar = this.f178685a;
        if (rVar != null) {
            rVar.a(new IPCBoolean(z16));
        }
    }
}
