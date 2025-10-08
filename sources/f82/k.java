package f82;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import android.widget.FrameLayout;
import com.tencent.mm.live.core.view.FinderLiveSurfaceView;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f227258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f227259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f227260f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ni0.s f227261g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSurfaceView f227262h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ FrameLayout f227263i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ View f227264m;

    public k(View view, j0 j0Var, Activity activity, ni0.s sVar, FinderLiveSurfaceView finderLiveSurfaceView, FrameLayout frameLayout, View view2) {
        this.f227258d = view;
        this.f227259e = j0Var;
        this.f227260f = activity;
        this.f227261g = sVar;
        this.f227262h = finderLiveSurfaceView;
        this.f227263i = frameLayout;
        this.f227264m = view2;
    }

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        up2.e eVar = up2.g.f374700a;
        if (eVar != null) {
            eVar.j();
        }
        View view = this.f227258d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToLiveRoom$3$onFirstFrameRender$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToLiveRoom$3$onFirstFrameRender$1$1", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ni0.s sVar = this.f227261g;
        int i16 = sVar != null ? sVar.J1 : 0;
        int i17 = sVar != null ? sVar.K1 : 0;
        j0 j0Var = this.f227259e;
        Activity activity = this.f227260f;
        oh5.l lVarAa = j0.aa(j0Var, activity, i16, i17);
        this.f227262h.a(((Number) lVarAa.f319907d).intValue(), ((Number) lVarAa.f319908e).intValue());
        Window window = activity.getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        d15.x.e(window, -16777216);
        this.f227263i.removeView(this.f227264m);
    }
}
