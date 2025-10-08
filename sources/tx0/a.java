package tx0;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.roomsdk.model.factory.c;
import com.tencent.mm.roomsdk.model.factory.j;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.List;
import java.util.Set;
import lo.h;
import ms4.f;
import nt0.b2;
import ox0.b0;
import ox0.d0;
import ox0.n;
import ox0.q;
import ox0.r;
import ox0.v;
import r53.i3;
import r53.p3;
import rg0.j1;
import rx0.k;
import rx0.l;
import rx0.m;
import rx0.o;
import rx0.s;
import rx0.u;
import vx0.d;

/* loaded from: classes4.dex */
public class a implements f {
    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a a(String str, List list, int i16, Object obj) {
        c cVar = new c(false);
        cVar.f181774f = new b0(str, d.a(list));
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a b(String str, List list, int i16) {
        c cVar = new c(false);
        cVar.f181774f = new r(str, d.a(list));
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a c(String str, String str2) {
        c cVar = new c(false);
        cVar.f181774f = new d0(str2, str);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a d(String str, String str2, boolean z16) {
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(false);
        fVar.f181779f = new m(str, z16 ? 1 : 2);
        return fVar;
    }

    @Override // ms4.f
    public ks4.a e(int i16) {
        return new j(i16);
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a f(String str, int i16) {
        c cVar = new c(false);
        cVar.f181774f = new v(str, i16);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a h(String str, int i16, int i17) {
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(false);
        fVar.f181779f = new k(str, i16 == 0 ? 1 : 2);
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a i(String str, String str2) {
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(false);
        fVar.f181779f = new o(str, str2);
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a j(String str, List list, String str2, Object obj) {
        c cVar = new c(false);
        cVar.f181774f = new n(str, d.a(list), str2);
        return cVar;
    }

    @Override // ms4.f
    public void k(d3 d3Var, boolean z16) {
        if (!z16) {
            p3 p3Var = (p3) n0.c(p3.class);
            String strH1 = d3Var.h1();
            ((h) p3Var).getClass();
            ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new u(strH1, 2));
            return;
        }
        d3Var.Q2();
        Set set = b2.f314095a;
        boolean z17 = false;
        if (d3.E4(d3Var.h1()) && d3Var.u2()) {
            z17 = true;
        }
        if (z17) {
            d3Var.Y1(43);
            d3Var.W1(yy0.k.b(d3Var.k2()));
            d3Var.X1(yy0.k.a(d3Var.k2()));
            d3Var.A1(yy0.k.a(d3Var.l2()));
            d3Var.C1(d3Var.l2());
        }
        ((u1) ((i3) j1.s(i3.class))).fa().o0(d3Var.h1(), d3Var);
        p3 p3Var2 = (p3) n0.c(p3.class);
        String strH12 = d3Var.h1();
        ((h) p3Var2).getClass();
        ((lv0.b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new u(strH12, 1));
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a l(String str, List list) {
        c cVar = new c(false);
        cVar.f181774f = new q(d.a(list));
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a m(String str) {
        c cVar = new c(false);
        cVar.f181774f = new ox0.u(str);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a n(String str, String str2, String str3) {
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(false);
        fVar.f181779f = new l(str, str3);
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a o(String str, List list, int i16, String str2, i8 i8Var) {
        c cVar = new c(false);
        cVar.f181774f = new b0(str, d.a(list));
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a p(String str, String str2) {
        return null;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a q(String str, List list, String str2, String str3) {
        c cVar = new c(false);
        cVar.f181774f = new q(d.a(list));
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a a(String str, boolean z16) {
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(false);
        fVar.f181779f = new s(str);
        return fVar;
    }
}
