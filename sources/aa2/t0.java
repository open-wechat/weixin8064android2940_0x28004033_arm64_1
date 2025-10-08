package aa2;

import android.content.Context;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class t0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w0 f2054d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(w0 w0Var) {
        super(1);
        this.f2054d = w0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            w0 w0Var = this.f2054d;
            Context context = w0Var.f111497e;
            u7.m(context, context.getResources().getString(R.string.f47629mn0));
            com.tencent.mm.plugin.finder.live.widget.d0.h(w0Var, false, 1, null);
        }
        return oh5.f0.f319900a;
    }
}
