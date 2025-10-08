package b45;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class x5 implements yd5.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e2 f12465a;

    public x5(u5 u5Var, e2 e2Var) {
        this.f12465a = e2Var;
    }

    @Override // yd5.a
    public Object a(Object obj) {
        Context context = (Context) obj;
        return tw4.e1.P(context, context.getResources().getString(R.string.f46545yv), context.getResources().getString(R.string.f46524yb), true, true, new w5(this));
    }
}
