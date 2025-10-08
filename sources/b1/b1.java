package b1;

import java.util.List;

/* loaded from: classes12.dex */
public final class b1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f10599d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f10600e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(boolean z16, List list) {
        super(1);
        this.f10599d = z16;
        this.f10600e = list;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q0 q0Var = (q0) ((k) this.f10600e.get(((Number) obj).intValue()));
        return Integer.valueOf(this.f10599d ? q0Var.f10776e : q0Var.f10777f);
    }
}
