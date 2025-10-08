package f74;

import android.content.Context;
import gf5.jx;
import gf5.vc0;

/* loaded from: classes.dex */
public final class u6 extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u7 f227016d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f227017e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jx f227018f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ vc0 f227019g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f227020h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ Context f227021i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ di5.a f227022m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u6(u7 u7Var, kotlin.jvm.internal.h0 h0Var, jx jxVar, vc0 vc0Var, boolean z16, Context context, di5.a aVar) {
        super(4);
        this.f227016d = u7Var;
        this.f227017e = h0Var;
        this.f227018f = jxVar;
        this.f227019g = vc0Var;
        this.f227020h = z16;
        this.f227021i = context;
        this.f227022m = aVar;
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        int iIntValue = ((Number) obj2).intValue();
        String errorMsg = (String) obj3;
        String categoryId = (String) obj4;
        kotlin.jvm.internal.o.g(errorMsg, "errorMsg");
        kotlin.jvm.internal.o.g(categoryId, "categoryId");
        ah0.v.V(new r6(this.f227017e));
        u7 u7Var = this.f227016d;
        kotlinx.coroutines.l.d(u7Var, null, null, new t6(zBooleanValue, iIntValue, errorMsg, categoryId, u7Var, this.f227018f, this.f227019g, this.f227020h, this.f227021i, this.f227022m, null), 3, null);
        return oh5.f0.f319900a;
    }
}
