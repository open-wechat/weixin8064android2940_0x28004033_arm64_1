package rp3;

import b45.d0;
import bv4.n0;
import ds2.b0;
import oh5.f0;

/* loaded from: classes3.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f347716d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(y yVar) {
        super(1);
        this.f347716d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        y yVar = this.f347716d;
        v vVar = new v(yVar, it);
        ((b0) n0.c(b0.class)).getClass();
        ey4.a aVar = new ey4.a();
        aVar.s(it);
        ds2.r rVar = new ds2.r();
        rVar.f215817b = 1;
        rVar.f215819d.f215830a = 8;
        rVar.f215818c = vVar;
        ((d0) ((b0) n0.c(b0.class))).da(yVar.f347718a, aVar, rVar);
        return f0.f319900a;
    }
}
