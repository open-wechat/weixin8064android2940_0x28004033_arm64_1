package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import com.tencent.mm.app.MMBugReportContents;
import com.tencent.mm.app.MMCrashReportContents;
import java.util.Set;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public abstract class MMLiveFinderUI extends MMFinderUI {

    /* renamed from: q */
    public long f121162q;

    /* renamed from: r */
    public long f121163r;

    public boolean T6() {
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        if (T6()) {
            this.f121163r = nt0.kc.c();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((f12.a1) ((dz0.qa) bv4.n0.c(dz0.qa.class))).ga(getClass().getSimpleName(), 2, ph5.p0.f327427d);
        this.f121160n = true;
        if (T6()) {
            this.f121162q = nt0.kc.c();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MMLiveFinderUI", "onCreate", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        if (T6()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.MMLiveFinderUI", "onDestroy, stayTime:" + (nt0.kc.c() - this.f121162q) + "ms", null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        dz0.d2 d2Var = (dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class));
        d2Var.getClass();
        Set set = d2Var.f217121i;
        set.remove(this);
        if (set.isEmpty()) {
            com.tencent.mm.app.c4 c4Var = MMCrashReportContents.H;
            Boolean bool = Boolean.FALSE;
            c4Var.e(bool);
            MMBugReportContents.f50582k.f50792u.e(bool);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        dz0.d2 d2Var = (dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class));
        d2Var.getClass();
        Set set = d2Var.f217121i;
        if (set.contains(this)) {
            return;
        }
        set.add(this);
        com.tencent.mm.app.c4 c4Var = MMCrashReportContents.H;
        Boolean bool = Boolean.TRUE;
        c4Var.e(bool);
        MMBugReportContents.f50582k.f50792u.e(bool);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
        ri2.a aVar = ri2.a.f346303a;
        long j16 = ri2.a.f346306d;
        int i16 = ri2.a.f346309g + 1;
        ri2.a.f346309g = i16;
        if (i16 >= 1) {
            aVar.c(true, false, j16, false);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
        ri2.a.f346303a.a();
    }
}
