package ux1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponentActivity;
import com.tencent.mm.ui.component.UIComponentFragment;
import java.lang.ref.WeakReference;

/* loaded from: classes14.dex */
public final class g implements ie0.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h f376727a;

    public g(h hVar) {
        this.f376727a = hVar;
    }

    @Override // ie0.d
    public void a(String str, String str2, String str3, Object obj, Object obj2) {
    }

    @Override // ie0.d
    public void b(String str, String str2, String str3, Object obj, Object[] objArr) {
        if (str == null || !wk5.i0.w(str, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHomeUIC$fragmentChangeObserver$", false)) {
            return;
        }
        boolean zB = kotlin.jvm.internal.o.b("onUserVisibleFragmentChange", str2);
        h hVar = this.f376727a;
        if (zB && kotlin.jvm.internal.o.b("(ZILcom/tencent/mm/plugin/finder/ui/fragment/FinderHomeTabFragment;)V", str3)) {
            if (objArr == null || objArr.length < 3) {
                return;
            }
            Object obj2 = objArr[0];
            kotlin.jvm.internal.o.e(obj2, "null cannot be cast to non-null type kotlin.Boolean");
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            Object obj3 = objArr[1];
            kotlin.jvm.internal.o.e(obj3, "null cannot be cast to non-null type kotlin.Int");
            int iIntValue = ((Integer) obj3).intValue();
            Object obj4 = objArr[2];
            kotlin.jvm.internal.o.e(obj4, "null cannot be cast to non-null type com.tencent.mm.ui.component.UIComponentFragment");
            UIComponentFragment uIComponentFragment = (UIComponentFragment) obj4;
            if (zBooleanValue) {
                if (iIntValue == hVar.f376737h) {
                    hVar.f376736g = new WeakReference(uIComponentFragment);
                    return;
                }
                return;
            } else {
                if (iIntValue == hVar.f376738i) {
                    new WeakReference(uIComponentFragment);
                    hVar.getClass();
                    return;
                }
                return;
            }
        }
        if (!kotlin.jvm.internal.o.b("onFragmentChange", str2) || !kotlin.jvm.internal.o.b("(IIII)V", str3) || objArr == null || objArr.length < 4) {
            return;
        }
        Object obj5 = objArr[0];
        kotlin.jvm.internal.o.e(obj5, "null cannot be cast to non-null type kotlin.Int");
        hVar.f376738i = ((Integer) obj5).intValue();
        Object obj6 = objArr[1];
        kotlin.jvm.internal.o.e(obj6, "null cannot be cast to non-null type kotlin.Int");
        hVar.f376737h = ((Integer) obj6).intValue();
        if (obj != null) {
            UIComponentFragment uIComponentFragmentB = hVar.b(obj, hVar.f376737h);
            UIComponentFragment uIComponentFragmentC = hVar.c(obj, hVar.f376738i);
            UIComponentActivity uIComponentActivityA = h.a(hVar, obj);
            kotlin.jvm.internal.o.e(uIComponentActivityA, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            MMActivity mMActivity = (MMActivity) uIComponentActivityA;
            WeakReference weakReference = hVar.f376735f;
            if ((weakReference != null ? (UIComponentActivity) weakReference.get() : null) == null) {
                hVar.f376735f = new WeakReference(mMActivity);
            }
            sx1.f fVar = hVar.f376734e;
            if (fVar != null) {
                String name = uIComponentFragmentB != null ? uIComponentFragmentB.getClass().getName() : null;
                if (!kotlin.jvm.internal.o.b(name, uIComponentFragmentC != null ? uIComponentFragmentC.getClass().getName() : null) || name == null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    StringBuilder sb6 = new StringBuilder("switchFragment, cur=");
                    sb6.append(uIComponentFragmentB != null ? uIComponentFragmentB.getClass().getName() : null);
                    sb6.append(", last=");
                    sb6.append(uIComponentFragmentC != null ? uIComponentFragmentC.getClass().getName() : null);
                    m2.j("HABBYGE-MALI.FinderHomeMonitor", sb6.toString(), null);
                    if (uIComponentFragmentC != null) {
                        fVar.a(mMActivity, uIComponentFragmentC, jCurrentTimeMillis, 1);
                    }
                    if (uIComponentFragmentB != null) {
                        fVar.b(mMActivity, uIComponentFragmentB, jCurrentTimeMillis, 0);
                    }
                }
            }
        }
    }
}
