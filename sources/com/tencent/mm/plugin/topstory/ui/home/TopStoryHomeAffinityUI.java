package com.tencent.mm.plugin.topstory.ui.home;

import android.app.ActivityManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes9.dex */
public class TopStoryHomeAffinityUI extends TopStoryHomeUI {

    /* renamed from: f */
    public final q3 f164905f = new q3(Looper.getMainLooper());

    /* renamed from: g */
    public final Runnable f164906g = new e(this);

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        HashSet hashSet = new HashSet();
        hashSet.addAll(super.importUIComponents());
        hashSet.add(d1.class);
        return hashSet;
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTaskDescription(new ActivityManager.TaskDescription(getContext().getString(R.string.k1i), fv4.a.a(getContext().getResources(), R.raw.top_story_icon, 3.0f), 0));
        if (isSupportNavigationSwipeBack()) {
            getSwipeBackLayout().setAutoResetToNoTranslucent(false);
            getSwipeBackLayout().setDragListener(new g(this));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        if (Build.VERSION.SDK_INT >= 31) {
            setTheme(R.style.rq);
        }
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f164905f.removeCallbacks(this.f164906g);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        this.f164905f.removeCallbacks(this.f164906g);
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onStop() {
        super.onStop();
        q3 q3Var = this.f164905f;
        Runnable runnable = this.f164906g;
        q3Var.removeCallbacks(runnable);
        wu0.g gVar = o94.u.f317452a;
        q3Var.postDelayed(runnable, ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ba(iw1.d0.clicfg_topstory_selfkill_delay_multitask, 180000L));
    }

    @Override // com.tencent.mm.plugin.topstory.ui.home.TopStoryHomeUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
    }
}
