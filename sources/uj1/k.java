package uj1;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.pigeon.biz.BizInteractiveUserInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.f0;
import kotlin.jvm.internal.h0;
import nt0.kc;
import r53.i3;
import rg0.j1;
import rj1.z0;
import wk5.n0;
import x03.m0;

/* loaded from: classes9.dex */
public final class k {

    /* renamed from: a */
    public static final k f373408a = new k();

    /* renamed from: b */
    public static final oh5.g f373409b = oh5.h.a(g.f373405d);

    /* renamed from: c */
    public static final oh5.g f373410c = oh5.h.a(f.f373404d);

    /* renamed from: d */
    public static final oh5.g f373411d = oh5.h.a(d.f373398d);

    /* renamed from: e */
    public static final oh5.g f373412e = oh5.h.a(i.f373406d);

    public static final void b(BizInteractiveUserInfo userInfo, r getContactCallback) {
        kotlin.jvm.internal.o.g(userInfo, "userInfo");
        kotlin.jvm.internal.o.g(getContactCallback, "getContactCallback");
        String identityName = userInfo.getIdentityName();
        if (identityName == null || identityName.length() == 0) {
            r.b(getContactCallback, false, null, 2, null);
            return;
        }
        xj1.c cVarDa = z0.da();
        String identityName2 = userInfo.getIdentityName();
        kotlin.jvm.internal.o.d(identityName2);
        xj1.a aVarX0 = cVarDa.x0(zj1.l.a(identityName2));
        h0 h0Var = new h0();
        Long identityType = userInfo.getIdentityType();
        Integer numValueOf = identityType != null ? Integer.valueOf((int) identityType.longValue()) : null;
        h0Var.f292782d = numValueOf;
        f0 f0Var = new f0();
        f0Var.f292775d = (numValueOf != null && numValueOf.intValue() == 0) ? 2 : 1;
        if (h0Var.f292782d == null) {
            if (aVarX0 != null) {
                h0Var.f292782d = Integer.valueOf(aVarX0.field_identityType);
                f0Var.f292775d = aVarX0.field_headType;
            }
        }
        Object obj = h0Var.f292782d;
        if (obj == null) {
            r.b(getContactCallback, false, null, 2, null);
            return;
        }
        com.tencent.wechat.iam.biz.o oVar = com.tencent.wechat.iam.biz.o.f203015b;
        int iIntValue = ((Number) obj).intValue();
        String identityName3 = userInfo.getIdentityName();
        kotlin.jvm.internal.o.d(identityName3);
        oVar.b(iIntValue, n0.W(identityName3, "@bizfansmsg"), new e(getContactCallback, aVarX0, userInfo, h0Var, f0Var));
    }

    public final xj1.a a(String str) {
        if (str == null || str.length() == 0) {
            return null;
        }
        xj1.a aVar = (xj1.a) ((ConcurrentHashMap) ((oh5.n) f373411d).getValue()).get(str);
        if (aVar != null) {
            return aVar;
        }
        xj1.a aVarX0 = z0.da().x0(str);
        if (aVarX0 != null) {
            long jE = kc.e() - aVarX0.field_createTime;
            long j16 = aVarX0.field_cacheLifetime;
            if (j16 < 10) {
                j16 = 10;
            }
            if (!(jE > j16)) {
                f373408a.d(aVarX0);
                return aVarX0;
            }
        }
        return null;
    }

    public final ConcurrentHashMap c() {
        return (ConcurrentHashMap) ((oh5.n) f373410c).getValue();
    }

    public final void d(xj1.a aVar) {
        String str = aVar.field_openid;
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((oh5.n) f373411d).getValue();
        kotlin.jvm.internal.o.d(str);
        concurrentHashMap.put(str, aVar);
        ((u1) ((i3) j1.s(i3.class))).fa().k0(str);
        ((m0) zq4.e.a()).aa(str);
    }
}
