package oe2;

import xm2.oa;

/* loaded from: classes4.dex */
public final class f4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ g4 f318939d;

    /* renamed from: e */
    public final /* synthetic */ String f318940e;

    /* renamed from: f */
    public final /* synthetic */ long f318941f;

    /* renamed from: g */
    public final /* synthetic */ long f318942g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f4(g4 g4Var, String str, long j16, long j17) {
        super(0);
        this.f318939d = g4Var;
        this.f318940e = str;
        this.f318941f = j16;
        this.f318942g = j17;
    }

    @Override // di5.a
    public Object invoke() {
        g4 g4Var = this.f318939d;
        aw0.f0 f0Var = g4Var.f318950e;
        if (f0Var != null) {
            f0Var.f(this.f318940e, this.f318941f, this.f318942g);
        }
        oa oaVar = g4Var.f318949d;
        if (oaVar != null) {
            oaVar.B((int) this.f318941f, (int) this.f318942g, g4Var.f318951f);
        }
        return oh5.f0.f319900a;
    }
}
