package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes9.dex */
public final class b3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.highlight.s f125812d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b3(com.tencent.mm.plugin.finder.highlight.s sVar) {
        super(1);
        this.f125812d = sVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        w65.d it = (w65.d) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.finder.highlight.s sVar = this.f125812d;
        if (sVar != null) {
            sVar.f105633i.remove(it);
        }
        return oh5.f0.f319900a;
    }
}
