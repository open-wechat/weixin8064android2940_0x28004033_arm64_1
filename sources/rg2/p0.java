package rg2;

import java.util.ArrayList;
import sf2.j5;

/* loaded from: classes2.dex */
public final class p0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f345774d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f345775e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f345776f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ androidx.recyclerview.widget.c2 f345777g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f345778h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(z1 z1Var, int i16, j5 j5Var, androidx.recyclerview.widget.c2 c2Var, int i17) {
        super(0);
        this.f345774d = z1Var;
        this.f345775e = i16;
        this.f345776f = j5Var;
        this.f345777g = c2Var;
        this.f345778h = i17;
    }

    @Override // di5.a
    public Object invoke() {
        z1 z1Var = this.f345774d;
        ArrayList arrayList = z1Var.f345887m;
        int i16 = this.f345775e;
        if (kotlin.jvm.internal.o.b((j5) ph5.n0.Y(arrayList, i16), this.f345776f)) {
            z1Var.f345887m.remove(i16);
            this.f345777g.notifyItemRemoved(this.f345778h);
        }
        return oh5.f0.f319900a;
    }
}
