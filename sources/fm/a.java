package fm;

import bv4.n0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.roomsdk.model.factory.c;
import com.tencent.mm.roomsdk.model.factory.h;
import com.tencent.mm.roomsdk.model.factory.j;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import java.util.LinkedList;
import java.util.List;
import km.m;
import km.o;
import km.p;
import km.s;
import km.w;
import km.x;
import km.y;
import lv0.b0;
import lv0.k;
import lv0.l;
import mm.b;
import ms4.f;
import nt0.b2;
import r53.i3;
import r80.e;
import rg0.j1;
import s53.h0;
import wq4.oh5;
import wq4.pc4;
import wq4.qc4;
import wq4.tc4;

/* loaded from: classes4.dex */
public class a implements f {
    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a a(String str, List list, int i16, Object obj) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new x(str, list, i16, obj);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a b(String str, List list, int i16) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new p(str, list, i16);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a c(String str, String str2) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new y(str, str2);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a d(String str, String str2, boolean z16) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(true);
        qc4 qc4Var = new qc4();
        qc4Var.f408198d = str;
        qc4Var.f408199e = str2;
        qc4Var.f408200f = 1;
        qc4Var.f408201g = z16 ? 1 : 2;
        fVar.f181779f = new h0(49, qc4Var);
        return fVar;
    }

    @Override // ms4.f
    public ks4.a e(int i16) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        return new j(i16);
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a f(String str, int i16) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new w(str, i16);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a h(String str, int i16, int i17) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(true);
        fVar.f181779f = new mm.a(str, i16, i17);
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a i(String str, String str2) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(true);
        tc4 tc4Var = new tc4();
        oh5 oh5Var = new oh5();
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        tc4Var.f410668d = oh5Var;
        oh5 oh5Var2 = new oh5();
        if (str2 == null) {
            str2 = "";
        }
        oh5Var2.f406577d = str2;
        oh5Var2.f406578e = true;
        tc4Var.f410669e = oh5Var2;
        fVar.f181779f = new h0(27, tc4Var);
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a j(String str, List list, String str2, Object obj) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new m(str, list, str2, obj);
        return cVar;
    }

    @Override // ms4.f
    public void k(d3 d3Var, boolean z16) {
        if (z16) {
            b2.b0(d3Var);
        } else {
            b2.e0(d3Var, true);
        }
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a l(String str, List list) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new o(str, list, null, null);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a m(String str) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new s(str);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a n(String str, String str2, String str3) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(true);
        pc4 pc4Var = new pc4();
        pc4Var.f407282d = str;
        pc4Var.f407283e = str2;
        boolean z16 = x8.f182599a;
        if (str3 == null) {
            str3 = "";
        }
        pc4Var.f407284f = str3;
        fVar.f181779f = new h0(48, pc4Var);
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a o(String str, List list, int i16, String str2, i8 i8Var) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new x(str, list, i16, str2, i8Var);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a p(String str, String str2) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        com.tencent.mm.roomsdk.model.factory.f fVar = new com.tencent.mm.roomsdk.model.factory.f(true);
        d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
        if (d3VarN != null && ((int) d3VarN.f61774x2) > 0) {
            d3VarN.y1(str2);
            fVar.f181779f = new h0(2, b2.l(d3VarN));
        }
        return fVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a q(String str, List list, String str2, String str3) {
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        c cVar = new c(true);
        cVar.f181774f = new o(str, list, str2, str3);
        return cVar;
    }

    @Override // ms4.f
    public com.tencent.mm.roomsdk.model.factory.a a(String str, boolean z16) {
        if (z16) {
            ((b0) ((u1) ((i3) j1.s(i3.class))).Ma()).f(new l(str, true));
        }
        ((e) ((s80.e) n0.c(s80.e.class))).getClass();
        h hVar = new h(true);
        b bVar = new b((String) j1.u().d().l(2, null), str);
        LinkedList linkedList = new LinkedList();
        linkedList.add(bVar);
        hVar.f181784f = new k(linkedList);
        return hVar;
    }
}
