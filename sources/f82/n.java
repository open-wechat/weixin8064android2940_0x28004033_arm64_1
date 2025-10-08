package f82;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f227289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f227290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ d15.v f227291f;

    public n(View view, Activity activity, d15.v vVar) {
        this.f227289d = view;
        this.f227290e = activity;
        this.f227291f = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Window window;
        View view = this.f227289d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToMultiStreamLiveRoom$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToMultiStreamLiveRoom$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        Activity activity = this.f227290e;
        if (activity != null && (window = activity.getWindow()) != null) {
            d15.x.e(window, -16777216);
        }
        d15.v vVar = this.f227291f;
        if ((vVar == null || vVar.f207554e) ? false : true) {
            d15.f fVar = d15.v.f207547g;
            vVar.b(false);
        }
    }
}
