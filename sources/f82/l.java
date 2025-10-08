package f82;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.tencent.mm.live.core.view.FinderLiveSurfaceView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class l implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f227266d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f227267e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Activity f227268f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ni0.s f227269g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ FinderLiveSurfaceView f227270h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ View f227271i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ d15.v f227272m;

    public l(View view, j0 j0Var, Activity activity, ni0.s sVar, FinderLiveSurfaceView finderLiveSurfaceView, View view2, d15.v vVar) {
        this.f227266d = view;
        this.f227267e = j0Var;
        this.f227268f = activity;
        this.f227269g = sVar;
        this.f227270h = finderLiveSurfaceView;
        this.f227271i = view2;
        this.f227272m = vVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f227266d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToLiveRoom$3$onFirstFrameRender$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToLiveRoom$3$onFirstFrameRender$2", "run", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ni0.s sVar = this.f227269g;
        int i16 = sVar != null ? sVar.J1 : 0;
        int i17 = sVar != null ? sVar.K1 : 0;
        j0 j0Var = this.f227267e;
        Activity activity = this.f227268f;
        oh5.l lVarAa = j0.aa(j0Var, activity, i16, i17);
        int iIntValue = ((Number) lVarAa.f319907d).intValue();
        int iIntValue2 = ((Number) lVarAa.f319908e).intValue();
        m2.j("FinderLiveSurfaceViewService", "changeSurfaceViewToLiveRoom w=" + iIntValue + " h=" + iIntValue2, null);
        this.f227270h.a(iIntValue, iIntValue2);
        Window window = activity.getWindow();
        kotlin.jvm.internal.o.f(window, "getWindow(...)");
        d15.x.e(window, -16777216);
        View view2 = this.f227271i;
        if (view2 != null) {
            ah0.v.A(view2);
        }
        d15.f fVar = d15.v.f207547g;
        this.f227272m.b(false);
    }
}
