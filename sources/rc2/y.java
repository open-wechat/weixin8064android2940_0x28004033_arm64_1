package rc2;

import android.content.Context;
import com.tencent.mm.plugin.finder.live.view.c6;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f344331d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f344332e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(Context context, f0 f0Var) {
        super(0);
        this.f344331d = context;
        this.f344332e = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        Context context = this.f344331d;
        c6 c6Var = new c6(context);
        f0 f0Var = this.f344332e;
        c6Var.P = new w(f0Var, context);
        c6Var.Q = new x(f0Var, context);
        return c6Var;
    }
}
