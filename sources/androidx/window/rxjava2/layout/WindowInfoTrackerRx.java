package androidx.window.rxjava2.layout;

import android.app.Activity;
import androidx.window.layout.WindowInfoTracker;
import cl5.b;
import cl5.c;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import kh5.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.p1;
import th5.m;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0018\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\u0018\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u00a8\u0006\b"}, d2 = {"Landroidx/window/layout/WindowInfoTracker;", "Landroid/app/Activity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "Lkh5/b;", "Landroidx/window/layout/WindowLayoutInfo;", "windowLayoutInfoObservable", "Lkh5/a;", "windowLayoutInfoFlowable", "window-rxjava2_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes14.dex */
public final class WindowInfoTrackerRx {
    public static final a windowLayoutInfoFlowable(WindowInfoTracker windowInfoTracker, Activity activity) {
        o.g(windowInfoTracker, "<this>");
        o.g(activity, "activity");
        j jVarWindowLayoutInfo = windowInfoTracker.windowLayoutInfo(activity);
        m mVar = m.f364638d;
        int i16 = c.f25036a;
        jn5.a bVar = new b(jVarWindowLayoutInfo, p1.f293215b.plus(mVar));
        int i17 = a.f289566a;
        return bVar instanceof a ? (a) bVar : new lh5.a(bVar);
    }

    public static final kh5.b windowLayoutInfoObservable(WindowInfoTracker windowInfoTracker, Activity activity) {
        o.g(windowInfoTracker, "<this>");
        o.g(activity, "activity");
        final j jVarWindowLayoutInfo = windowInfoTracker.windowLayoutInfo(activity);
        final m mVar = m.f364638d;
        return new mh5.a(new kh5.c(mVar, jVarWindowLayoutInfo) { // from class: dl5.a$$a
        });
    }
}
