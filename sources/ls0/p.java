package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;

/* loaded from: classes6.dex */
public final class p extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f299904d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(a0 a0Var) {
        super(1);
        this.f299904d = a0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        a0 a0Var = this.f299904d;
        kotlinx.coroutines.l.d(a0Var.f299418b, null, null, new o(a0Var, (MJAsyncTaskInfo) obj, null), 3, null);
        return oh5.f0.f319900a;
    }
}
