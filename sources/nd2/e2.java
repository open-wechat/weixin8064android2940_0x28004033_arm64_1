package nd2;

import com.tencent.mm.ui.MMActivity;
import wq4.wb1;
import zd2.t4;

/* loaded from: classes.dex */
public final class e2 {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f310145a;

    /* renamed from: b, reason: collision with root package name */
    public final tb2.e f310146b;

    public e2(MMActivity activity, tb2.e liveData) {
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        this.f310145a = activity;
        this.f310146b = liveData;
    }

    public static final void a(e2 e2Var, wb1 wb1Var) {
        ((t4) e2Var.f310146b.a(t4.class)).f444101y.postValue(wb1Var);
    }
}
