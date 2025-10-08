package o62;

import bv4.n0;
import oh5.f0;
import yc2.p0;

/* loaded from: classes3.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f316847d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tb2.e f316848e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ yd2.c f316849f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, tb2.e eVar, yd2.c cVar) {
        super(0);
        this.f316847d = str;
        this.f316848e = eVar;
        this.f316849f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        u uVar = u.f316865a;
        String str = this.f316847d;
        tb2.e eVar = this.f316848e;
        yd2.c cVar = this.f316849f;
        if (uVar.h(str, eVar, cVar)) {
            ((p0) n0.c(p0.class)).Mb(15, 1, cVar.a(), cVar.j());
        }
        return f0.f319900a;
    }
}
