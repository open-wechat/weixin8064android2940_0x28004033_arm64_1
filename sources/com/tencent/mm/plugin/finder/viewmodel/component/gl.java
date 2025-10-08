package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import org.json.JSONException;

/* loaded from: classes6.dex */
public final class gl extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public c70.s2 f126469d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gl(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        iw1.c0 c0Var = iw1.c0.clicfg_matrix_biz_memory_stat_report_sample_rate;
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        this.f126469d = ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).da("finder_home", pg.a.c(c0Var, vs4.c.a() ? 1L : -1L));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f126469d = null;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStart() {
        StringBuilder sb6 = new StringBuilder("[FinderHomeMemoryStatUIC] onStart ");
        c70.s2 s2Var = this.f126469d;
        sb6.append(s2Var != null ? s2Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderHomeMemoryStatUIC", sb6.toString(), null);
        c70.s2 s2Var2 = this.f126469d;
        if (s2Var2 != null) {
            ((com.tencent.mm.plugin.performance.watchdogs.i) s2Var2).a();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onStop() throws JSONException {
        StringBuilder sb6 = new StringBuilder("[FinderHomeMemoryStatUIC] onStop ");
        c70.s2 s2Var = this.f126469d;
        sb6.append(s2Var != null ? s2Var.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j("FinderHomeMemoryStatUIC", sb6.toString(), null);
        c70.s2 s2Var2 = this.f126469d;
        if (s2Var2 != null) {
            ((com.tencent.mm.plugin.performance.watchdogs.i) s2Var2).b();
        }
    }
}
