package i72;

import com.tencent.mm.plugin.finder.live.plugin.sa;
import md2.k4;
import zd2.d4;

/* loaded from: classes3.dex */
public final class t1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u1 f267943d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f267944e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t1(u1 u1Var, String str) {
        super(0);
        this.f267943d = u1Var;
        this.f267944e = str;
    }

    @Override // di5.a
    public Object invoke() {
        r0 r0Var;
        u1 u1Var = this.f267943d;
        ((zd2.p2) u1Var.business(zd2.p2.class)).R3();
        sa saVar = (sa) u1Var.E3(sa.class);
        if (saVar != null) {
            saVar.A1();
        }
        ((d4) u1Var.business(d4.class)).Y = null;
        u1Var.W3(this.f267944e);
        if (k4.f304092a.B1() && (r0Var = (r0) u1Var.controller(r0.class)) != null) {
            r0.S3(r0Var, "", true, false, null, 12, null);
        }
        return oh5.f0.f319900a;
    }
}
