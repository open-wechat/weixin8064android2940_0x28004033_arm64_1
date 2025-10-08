package sy3;

import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import tw4.e1;

/* loaded from: classes3.dex */
public final class n0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ q0 f359625d;

    public n0(q0 q0Var) {
        this.f359625d = q0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC$onCreate$1");
        kotlin.jvm.internal.o.g(it, "it");
        q0 q0Var = this.f359625d;
        e1.n(q0Var.getActivity(), R.string.jgs, R.string.yv, new l0(q0Var), m0.f359622d);
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC$onCreate$1");
        return true;
    }
}
