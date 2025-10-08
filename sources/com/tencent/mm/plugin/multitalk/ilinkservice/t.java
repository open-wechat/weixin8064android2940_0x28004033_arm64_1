package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes13.dex */
public final class t {

    /* renamed from: b, reason: collision with root package name */
    public boolean f140989b;

    /* renamed from: c, reason: collision with root package name */
    public com.tencent.mm.plugin.voip.model.e f140990c;

    /* renamed from: a, reason: collision with root package name */
    public final Object f140988a = new Object();

    /* renamed from: d, reason: collision with root package name */
    public final eo.j f140991d = new eo.j();

    public final int a(com.tencent.mm.plugin.voip.model.b bVar, int i16, int i17, int i18) {
        if (this.f140990c == null) {
            com.tencent.mm.plugin.voip.model.e eVar = new com.tencent.mm.plugin.voip.model.e();
            this.f140990c = eVar;
            eVar.c(i16, i17, i18, 0);
        }
        com.tencent.mm.plugin.voip.model.e eVar2 = this.f140990c;
        kotlin.jvm.internal.o.d(eVar2);
        eVar2.b(com.tencent.mm.sdk.platformtools.a3.f181960a, false);
        com.tencent.mm.plugin.voip.model.e eVar3 = this.f140990c;
        kotlin.jvm.internal.o.d(eVar3);
        eVar3.f166373q = bVar;
        com.tencent.mm.plugin.voip.model.e eVar4 = this.f140990c;
        kotlin.jvm.internal.o.d(eVar4);
        return eVar4.d();
    }
}
