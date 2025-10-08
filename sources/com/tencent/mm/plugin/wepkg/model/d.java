package com.tencent.mm.plugin.wepkg.model;

/* loaded from: classes6.dex */
public class d implements vu2.b {

    /* renamed from: a */
    public final /* synthetic */ i f178194a;

    public d(i iVar) {
        this.f178194a = iVar;
    }

    @Override // vu2.b
    public void a() {
        com.tencent.mm.plugin.wepkg.utils.n.d().postToWorker(new c(this));
    }
}
