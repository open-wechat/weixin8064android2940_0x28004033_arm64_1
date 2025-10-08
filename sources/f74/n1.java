package f74;

import com.tencent.pigeon.ting.TingBrandContactInfo;

/* loaded from: classes8.dex */
public final class n1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f226851d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n1(kotlin.jvm.internal.h0 h0Var) {
        super(1);
        this.f226851d = h0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        gf5.g gVar = (gf5.g) obj;
        if (gVar != null) {
            this.f226851d.f292782d = new TingBrandContactInfo(gVar.f240167f[1] ? gVar.f240165d : "", Boolean.valueOf(gVar.f240166e));
        }
        return oh5.f0.f319900a;
    }
}
