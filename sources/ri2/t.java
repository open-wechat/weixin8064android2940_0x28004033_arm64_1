package ri2;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import c70.h3;
import c70.s2;
import com.tencent.mm.feature.performance.c2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.component.UIComponent;
import iw1.c0;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class t extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public s2 f346376d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        c0 c0Var = c0.clicfg_matrix_biz_memory_stat_report_finder_live_sample_rate;
        String str = z.f182616a;
        this.f346376d = ((c2) ((h3) n0.c(h3.class))).da("finder_live", pg.a.c(c0Var, vs4.c.a() ? 1L : -1L));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f346376d = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        StringBuilder sb6 = new StringBuilder("[FinderLiveMemoryStatUIC] onStart ");
        s2 s2Var = this.f346376d;
        sb6.append(s2Var != null ? s2Var.hashCode() : 0);
        m2.j("FinderLiveMemoryStatUIC", sb6.toString(), null);
        s2 s2Var2 = this.f346376d;
        if (s2Var2 != null) {
            ((com.tencent.mm.plugin.performance.watchdogs.i) s2Var2).a();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() throws JSONException {
        StringBuilder sb6 = new StringBuilder("[FinderLiveMemoryStatUIC] onStop ");
        s2 s2Var = this.f346376d;
        sb6.append(s2Var != null ? s2Var.hashCode() : 0);
        m2.j("FinderLiveMemoryStatUIC", sb6.toString(), null);
        s2 s2Var2 = this.f346376d;
        if (s2Var2 != null) {
            ((com.tencent.mm.plugin.performance.watchdogs.i) s2Var2).b();
        }
    }
}
