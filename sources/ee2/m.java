package ee2;

import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import qb2.nc;
import wq4.v61;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.s {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r2 f220653d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v61 f220654e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r2 r2Var, v61 v61Var) {
        super(5);
        this.f220653d = r2Var;
        this.f220654e = v61Var;
    }

    @Override // di5.s
    public Object v(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        ((Number) obj3).intValue();
        String str = (String) obj4;
        r2 r2Var = this.f220653d;
        if (zBooleanValue) {
            td2.b bVar = r2Var.f389178c;
            if (bVar != null) {
                aj0.c.e(bVar, aj0.b.f3784n, null, 2, null);
            }
            td2.b bVar2 = r2Var.f389178c;
            if (bVar2 != null && (data = bVar2.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
                d72.y.f208552a.h(liveRoomControllerStore, this.f220654e);
            }
            nc.f334681a.I(1);
        } else {
            ah0.v.V(new l(r2Var, str, iIntValue));
        }
        return oh5.f0.f319900a;
    }
}
