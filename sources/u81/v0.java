package u81;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public final class v0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f371414d;

    public v0(c1 c1Var) {
        this.f371414d = c1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c1 c1Var = this.f371414d;
        Context context = c1Var.f371316a.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        Context context2 = c1Var.f371316a.getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        co.a.makeText(context, is4.a.r(context2, R.string.s_), 0).show();
    }
}
