package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;

/* loaded from: classes6.dex */
public final class b7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l7 f299465d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(l7 l7Var) {
        super(1);
        this.f299465d = l7Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MJAsyncTaskInfo it = (MJAsyncTaskInfo) obj;
        kotlin.jvm.internal.o.g(it, "it");
        l7 l7Var = this.f299465d;
        kotlinx.coroutines.l.d(l7Var.f299797e, null, null, new a7(l7Var, null), 3, null);
        return oh5.f0.f319900a;
    }
}
