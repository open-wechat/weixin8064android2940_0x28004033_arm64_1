package oe2;

import xm2.oa;

/* loaded from: classes4.dex */
public final class d4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g4 f318917d;

    /* renamed from: e */
    public final /* synthetic */ String f318918e;

    /* renamed from: f */
    public final /* synthetic */ int f318919f;

    /* renamed from: g */
    public final /* synthetic */ dm.g f318920g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d4(g4 g4Var, String str, int i16, dm.g gVar) {
        super(0);
        this.f318917d = g4Var;
        this.f318918e = str;
        this.f318919f = i16;
        this.f318920g = gVar;
    }

    @Override // di5.a
    public Object invoke() {
        g4 g4Var = this.f318917d;
        aw0.f0 f0Var = g4Var.f318950e;
        int i16 = this.f318919f;
        if (f0Var != null) {
            f0Var.n(this.f318918e, i16);
        }
        oa oaVar = g4Var.f318949d;
        if (oaVar != null) {
            oaVar.D(i16, g4Var.f318951f, this.f318920g);
        }
        return oh5.f0.f319900a;
    }
}
