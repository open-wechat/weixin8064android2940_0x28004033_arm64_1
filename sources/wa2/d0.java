package wa2;

import aa2.w0;
import android.view.View;
import com.tencent.mm.R;
import tw4.u7;

/* loaded from: classes3.dex */
public final class d0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i0 f390121d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(i0 i0Var) {
        super(1);
        this.f390121d = i0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i0 i0Var = this.f390121d;
        if (i0Var.f390140g == 1) {
            u7.makeText(i0Var.f390134a.getContext(), R.string.mkg, 0).show();
        } else {
            w0 w0Var = i0Var.f390135b.f267849n;
            if (w0Var != null) {
                w0Var.Q(true, null);
            }
        }
        return oh5.f0.f319900a;
    }
}
