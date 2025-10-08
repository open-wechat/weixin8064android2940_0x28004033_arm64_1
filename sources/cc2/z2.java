package cc2;

import pp2.xa;
import wq4.ga2;
import wq4.ns0;

/* loaded from: classes.dex */
public final class z2 implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ us4.n f22813d;

    public z2(us4.n nVar) {
        this.f22813d = nVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        ga2 req = (ga2) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        com.tencent.mm.sdk.platformtools.m2.j("AnchorRecommendOption", "modifyLiveUserRecommendSetting ret:" + ret.getInteger(1) + ", " + ret.getString(2) + ", " + ret.getInteger(0), null);
        int integer = ret.getInteger(1);
        us4.n nVar = this.f22813d;
        if (integer == 0) {
            nVar.a(Boolean.TRUE);
        } else {
            nVar.a(Boolean.FALSE);
        }
    }
}
