package com.tencent.mm.plugin.finder.webview;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\n\u0018\u00002\u00020\u0001J\b\u0010\u0003\u001a\u00020\u0002H\u0007J\b\u0010\u0004\u001a\u00020\u0002H\u0007J\b\u0010\u0005\u001a\u00020\u0002H\u0007J\b\u0010\u0006\u001a\u00020\u0002H\u0007\u00a8\u0006\u0007"}, d2 = {"com/tencent/mm/plugin/finder/webview/FinderWebViewDialogWrapper$lifecycleObserver$1", "Landroidx/lifecycle/x;", "Loh5/f0;", "onResume", "onPause", "onStop", "onDestroy", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderWebViewDialogWrapper$lifecycleObserver$1 implements androidx.lifecycle.x {
    public FinderWebViewDialogWrapper$lifecycleObserver$1(u uVar) {
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_DESTROY)
    public final void onDestroy() {
        m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onDestroy", null);
        throw null;
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_PAUSE)
    public final void onPause() {
        m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onPause", null);
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_RESUME)
    public final void onResume() {
        m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onResume", null);
    }

    @androidx.lifecycle.l0(androidx.lifecycle.m.ON_STOP)
    public final void onStop() {
        m2.j("Finder.AdCenterDialog", "OnLifecycleEvent onStop", null);
    }
}
