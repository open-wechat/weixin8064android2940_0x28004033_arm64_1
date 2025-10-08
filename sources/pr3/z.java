package pr3;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMPageControlView;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.HashMap;
import java.util.LinkedList;
import wq4.q84;
import wq4.s84;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final FrameLayout f330394a;

    /* renamed from: b, reason: collision with root package name */
    public final mt3.y f330395b;

    /* renamed from: c, reason: collision with root package name */
    public final ct3.a f330396c;

    /* renamed from: f, reason: collision with root package name */
    public int f330399f;

    /* renamed from: h, reason: collision with root package name */
    public u f330401h;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f330397d = oh5.h.a(new y(this));

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f330398e = oh5.h.a(new x(this));

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f330400g = new HashMap();

    /* renamed from: i, reason: collision with root package name */
    public final LinkedList f330402i = new LinkedList();

    /* renamed from: j, reason: collision with root package name */
    public final LinkedList f330403j = new LinkedList();

    public z(FrameLayout frameLayout, mt3.y yVar, ct3.a aVar) {
        this.f330394a = frameLayout;
        this.f330395b = yVar;
        this.f330396c = aVar;
    }

    public final void a(int i16, int i17, LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("calculateSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        mt3.y yVar = this.f330395b;
        LinkedList linkedListF = yVar != null ? yVar.f() : null;
        if (linkedListF == null || linkedListF.isEmpty()) {
            SnsMethodCalculate.markEndTimeMs("calculateSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
            return;
        }
        int size = linkedListF.size();
        for (int i18 = 0; i18 < size; i18++) {
            Object obj = linkedListF.get(i18);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            ct3.b bVar = new ct3.b(0, 0, 0, 0, 15, null);
            a0 a0Var = m0.f330304s;
            s84 s84Var = ((q84) obj).f408109p;
            a0Var.a(s84Var.f409681d, s84Var.f409682e, i16, i17, true, bVar);
            linkedList.add(bVar);
        }
        SnsMethodCalculate.markEndTimeMs("calculateSizeData", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
    }

    public final void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("doExposureCount", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        HashMap map = this.f330400g;
        Integer num = (Integer) map.get(Integer.valueOf(i16));
        if ((num == null) || (num != null && num.intValue() == 0)) {
            map.put(Integer.valueOf(i16), 1);
        } else {
            map.put(Integer.valueOf(i16), Integer.valueOf(num.intValue() + 1));
        }
        SnsMethodCalculate.markEndTimeMs("doExposureCount", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
    }

    public final ViewGroup c() {
        SnsMethodCalculate.markStartTimeMs("getCurrentViewGroup", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        u uVar = this.f330401h;
        View viewE = uVar != null ? uVar.e(this.f330399f) : null;
        ViewGroup viewGroup = viewE instanceof ViewGroup ? (ViewGroup) viewE : null;
        SnsMethodCalculate.markEndTimeMs("getCurrentViewGroup", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        return viewGroup;
    }

    public final MMPageControlView d() {
        SnsMethodCalculate.markStartTimeMs("getPageControlView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        MMPageControlView mMPageControlView = (MMPageControlView) ((oh5.n) this.f330398e).getValue();
        SnsMethodCalculate.markEndTimeMs("getPageControlView", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        return mMPageControlView;
    }

    public final MMViewPager e() {
        SnsMethodCalculate.markStartTimeMs("getViewPager", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        MMViewPager mMViewPager = (MMViewPager) ((oh5.n) this.f330397d).getValue();
        SnsMethodCalculate.markEndTimeMs("getViewPager", "com.tencent.mm.plugin.sns.ad.helper.halfscreen.AdHalfScreenMultipleMaterialHelper");
        return mMViewPager;
    }
}
