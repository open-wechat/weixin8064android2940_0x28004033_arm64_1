package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import java.util.Set;
import kotlin.Metadata;
import org.json.JSONException;

@tw4.a(32)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveAnchorUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class FinderLiveAnchorUI extends MMLiveFinderUI {

    /* renamed from: s */
    public final String f103529s = "MicroMsg.FinderLiveAnchorUI";

    /* renamed from: t */
    public boolean f103530t;

    /* renamed from: u */
    public com.tencent.mm.plugin.finder.live.view.t1 f103531u;

    /* renamed from: v */
    public com.tencent.mm.ui.tools.z3 f103532v;

    /* renamed from: w */
    public com.tencent.mm.plugin.finder.live.view.b9 f103533w;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.aym;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.live.viewmodel.w7.class, com.tencent.mm.plugin.finder.live.viewmodel.t5.class, com.tencent.mm.plugin.finder.live.viewmodel.h3.class, com.tencent.mm.plugin.finder.live.viewmodel.b6.class});
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) throws JSONException, Resources.NotFoundException {
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.onActivityResult(i16, i17, intent);
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        boolean z16 = false;
        if (t1Var != null && !t1Var.onBackPress()) {
            z16 = true;
        }
        if (z16) {
            super.onBackPressed();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x00d3  */
    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onCreate(android.os.Bundle r15) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.ui.FinderLiveAnchorUI.onCreate(android.os.Bundle):void");
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.unMount();
        }
        com.tencent.mm.plugin.finder.live.view.b9 b9Var = this.f103533w;
        if (b9Var != null) {
            b9Var.r2();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.onNewIntent(intent);
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        com.tencent.mm.ui.tools.z3 z3Var = this.f103532v;
        if (z3Var != null) {
            z3Var.d();
        }
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.pause();
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws JSONException {
        super.onResume();
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.resume();
        }
        com.tencent.mm.plugin.finder.live.view.t1 t1Var2 = this.f103531u;
        if (t1Var2 != null) {
            t1Var2.post(new b8(this));
        }
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.start();
        }
        com.tencent.mm.plugin.finder.live.view.b9 b9Var = this.f103533w;
        if (b9Var != null) {
            b9Var.s2();
        }
        ji1.h0.a(true, false, true);
        com.tencent.mm.sdk.platformtools.m2.j(this.f103529s, "onStart hideFloatBall", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        com.tencent.mm.plugin.finder.live.view.t1 t1Var = this.f103531u;
        if (t1Var != null) {
            t1Var.stop();
        }
        com.tencent.mm.plugin.finder.live.view.b9 b9Var = this.f103533w;
        if (b9Var != null) {
            b9Var.F1();
        }
        ji1.h0.b();
        com.tencent.mm.sdk.platformtools.m2.j(this.f103529s, "onStop resumeFloatBall", null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
    }
}
