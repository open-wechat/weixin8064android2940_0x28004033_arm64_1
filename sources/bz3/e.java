package bz3;

import android.content.Context;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.HashMap;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final x0 f18763a;

    /* renamed from: b, reason: collision with root package name */
    public final LinearLayout f18764b;

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f18765c;

    /* renamed from: d, reason: collision with root package name */
    public final Context f18766d;

    /* renamed from: e, reason: collision with root package name */
    public String f18767e;

    public e(x0 lifecycleScope, LinearLayout layout) {
        kotlin.jvm.internal.o.g(lifecycleScope, "lifecycleScope");
        kotlin.jvm.internal.o.g(layout, "layout");
        this.f18763a = lifecycleScope;
        this.f18764b = layout;
        this.f18765c = new HashMap();
        this.f18766d = layout.getContext();
        this.f18767e = "";
    }

    public final void a() {
        SnsMethodCalculate.markStartTimeMs("refreshError", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle");
        kotlinx.coroutines.l.d(this.f18763a, p1.f293214a, null, new d(this, null), 2, null);
        SnsMethodCalculate.markEndTimeMs("refreshError", "com.tencent.mm.plugin.sns.ui.improve.component.header.HeaderErrorPostHandle");
    }
}
