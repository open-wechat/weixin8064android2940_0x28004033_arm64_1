package com.tencent.mm.plugin.lite;

/* loaded from: classes12.dex */
public class j0 extends com.tencent.mm.network.a0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f134977d;

    public j0(w wVar) {
        this.f134977d = wVar;
    }

    @Override // com.tencent.mm.network.b0
    public void Cd(boolean z16, int i16) {
        w wVar = this.f134977d;
        wVar.f135865i = z16;
        wVar.f135866j = i16;
        w.l("app.networkInfoChange", wVar.g());
    }
}
