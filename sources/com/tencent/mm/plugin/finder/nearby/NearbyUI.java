package com.tencent.mm.plugin.finder.nearby;

import android.content.Intent;
import android.os.Bundle;
import bv4.n0;
import com.tencent.mm.feature.finder.live.b2;
import com.tencent.mm.feature.finder.live.v4;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import d05.a0;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kq1.a;
import lq1.v;
import md2.k4;
import nt0.kc;
import org.json.JSONException;
import p55.d;
import ph5.z;
import pp2.c7;
import pp2.ja;
import qh2.s;
import qh2.x;
import qq1.c;
import rg2.t2;
import s00.x0;
import sf2.c3;
import vf2.m0;
import vf2.n;
import vf2.s0;
import wf2.b;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/NearbyUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes2.dex */
public final class NearbyUI extends MMFinderUI {
    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103633s() {
        return "NearbyUI";
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 3;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        x.f337126a.a();
        super.finish();
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return z.y0(new Class[]{NearbyHomeUIC.class, m0.class, n.class, a0.a(i0.a(ja.class)), b.class, a0.a(i0.a(c7.class)), t2.class});
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        s sVar = s.f337091a;
        s.f337093c = kc.c();
        m2.j("FinderNearbyLiveLoadingReporter", "tickActivityOnCreate", null);
        c3.f355288d.k();
        ((a) ((a) ((v) n0.c(v.class))).Ld(this, c.NearbyHomeUI)).sd(this, qq1.a.NewNearBy);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        x3.i(s0.f381376d, 1000L);
        qh2.v.f337104b.clear();
        qh2.v.f337105c.clear();
        qh2.v.f337106d.clear();
        qh2.v.f337107e.clear();
        qh2.v.f337108f.clear();
        qh2.v.f337109g.clear();
        qh2.v.f337110h.clear();
        qh2.v.f337111i.clear();
        qh2.v.f337112j.clear();
        qh2.v.f337113k.clear();
        if (!gp.b.l(null, false)) {
            k4.f304092a.p3(true, true);
            ni0.b.T1.a();
        }
        v4 v4Var = (v4) ((x0) n0.c(x0.class));
        v4Var.getClass();
        ah0.v.V(new b2(v4Var, 1));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
    }
}
