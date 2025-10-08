package f74;

import com.tencent.pigeon.ting.TingPoiInfo;

/* loaded from: classes9.dex */
public final class s1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f226958d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s1(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f226958d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gf5.b0 b0Var = (gf5.b0) obj;
        if (b0Var != null) {
            this.f226958d.f292782d = new TingPoiInfo(Double.valueOf(b0Var.f238429d), Double.valueOf(b0Var.f238430e), Double.valueOf(b0Var.f238431f), null, 8, null);
        }
        return oh5.f0.f319900a;
    }
}
