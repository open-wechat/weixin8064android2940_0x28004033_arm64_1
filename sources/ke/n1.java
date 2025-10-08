package ke;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z1 f288668d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(z1 z1Var) {
        super(0);
        this.f288668d = z1Var;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("id:");
        z1 z1Var = this.f288668d;
        sb6.append(z1Var.f288746d);
        sb6.append(" attach, reconnectRenderToSurface:");
        sb6.append(z1Var.f288755p);
        m2.j("SkylineView", sb6.toString(), null);
        x xVar = z1Var.f288750h;
        if (xVar == null) {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
        xVar.j(z1Var.f288761v);
        x xVar2 = z1Var.f288750h;
        if (xVar2 == null) {
            kotlin.jvm.internal.o.o("mFlutterViewWrapper");
            throw null;
        }
        xVar2.e();
        if (z1Var.f288755p) {
            z1Var.f288755p = false;
            x xVar3 = z1Var.f288750h;
            if (xVar3 == null) {
                kotlin.jvm.internal.o.o("mFlutterViewWrapper");
                throw null;
            }
            xVar3.h();
        }
        z0 z0Var = z0.f288735a;
        r1 listener = z1Var.f288759t;
        kotlin.jvm.internal.o.g(listener, "listener");
        z0.f288744j.add(listener);
        return oh5.f0.f319900a;
    }
}
