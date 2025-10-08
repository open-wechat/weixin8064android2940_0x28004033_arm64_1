package b1;

import java.util.List;

/* loaded from: classes12.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o f10739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f10740e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(o oVar, List list) {
        super(1);
        this.f10739d = oVar;
        this.f10740e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iIntValue = ((Number) obj).intValue();
        boolean z16 = this.f10739d.f10749b;
        q0 q0Var = (q0) this.f10740e.get(iIntValue);
        return Integer.valueOf(z16 ? q0Var.f10776e : q0Var.f10777f);
    }
}
