package ie2;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class m0 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ us4.n f269551a;

    /* renamed from: b */
    public final /* synthetic */ q0 f269552b;

    public m0(us4.n nVar, q0 q0Var) {
        this.f269551a = nVar;
        this.f269552b = q0Var;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        int i16 = fVar.f66520a;
        us4.n nVar = this.f269551a;
        if (i16 == 0 && fVar.f66521b == 0) {
            nVar.a(fVar.f66523d);
        } else {
            this.f269552b.getClass();
            m2.e("ShoppingHotSaleNotificationItem", "get product detail failed, errcode = " + fVar.f66521b + ", errType = " + fVar.f66520a, null);
            nVar.a(null);
        }
        return oh5.f0.f319900a;
    }
}
