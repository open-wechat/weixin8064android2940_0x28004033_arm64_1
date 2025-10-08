package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f19208d;

    /* renamed from: e */
    public final /* synthetic */ int f19209e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f19210f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(b0 b0Var, int i16, ArrayList arrayList) {
        super(0);
        this.f19208d = b0Var;
        this.f19209e = i16;
        this.f19210f = arrayList;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f19208d;
        j24.a1 a1Var = (j24.a1) b0Var.f19108e;
        int i16 = this.f19209e;
        a1Var.h(i16, this.f19210f);
        h hVar = b0Var.f19108e;
        ((j24.a1) hVar).c(i16);
        ((j24.a1) hVar).d();
        return oh5.f0.f319900a;
    }
}
