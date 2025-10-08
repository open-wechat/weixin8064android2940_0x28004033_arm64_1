package s62;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import qb2.nc;
import qb2.y8;
import sf2.j5;
import wq4.cu2;
import wq4.eq2;
import wq4.j15;
import wq4.qy3;
import wq4.zk2;
import zd2.c6;

/* loaded from: classes3.dex */
public final class z0 extends y8 {

    /* renamed from: b */
    public final /* synthetic */ b1 f352255b;

    /* renamed from: c */
    public final /* synthetic */ qy3 f352256c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(b1 b1Var, qy3 qy3Var, Class cls) {
        super(cls);
        this.f352255b = b1Var;
        this.f352256c = qy3Var;
    }

    @Override // qb2.y8
    public void b(com.tencent.mm.protobuf.f fVar) throws JSONException {
        cu2 cu2Var;
        j15 j15Var;
        cu2 cu2Var2;
        j15 j15Var2;
        bh0.a aVar;
        Object next;
        zk2 zk2Var;
        j15 j15Var3;
        j15 j15Var4;
        j15 j15Var5;
        eq2 result = (eq2) fVar;
        kotlin.jvm.internal.o.g(result, "result");
        b1 b1Var = this.f352255b;
        m2.j(b1Var.f352181c, "[onPollingSuccess], result:" + ah0.b0.g(result), null);
        cu2 cu2Var3 = (cu2) result.getCustom(0);
        boolean z16 = (cu2Var3 == null || (j15Var5 = (j15) cu2Var3.getCustom(24)) == null || j15Var5.getInteger(5) != 1000) ? false : true;
        String str = b1Var.f352181c;
        if (z16) {
            m2.j(str, "[onPollingSuccess], status is recording, return", null);
            return;
        }
        cu2 cu2Var4 = (cu2) result.getCustom(0);
        if ((cu2Var4 == null || (j15Var4 = (j15) cu2Var4.getCustom(24)) == null || j15Var4.getInteger(5) != 2) ? false : true) {
            cu2 cu2Var5 = (cu2) result.getCustom(0);
            int integer = (cu2Var5 == null || (j15Var3 = (j15) cu2Var5.getCustom(24)) == null) ? 0 : j15Var3.getInteger(3) - j15Var3.getInteger(2);
            yc2.h0 h0Var = (yc2.h0) bv4.n0.c(yc2.h0.class);
            c6 c6Var = (c6) nc.f334681a.i(c6.class);
            int integer2 = (c6Var == null || (zk2Var = c6Var.D) == null) ? 0 : zk2Var.getInteger(1);
            cu2 cu2Var6 = (cu2) result.getCustom(0);
            h0Var.Wc(3, integer2, cu2Var6 != null ? cu2Var6.getLong(0) : 0L, integer);
            nc.f334695h.f(this.f352256c.getInteger(0));
        }
        String string = result.getString(1);
        if (string != null) {
            if (string.length() > 0) {
                m2.j(str, "update request id: ".concat(string), null);
                zd2.v0 v0Var = (zd2.v0) nc.f334681a.i(zd2.v0.class);
                if (v0Var != null) {
                    v0Var.z6(string);
                }
            }
        }
        c6 c6Var2 = (c6) nc.f334681a.i(c6.class);
        if (c6Var2 == null || (aVar = c6Var2.f443652o) == null) {
            cu2Var = null;
        } else {
            List listB = aVar.b(y0.f352253d);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listB, 10));
            Iterator it = ((ArrayList) listB).iterator();
            while (it.hasNext()) {
                j5 j5Var = (j5) it.next();
                kotlin.jvm.internal.o.e(j5Var, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.convert.ShopWindowShelfProductItem");
                arrayList.add(((qd2.m0) j5Var).f335606v);
            }
            Iterator it5 = arrayList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                }
                next = it5.next();
                cu2 cu2Var7 = (cu2) next;
                cu2 cu2Var8 = (cu2) result.getCustom(0);
                if (cu2Var8 != null && cu2Var7.getLong(0) == cu2Var8.getLong(0)) {
                    break;
                }
            }
            cu2Var = (cu2) next;
        }
        if (cu2Var != null && (j15Var = (j15) cu2Var.getCustom(24)) != null) {
            if (!(j15Var.getInteger(5) == 1000)) {
                j15Var = null;
            }
            if (j15Var != null && (cu2Var2 = (cu2) result.getCustom(0)) != null && (j15Var2 = (j15) cu2Var2.getCustom(24)) != null) {
                if (!ph5.c0.i(0, 2, 100).contains(Integer.valueOf(j15Var2.getInteger(5)))) {
                    j15Var2 = null;
                }
                if (j15Var2 != null) {
                    bv4.m mVarC = bv4.n0.c(yc2.h0.class);
                    kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                    yc2.h0.dd((yc2.h0) mVarC, 7, 0, 0L, 0, 12, null);
                    ah0.v.V(x0.f352251d);
                }
            }
        }
        if (cu2Var != null) {
            cu2 cu2Var9 = (cu2) result.getCustom(0);
            cu2Var.set(24, cu2Var9 != null ? (j15) cu2Var9.getCustom(24) : null);
        }
        c6 c6Var3 = (c6) nc.f334681a.i(c6.class);
        if (c6Var3 != null) {
            bh0.a value = c6Var3.f443652o;
            kotlin.jvm.internal.o.g(value, "value");
            c6Var3.F3(c6Var3.f443652o);
            c6Var3.f443652o = value;
        }
        com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            k0Var.statusChange(aj0.b.f3751e2, null);
        }
    }
}
