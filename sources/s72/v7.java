package s72;

import android.content.Context;
import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class v7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z7 f353430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f353431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f353432f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v7(z7 z7Var, int i16, Context context) {
        super(1);
        this.f353430d = z7Var;
        this.f353431e = i16;
        this.f353432f = context;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        LinkedList it = (LinkedList) obj;
        kotlin.jvm.internal.o.g(it, "it");
        z7 z7Var = this.f353430d;
        kotlinx.coroutines.x0 x0Var = z7Var.f369882d.f369888g;
        if (x0Var != null) {
            kotlinx.coroutines.l.d(x0Var, kotlinx.coroutines.p1.f293216c, null, new u7(it, z7Var, this.f353431e, this.f353432f, null), 2, null);
        }
        return oh5.f0.f319900a;
    }
}
