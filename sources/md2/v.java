package md2;

import com.tencent.mm.plugin.finder.storage.f40;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import nt0.kc;
import wq4.cu2;
import wq4.k15;
import wq4.la0;
import wq4.mw3;
import wq4.nk3;
import wq4.t41;
import wq4.vi2;
import wq4.zs5;

/* loaded from: classes.dex */
public final class v implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vi2 f304240a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.l f304241b;

    public v(vi2 vi2Var, di5.l lVar) {
        this.f304240a = vi2Var;
        this.f304241b = lVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        cu2 cu2Var;
        String string;
        String string2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0 && (cu2Var = (cu2) ((t41) fVar.f66523d).getCustom(1)) != null) {
            la0 la0Var = (la0) cu2Var.getCustom(9);
            if (la0Var == null || (string = la0Var.getString(0)) == null) {
                string = "";
            }
            vi2 vi2Var = this.f304240a;
            vi2Var.set(5, string);
            la0 la0Var2 = (la0) cu2Var.getCustom(9);
            if (la0Var2 == null || (string2 = la0Var2.getString(1)) == null) {
                string2 = "";
            }
            vi2Var.set(6, string2);
            vi2Var.set(7, ah0.v.t(cu2Var.getLong(0)));
            LinkedList list = cu2Var.getList(2);
            kotlin.jvm.internal.o.f(list, "getImg_urls(...)");
            String str = (String) ph5.n0.Y(list, 0);
            if (str == null) {
                str = "";
            }
            vi2Var.set(8, str);
            String string3 = cu2Var.getString(1);
            if (string3 == null) {
                string3 = "";
            }
            vi2Var.set(9, string3);
            vi2Var.set(11, Integer.valueOf(cu2Var.getInteger(5)));
            vi2Var.set(27, Boolean.valueOf(cu2Var.getInteger(37) != 0));
            vi2Var.set(19, cu2Var.getBoolean(64) ? cu2Var.getString(65) : ((t41) fVar.f66523d).getString(5));
            LinkedList list2 = cu2Var.getList(35);
            kotlin.jvm.internal.o.f(list2, "getIcon_urls(...)");
            vi2Var.set(20, (String) ph5.n0.X(list2));
            LinkedList list3 = cu2Var.getList(35);
            kotlin.jvm.internal.o.f(list3, "getIcon_urls(...)");
            vi2Var.set(22, (String) ph5.n0.Y(list3, 1));
            vi2Var.set(34, cu2Var.getBoolean(64) ? "1" : "");
            vi2Var.set(35, cu2Var.getString(66));
            k15 k15Var = (k15) cu2Var.getCustom(77);
            vi2Var.set(36, k15Var != null ? k15Var.getString(0) : null);
            vi2Var.set(37, k15Var != null ? k15Var.getString(1) : null);
            vi2Var.set(38, k15Var != null ? k15Var.getString(2) : null);
            vi2Var.set(39, k15Var != null ? k15Var.getString(3) : null);
            if (cu2Var.getInteger(32) != 0) {
                vi2Var.set(10, Integer.valueOf(cu2Var.getInteger(4)));
            }
            LinkedList list4 = cu2Var.getList(29);
            kotlin.jvm.internal.o.f(list4, "getShow_box_items(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : list4) {
                if (((zs5) obj2).getInteger(0) == 6) {
                    arrayList.add(obj2);
                }
            }
            Iterator it = arrayList.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                Object next = it.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                zs5 zs5Var = (zs5) next;
                if (i16 == 0) {
                    nk3 nk3Var = new nk3();
                    com.tencent.mm.protobuf.g byteString = zs5Var.getByteString(1);
                    nk3Var.parseFrom(byteString != null ? byteString.g() : null);
                    vi2Var.set(24, nk3Var.getString(0));
                } else if (i16 == 1) {
                    nk3 nk3Var2 = new nk3();
                    com.tencent.mm.protobuf.g byteString2 = zs5Var.getByteString(1);
                    nk3Var2.parseFrom(byteString2 != null ? byteString2.g() : null);
                    vi2Var.set(25, nk3Var2.getString(0));
                } else if (i16 == 2) {
                    nk3 nk3Var3 = new nk3();
                    com.tencent.mm.protobuf.g byteString3 = zs5Var.getByteString(1);
                    nk3Var3.parseFrom(byteString3 != null ? byteString3.g() : null);
                    vi2Var.set(26, nk3Var3.getString(0));
                }
                i16 = i17;
            }
            oe2.p1 p1Var = oe2.p1.f319052a;
            fj0.d dVarE = p1Var.e();
            String string4 = vi2Var.getString(20);
            f40 f40Var = f40.f119622f;
            oe2.z3 z3Var = new oe2.z3(string4, f40Var);
            oe2.o1 o1Var = oe2.o1.f319037s;
            gj0.c cVarB = dVarE.b(z3Var, p1Var.h(o1Var));
            s sVar = new s(vi2Var);
            cVarB.getClass();
            cVarB.f247285d = sVar;
            cVarB.f();
            gj0.c cVarB2 = p1Var.e().b(new oe2.z3(vi2Var.getString(22), f40Var), p1Var.h(o1Var));
            t tVar = new t(vi2Var);
            cVarB2.getClass();
            cVarB2.f247285d = tVar;
            cVarB2.f();
            mw3 mw3VarC = qd2.a.f335566a.c(cu2Var);
            if (mw3VarC != null) {
                long jC = kc.c();
                if (mw3VarC.getLong(1) <= jC || mw3VarC.getInteger(0) <= 0) {
                    w wVar = w.f304256a;
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", cu2Var.getString(1) + ",discount_price:" + mw3VarC.getInteger(0) + ", serverTime:" + jC + ",end_time_ms:" + mw3VarC.getLong(1), null);
                } else {
                    vi2Var.set(15, Integer.valueOf(mw3VarC.getInteger(0)));
                }
                vi2Var.set(16, Long.valueOf(mw3VarC.getLong(1)));
            }
            vi2Var.set(31, cu2Var.getList(29));
            vi2Var.set(32, cu2Var.getString(44));
            String string5 = cu2Var.getString(17);
            String str2 = string5 != null ? string5 : "";
            w.f304256a.g(vi2Var, "Finder.FinderProductShareUtil_requestProductInfoOk");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProductShareUtil", "requestId:".concat(str2), null);
        }
        ah0.v.V(new u(this.f304241b, fVar));
        return oh5.f0.f319900a;
    }
}
