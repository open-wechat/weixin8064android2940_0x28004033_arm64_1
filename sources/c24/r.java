package c24;

import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ b0 f19226d;

    /* renamed from: e */
    public final /* synthetic */ int f19227e;

    /* renamed from: f */
    public final /* synthetic */ ArrayList f19228f;

    /* renamed from: g */
    public final /* synthetic */ androidx.recyclerview.widget.c0 f19229g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(b0 b0Var, int i16, ArrayList arrayList, androidx.recyclerview.widget.c0 c0Var) {
        super(0);
        this.f19226d = b0Var;
        this.f19227e = i16;
        this.f19228f = arrayList;
        this.f19229g = c0Var;
    }

    @Override // di5.a
    public Object invoke() {
        b0 b0Var = this.f19226d;
        j24.a1 a1Var = (j24.a1) b0Var.f19108e;
        int i16 = this.f19227e;
        a1Var.h(i16, this.f19228f);
        ((j24.a1) b0Var.f19108e).d();
        this.f19229g.a(new q(b0Var, i16));
        return oh5.f0.f319900a;
    }
}
