package c24;

import java.util.List;

/* loaded from: classes4.dex */
public final class v0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ j1 f19245d;

    /* renamed from: e */
    public final /* synthetic */ int f19246e;

    /* renamed from: f */
    public final /* synthetic */ List f19247f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v0(j1 j1Var, int i16, List list) {
        super(0);
        this.f19245d = j1Var;
        this.f19246e = i16;
        this.f19247f = list;
    }

    @Override // di5.a
    public Object invoke() {
        j1 j1Var = this.f19245d;
        j24.a1 a1Var = (j24.a1) j1Var.f19172f;
        int i16 = this.f19246e;
        a1Var.h(i16, this.f19247f);
        h hVar = j1Var.f19172f;
        ((j24.a1) hVar).c(i16);
        ((j24.a1) hVar).d();
        return oh5.f0.f319900a;
    }
}
