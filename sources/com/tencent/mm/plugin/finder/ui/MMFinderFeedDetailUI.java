package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.view.KeyEvent;
import com.tencent.mm.autogen.events.FinderVolumeKeyEvent;
import java.util.HashSet;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/MMFinderFeedDetailUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder-base_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public abstract class MMFinderFeedDetailUI extends MMFinderUI {
    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        int keyCode = event.getKeyCode();
        if (keyCode != 24) {
            if (keyCode == 25 && event.getAction() == 0) {
                FinderVolumeKeyEvent finderVolumeKeyEvent = new FinderVolumeKeyEvent();
                finderVolumeKeyEvent.f51684g.f213989a = 25;
                finderVolumeKeyEvent.e();
            }
        } else if (event.getAction() == 0) {
            FinderVolumeKeyEvent finderVolumeKeyEvent2 = new FinderVolumeKeyEvent();
            finderVolumeKeyEvent2.f51684g.f213989a = 24;
            finderVolumeKeyEvent2.e();
        }
        return super.dispatchKeyEvent(event);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f121159m = true;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity
    public void superImportUIComponents(HashSet set) {
        kotlin.jvm.internal.o.g(set, "set");
        super.superImportUIComponents(set);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.ga.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n5.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.da.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.j6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.h6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.l6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.e6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.m5.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.g6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.t8.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.z4.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.z9.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.y4.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.p6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.b6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.h7.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.f6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.w4.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.m6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.i6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.u6.class)));
        set.add(fk2.r.class);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(yp2.b.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.j8.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.i8.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.c8.class)));
        set.add(ri2.f.class);
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.r6.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.j5.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.u4.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.g7.class)));
        set.add(d05.a0.a(kotlin.jvm.internal.i0.a(pp2.n9.class)));
    }
}
