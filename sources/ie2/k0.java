package ie2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class k0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ q0 f269542a;

    /* renamed from: b */
    public final /* synthetic */ boolean f269543b;

    public k0(q0 q0Var, boolean z16) {
        this.f269542a = q0Var;
        this.f269543b = z16;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        boolean z16 = fVar != null && fVar.f66520a == 0;
        boolean z17 = this.f269543b;
        q0 q0Var = this.f269542a;
        if (z16 && fVar.f66521b == 0) {
            q0Var.getClass();
            m2.j("ShoppingHotSaleNotificationItem", "cgi report click = " + z17 + ", success", null);
        } else {
            q0Var.getClass();
            m2.j("ShoppingHotSaleNotificationItem", "cgi report click = " + z17 + ", failed, errType = " + fVar.f66520a + ", errCode = " + fVar.f66521b + ", errMsg = " + fVar.f66522c, null);
        }
        return oh5.f0.f319900a;
    }
}
