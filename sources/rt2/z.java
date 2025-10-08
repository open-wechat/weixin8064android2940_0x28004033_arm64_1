package rt2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.s2;

/* loaded from: classes10.dex */
public final class z extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ h0 f349551d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(h0 h0Var) {
        super(0);
        this.f349551d = h0Var;
    }

    @Override // di5.a
    public Object invoke() {
        s2 s2Var = s2.NORMAL;
        h0 h0Var = this.f349551d;
        AppCompatActivity activity = h0Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        n0 n0Var = (n0) d05.z.f207384a.a(activity).e(n0.class);
        if (n0Var != null) {
            n0Var.L3(s2Var);
        }
        m2.j(h0Var.f349442f, "HideScrollBar: notifyModeChanged to normal", null);
        return oh5.f0.f319900a;
    }
}
