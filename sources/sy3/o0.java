package sy3;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes3.dex */
public final class o0 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q0 f359626d;

    public o0(q0 q0Var) {
        this.f359626d = q0Var;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        SnsMethodCalculate.markStartTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC$onCreate$2");
        kotlin.jvm.internal.o.g(it, "it");
        AppCompatActivity activity = this.f359626d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((d0) d05.z.f207384a.a(activity).a(d0.class)).K3(false);
        SnsMethodCalculate.markEndTimeMs("onMenuItemClick", "com.tencent.mm.plugin.sns.ui.fake.SnsFakeVideoTitleBarUIC$onCreate$2");
        return true;
    }
}
