package a1;

import java.util.List;

/* loaded from: classes12.dex */
public final class j0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f232d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q0 f233e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(List list, q0 q0Var) {
        super(1);
        this.f232d = list;
        this.f233e = q0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        q0 q0Var;
        o2.l1 invoke = (o2.l1) obj;
        kotlin.jvm.internal.o.g(invoke, "$this$invoke");
        List list = this.f232d;
        int size = list.size();
        int i16 = 0;
        while (true) {
            q0Var = this.f233e;
            if (i16 >= size) {
                break;
            }
            q0 q0Var2 = (q0) list.get(i16);
            if (q0Var2 != q0Var) {
                q0Var2.d(invoke);
            }
            i16++;
        }
        if (q0Var != null) {
            q0Var.d(invoke);
        }
        return oh5.f0.f319900a;
    }
}
