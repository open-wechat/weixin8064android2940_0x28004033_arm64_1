package h84;

import com.tencent.mm.sdk.platformtools.m2;
import f74.z4;
import gf5.cb0;
import gf5.gc0;
import gf5.yc0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;

/* loaded from: classes9.dex */
public final class k extends q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ l f259915d;

    /* renamed from: e */
    public final /* synthetic */ gc0 f259916e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(l lVar, gc0 gc0Var) {
        super(0);
        this.f259915d = lVar;
        this.f259916e = gc0Var;
    }

    @Override // di5.a
    public Object invoke() {
        a aVar;
        cb0 cb0VarB;
        l lVar = this.f259915d;
        if (lVar.f259920g == null) {
            lVar.j0();
        }
        q74.b bVar = lVar.f259921h;
        gc0 gc0Var = this.f259916e;
        if (bVar == null) {
            g74.a aVar2 = lVar.f259917d;
            String strA = z4.a(gc0Var);
            int i16 = gc0Var.f240304e;
            String title = gc0Var.b().d().getTitle();
            o.f(title, "getTitle(...)");
            String strF = gc0Var.b().d().f();
            o.f(strF, "getCover(...)");
            lVar.f259921h = new q74.b(aVar2, strA, i16, title, strF, null, 32, null);
        } else {
            g74.a aVar3 = lVar.f259917d;
            o.g(aVar3, "<set-?>");
            bVar.f333582a = aVar3;
            bVar.f333583b = z4.a(gc0Var);
            bVar.f333584c = gc0Var.f240304e;
            String title2 = gc0Var.b().d().getTitle();
            o.f(title2, "getTitle(...)");
            bVar.f333585d = title2;
            String strF2 = gc0Var.b().d().f();
            o.f(strF2, "getCover(...)");
            bVar.f333586e = strF2;
        }
        q74.b bVar2 = lVar.f259921h;
        if (bVar2 != null) {
            bVar2.f333587f = gc0Var.b();
        }
        q74.b bVar3 = lVar.f259921h;
        if (bVar3 != null) {
            yc0 yc0VarC = gc0Var.c();
            bVar3.f333588g = (yc0VarC == null || (cb0VarB = yc0VarC.b()) == null) ? null : cb0VarB.b();
        }
        m2.j("MicroMsg.TingMinimizeModule", "onViewInfoUpdate info: " + lVar.f259921h, null);
        a aVar4 = lVar.f259920g;
        if (aVar4 != null) {
            q74.b bVar4 = lVar.f259921h;
            o.d(bVar4);
            aVar4.A(bVar4);
        }
        if (!o.b(lVar.f259922i, Boolean.TRUE) && gc0Var.f240304e == 1 && (aVar = lVar.f259920g) != null) {
            aVar.T();
        }
        return f0.f319900a;
    }
}
