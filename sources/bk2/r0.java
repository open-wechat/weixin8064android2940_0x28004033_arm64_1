package bk2;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes3.dex */
public final class r0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s0 f16773d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r0(s0 s0Var) {
        super(0);
        this.f16773d = s0Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup;
        Context context;
        u0 u0Var = (u0) this.f16773d.f16777d.get();
        return Integer.valueOf((u0Var == null || (viewGroup = u0Var.f3734d) == null || (context = viewGroup.getContext()) == null) ? a3.f181960a.getResources().getDimensionPixelOffset(R.dimen.dv) : ViewConfiguration.get(context).getScaledTouchSlop());
    }
}
