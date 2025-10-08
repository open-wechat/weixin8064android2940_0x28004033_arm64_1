package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.Set;
import kotlin.Metadata;

@tw4.a(39)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveCountDownUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveCountDownUI extends MMLiveFinderUI {

    /* renamed from: s, reason: collision with root package name */
    public static final /* synthetic */ int f103556s = 0;

    public FinderLiveCountDownUI() {
        Intent intent = getIntent();
        if (intent != null) {
            intent.getIntExtra("LANDSCAPE_TYPE", 0);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103658s() {
        return "Finder.FinderLiveCountDownUI";
    }

    public final int U6() {
        Intent intent = getIntent();
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("LANDSCAPE_TYPE", 0)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 0;
        }
        return (numValueOf != null && numValueOf.intValue() == 2) ? 8 : -1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return U6();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.apn;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(com.tencent.mm.plugin.finder.live.viewmodel.c3.class);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration newConfig) {
        kotlin.jvm.internal.o.g(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveCountDownUI", "onConfigurationChanged: orientation = " + newConfig.orientation, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRequestedOrientation(U6());
        ((com.tencent.mm.plugin.finder.live.viewmodel.c3) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.c3.class)).f110525d = new u8(this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        S6(true);
        setTheme(R.style.f49890l8);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        d05.z zVar = d05.z.f207384a;
        com.tencent.mm.plugin.finder.live.viewmodel.c3 c3Var = (com.tencent.mm.plugin.finder.live.viewmodel.c3) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.c3.class);
        c3Var.f110530i.d();
        c3Var.f110529h = 3;
        qp2.f fVar = c3Var.f110528g;
        if (fVar != null) {
            fVar.b();
        }
        ((com.tencent.mm.plugin.finder.live.viewmodel.c3) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.c3.class)).f110525d = null;
    }
}
