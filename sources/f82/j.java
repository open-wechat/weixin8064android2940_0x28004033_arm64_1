package f82;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f227253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f227254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f227255f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f227256g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(View view, boolean z16, boolean z17, View view2) {
        super(0);
        this.f227253d = view;
        this.f227254e = z16;
        this.f227255f = z17;
        this.f227256g = view2;
    }

    @Override // di5.a
    public Object invoke() {
        View view;
        m2.j("FinderLiveSurfaceViewService", "timeOutCompleteBlock", null);
        View view2 = this.f227253d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToLiveRoom$2", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/fluent/performer/FinderLiveSurfaceViewService$changeSurfaceViewToLiveRoom$2", "invoke", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        if ((this.f227254e || !this.f227255f) && (view = this.f227256g) != null) {
            ah0.v.A(view);
        }
        return oh5.f0.f319900a;
    }
}
