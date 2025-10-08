package c52;

import java.util.LinkedList;
import oh5.f0;
import wq4.bs0;

/* loaded from: classes2.dex */
public final class k implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.l f19643a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f19644b;

    public k(di5.l lVar, di5.a aVar) {
        this.f19643a = lVar;
        this.f19644b = aVar;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        bs0 bs0Var = (bs0) fVar.f66523d;
        int i16 = fVar.f66521b;
        f0 f0Var = f0.f319900a;
        if (i16 == 0 && fVar.f66520a == 0) {
            di5.l lVar = this.f19643a;
            if (lVar != null) {
                LinkedList list = bs0Var.getList(2);
                kotlin.jvm.internal.o.f(list, "getNot_interested_wording_list(...)");
                lVar.invoke(list);
                return f0Var;
            }
        } else {
            di5.a aVar = this.f19644b;
            if (aVar != null) {
                aVar.invoke();
                return f0Var;
            }
        }
        return null;
    }
}
