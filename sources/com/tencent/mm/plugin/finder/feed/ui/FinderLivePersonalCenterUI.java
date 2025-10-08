package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLivePersonalCenterUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lr52/a;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public class FinderLivePersonalCenterUI extends MMLiveFinderUI implements r52.a {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f103598u = 0;

    /* renamed from: s, reason: collision with root package name */
    public final String f103599s = "FinderLivePersonalCenterUI";

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f103600t;

    public FinderLivePersonalCenterUI() {
        oh5.h.a(new xa(this));
        this.f103600t = oh5.h.a(new bb(this));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int N6() {
        return 266;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{d05.a0.a(kotlin.jvm.internal.i0.a(pp2.k7.class)), d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n7.class))});
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws JSONException {
        super.onCreate(bundle);
        setMMTitle(R.string.dsy);
        setBackBtn(new ya(this));
        xc2.e eVar = xc2.e.f422337a;
        com.tencent.mm.plugin.finder.extension.reddot.a aVar = (com.tencent.mm.plugin.finder.extension.reddot.a) eVar.g("live.personalcenter.startlive").getValue();
        if (aVar != null && aVar.f99557a) {
            xc2.e.d(eVar, "live.personalcenter.startlive", false, false, 2, null);
        }
        x52.nl nlVar = x52.nl.f420402a;
        if (((Number) ((o32.g) ((oh5.n) x52.nl.f420534q3).getValue()).p()).intValue() != 1) {
            addTextOptionMenu(0, getString(R.string.dbi), new za(this), null, com.tencent.mm.ui.xa.BLACK);
        }
        AppCompatActivity context = getContext();
        if (!(context instanceof androidx.lifecycle.y)) {
            context = null;
        }
        eVar.k(context, "live.personalcenter.startlive", new ab(this));
        com.tencent.mm.plugin.finder.assist.z3 z3Var = com.tencent.mm.plugin.finder.assist.z3.f97244a;
        z3Var.c(String.valueOf(hashCode()), String.valueOf(266), String.valueOf(266), "");
        String strValueOf = String.valueOf(266);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        z3Var.a(strValueOf, "", fx1.b.c(), "person_page_start_live", "");
        ((j52.s3) ((pp2.k7) ((oh5.n) this.f103600t).getValue())).L3(1);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        String hashCode = String.valueOf(hashCode());
        kotlin.jvm.internal.o.g(hashCode, "hashCode");
        yc2.z0.a(yc2.z0.f434729a, hashCode, null, 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        com.tencent.mm.plugin.finder.assist.z3.f97244a.c(String.valueOf(hashCode()), String.valueOf(266), String.valueOf(266), "");
    }
}
