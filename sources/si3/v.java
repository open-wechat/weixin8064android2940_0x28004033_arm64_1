package si3;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class v extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f356641d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(n0 n0Var) {
        super(0);
        this.f356641d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f356641d;
        Context context = n0Var.f356593d.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q0 q0Var = new q0(context);
        q0Var.b(is4.a.r(n0Var.f356593d.getContext(), R.string.hth));
        return q0Var;
    }
}
