package s72;

import android.content.Context;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class b6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e6 f352831d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f352832e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b6(e6 e6Var, Context context) {
        super(1);
        this.f352831d = e6Var;
        this.f352832e = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList it = (LinkedList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        e6 e6Var = this.f352831d;
        kotlinx.coroutines.x0 x0Var = e6Var.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new a6(it, e6Var, this.f352832e, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
