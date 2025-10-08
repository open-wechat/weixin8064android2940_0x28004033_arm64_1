package qb2;

import java.util.concurrent.ConcurrentHashMap;
import wq4.il1;
import wq4.th1;

/* loaded from: classes3.dex */
public final class z0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e4 f335176a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f335177b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ di5.p f335178c;

    public z0(e4 e4Var, String str, di5.p pVar) {
        this.f335176a = e4Var;
        this.f335177b = str;
        this.f335178c = pVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        ConcurrentHashMap concurrentHashMap;
        th1 th1Var;
        ConcurrentHashMap concurrentHashMap2;
        th1 th1Var2;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int integer = 0;
        boolean z16 = fVar.f66520a == 0 && fVar.f66521b == 0;
        e4 e4Var = this.f335176a;
        String str = e4Var.f334293d;
        StringBuilder sb6 = new StringBuilder("doGetFinderLiveContact success:");
        sb6.append(z16);
        sb6.append(" username:");
        String str2 = this.f335177b;
        sb6.append(str2);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if (z16) {
            tb2.e eVar = e4Var.f334291b;
            if (eVar != null && (concurrentHashMap2 = ((zd2.v0) eVar.a(zd2.v0.class)).R1) != null) {
                il1 il1Var = (il1) fVar.f66523d;
                concurrentHashMap2.put(str2, Boolean.valueOf(ah0.v.y((il1Var == null || (th1Var2 = (th1) il1Var.getCustom(1)) == null) ? 0 : th1Var2.getInteger(2), 1)));
            }
            if (eVar != null && (concurrentHashMap = ((zd2.v0) eVar.a(zd2.v0.class)).S1) != null) {
                il1 il1Var2 = (il1) fVar.f66523d;
                if (il1Var2 != null && (th1Var = (th1) il1Var2.getCustom(1)) != null) {
                    integer = th1Var.getInteger(2);
                }
                concurrentHashMap.put(str2, Boolean.valueOf(ah0.v.y(integer, 2)));
            }
        }
        di5.p pVar = this.f335178c;
        if (pVar == null) {
            return null;
        }
        Boolean boolValueOf = Boolean.valueOf(z16);
        il1 il1Var3 = (il1) fVar.f66523d;
        pVar.invoke(boolValueOf, il1Var3 != null ? (th1) il1Var3.getCustom(1) : null);
        return oh5.f0.f319900a;
    }
}
