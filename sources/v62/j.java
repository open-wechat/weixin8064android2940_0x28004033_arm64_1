package v62;

import ah0.v;
import android.content.res.Resources;
import com.tencent.mm.plugin.finder.live.view.k0;
import com.tencent.mm.sdk.platformtools.m2;
import md2.k4;
import qb2.f0;
import qb2.nc;
import qb2.w;
import r62.q;
import wq4.br1;
import wq4.cr1;
import wq4.g21;
import wq4.jp1;
import zd2.l2;
import zd2.v0;
import zd2.x0;

/* loaded from: classes3.dex */
public final class j extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379307a;

    /* renamed from: b, reason: collision with root package name */
    public final String f379308b;

    public j(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379307a = liveContext;
        this.f379308b = "LiveMsgRespLayerInterceptor";
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) throws Resources.NotFoundException {
        jp1 jp1Var;
        cr1 cr1Var;
        tb2.e eVar;
        Object[] objArr;
        th0.q qVarE;
        vh0.p pVar;
        vh0.p pVar2;
        k0 k0Var;
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        if (g21Var == null || (jp1Var = (jp1) g21Var.getCustom(3)) == null || (cr1Var = (cr1) jp1Var.getCustom(25)) == null) {
            return true;
        }
        k4 k4Var = k4.f304092a;
        String str = "checkLayerShowInfo type:" + cr1Var.getInteger(0) + ", time:" + cr1Var.getInteger(2);
        String str2 = this.f379308b;
        k4Var.M2(str2, str);
        nc ncVar = nc.f334681a;
        if (!nc.f334689e || cr1Var.getInteger(0) != 3) {
            boolean z16 = nc.f334689e;
            tb2.e eVar2 = this.f379307a;
            if (z16 && ((l2) eVar2.a(l2.class)).f443923g && cr1Var.getInteger(0) == 0) {
                eVar = eVar2;
                objArr = null;
                ncVar.l0(eVar2, true, aj0.b.f3807r4, null, ((x0) eVar2.a(x0.class)).f444317q.getLong(0));
                f0 f0Var = nc.f334697i;
                if (f0Var != null && ((l2) f0Var.f334324a.a(l2.class)).f443923g) {
                    StringBuilder sb6 = new StringBuilder("checkAnchorVerify: verification finish, currentVerifyMode:");
                    sb6.append(f0Var.f334326c);
                    sb6.append(", currentVerifyId:");
                    sb6.append(f0Var.f334327d);
                    sb6.append(", isPausing:");
                    th0.q qVarE2 = ncVar.e();
                    sb6.append((qVarE2 == null || (pVar2 = qVarE2.D) == null) ? null : Boolean.valueOf(pVar2.f381734h));
                    m2.j("Finder.FinderLiveAnchorVerifyManager", sb6.toString(), null);
                    int i16 = f0Var.f334326c;
                    if (i16 == 2 || i16 == 5) {
                        v.V(new w(f0Var));
                    } else {
                        f0Var.f();
                        th0.q qVarE3 = ncVar.e();
                        if (((qVarE3 == null || (pVar = qVarE3.D) == null || !pVar.f381734h) ? false : true) && (qVarE = ncVar.e()) != null) {
                            qVarE.o0();
                        }
                    }
                }
                l2 l2Var = (l2) eVar.a(l2.class);
                l2Var.onCleared();
                l2Var.f443728e.dead();
            } else {
                eVar = eVar2;
                objArr = null;
            }
            if (nc.f334689e && ((v0) eVar.a(v0.class)).O4) {
                m2.j(str2, "checkLayerShowInfo: it's externalPost", objArr);
            } else if (!k4Var.B1()) {
                ((v0) eVar.a(v0.class)).V6(cr1Var, false, new i(eVar));
            } else if (cr1Var.getInteger(0) == ((v0) eVar.a(v0.class)).L4) {
                ((v0) eVar.a(v0.class)).K4 = cr1Var.getInteger(2);
            }
            return true;
        }
        br1 br1Var = new br1();
        com.tencent.mm.protobuf.g byteString = cr1Var.getByteString(1);
        byte[] bArrG = byteString != null ? byteString.g() : null;
        if (bArrG == null) {
            br1Var = null;
        } else {
            try {
                br1Var.parseFrom(bArrG);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        if (br1Var == null) {
            return true;
        }
        m2.j(str2, "onAnchorVerificationRequired: show_type:" + cr1Var.getInteger(0) + ", verify_mode:" + br1Var.getInteger(0) + ", verification_id:" + br1Var.getString(2) + ", remaining_seconds:" + br1Var.getInteger(3), null);
        nc ncVar2 = nc.f334681a;
        tb2.e eVar3 = nc.E;
        if (eVar3 == null) {
            return true;
        }
        ((l2) eVar3.a(l2.class)).f443922f = br1Var;
        if (((l2) eVar3.a(l2.class)).f443923g && ((l2) eVar3.a(l2.class)).f443924h != br1Var.getInteger(0)) {
            k0 k0Var2 = nc.f334687d;
            if (!(k0Var2 != null && k0Var2.isDestroyed()) && (k0Var = nc.f334687d) != null) {
                aj0.c.e(k0Var, aj0.b.f3807r4, null, 2, null);
            }
        }
        ((l2) eVar3.a(l2.class)).f443924h = br1Var.getInteger(0);
        k0 k0Var3 = nc.f334687d;
        if (k0Var3 != null && k0Var3.isDestroyed()) {
            ncVar2.l0(eVar3, true, aj0.b.f3802q4, null, ((x0) eVar3.a(x0.class)).f444317q.getLong(0));
        } else {
            k0 k0Var4 = nc.f334687d;
            if (k0Var4 != null) {
                aj0.c.e(k0Var4, aj0.b.f3802q4, null, 2, null);
            }
        }
        f0 f0Var2 = nc.f334697i;
        if (f0Var2 == null) {
            return true;
        }
        f0Var2.e(false);
        return true;
    }
}
