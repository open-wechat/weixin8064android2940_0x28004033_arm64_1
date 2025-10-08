package com.tencent.mm.plugin.finder.profile.uic;

/* loaded from: classes2.dex */
public final class qb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ vb f117255d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qb(vb vbVar) {
        super(1);
        this.f117255d = vbVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.plugin.finder.feed.model.r6 response = (com.tencent.mm.plugin.finder.feed.model.r6) obj;
        kotlin.jvm.internal.o.g(response, "response");
        if (!response.getHasMore()) {
            vb vbVar = this.f117255d;
            com.tencent.mm.sdk.platformtools.m2.j(vbVar.f117413i, "[fetchEndCallback] totalSize=" + vbVar.B3().getSize(), null);
            vbVar.getRlLayout().E(true);
        }
        return oh5.f0.f319900a;
    }
}
