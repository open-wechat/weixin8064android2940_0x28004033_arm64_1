package oz3;

import android.content.Context;
import android.os.Bundle;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.ui.improve.component.n1;
import com.tencent.mm.plugin.sns.ui.improve.component.o1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public abstract class f {

    /* renamed from: d, reason: collision with root package name */
    public final n1 f323508d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f323509e;

    public f(n1 uic) {
        kotlin.jvm.internal.o.g(uic, "uic");
        this.f323508d = uic;
        this.f323509e = oh5.h.a(new b(this));
        oh5.h.a(new d(this));
        oh5.h.a(new c(this));
        oh5.h.a(new e(this));
        oh5.h.a(new a(this));
    }

    public static final Context a(f fVar) {
        SnsMethodCalculate.markStartTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        fVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        Context context = (Context) ((oh5.n) fVar.f323509e).getValue();
        SnsMethodCalculate.markEndTimeMs("getContext", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("access$getContext", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        return context;
    }

    public abstract void b(Bundle bundle);

    public void c() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.report.BaseReport");
    }

    public abstract void d();

    public abstract void e();

    public abstract void f(RecyclerView recyclerView, o1 o1Var, int i16);
}
