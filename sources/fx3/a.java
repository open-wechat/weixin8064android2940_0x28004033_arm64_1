package fx3;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c70.h3;
import c70.s2;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.plugin.performance.watchdogs.i;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.component.UIComponent;
import iw1.c0;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import vs4.c;

/* loaded from: classes6.dex */
public final class a extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public s2 f233988d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(AppCompatActivity activity) {
        super(activity);
        o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String str;
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
        c0 c0Var = c0.clicfg_matrix_biz_memory_stat_report_sns_timeline_sample_rate;
        String str2 = z.f182616a;
        long jC = pg.a.c(c0Var, c.a() ? 1L : -1L);
        AppCompatActivity activity = getActivity();
        if (activity instanceof SnsTimeLineUI) {
            str = "sns_timeline";
        } else {
            if (!(activity instanceof ImproveSnsTimelineUI)) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("not support for " + getActivity());
                SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
                throw illegalArgumentException;
            }
            str = "sns_improve_timeline";
        }
        this.f233988d = ((c2) ((h3) n0.c(h3.class))).da(str, jC);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
        this.f233988d = null;
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
        StringBuilder sb6 = new StringBuilder("[SnsMemoryStatUIC] onStart ");
        s2 s2Var = this.f233988d;
        sb6.append(s2Var != null ? s2Var.hashCode() : 0);
        m2.j("SnsMemoryStatUIC", sb6.toString(), null);
        s2 s2Var2 = this.f233988d;
        if (s2Var2 != null) {
            ((i) s2Var2).a();
        }
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() throws JSONException {
        SnsMethodCalculate.markStartTimeMs("onStop", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
        StringBuilder sb6 = new StringBuilder("[SnsMemoryStatUIC] onStop ");
        s2 s2Var = this.f233988d;
        sb6.append(s2Var != null ? s2Var.hashCode() : 0);
        m2.j("SnsMemoryStatUIC", sb6.toString(), null);
        s2 s2Var2 = this.f233988d;
        if (s2Var2 != null) {
            ((i) s2Var2).b();
        }
        SnsMethodCalculate.markEndTimeMs("onStop", "com.tencent.mm.plugin.sns.performance.SnsMemoryStatUIC");
    }
}
