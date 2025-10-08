package hn0;

import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f263396d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar) {
        super(0);
        this.f263396d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f263396d;
        pm0.c cVar = kVar.f263403h;
        if (cVar != null) {
            pm0.c.o(cVar, false, 1, null);
        }
        kVar.f263403h = null;
        return f0.f319900a;
    }
}
