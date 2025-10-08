package w52;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.o;

/* loaded from: classes.dex */
public final class f extends o9.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f389036a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ float f389037b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ float f389038c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ float f389039d;

    public f(g gVar, float f16, float f17, float f18) {
        this.f389036a = gVar;
        this.f389037b = f16;
        this.f389038c = f17;
        this.f389039d = f18;
    }

    @Override // o9.c
    public void a(View view, float f16) {
        float fMax;
        o.g(view, "view");
        boolean zIsNaN = Float.isNaN(f16);
        g gVar = this.f389036a;
        float f17 = 0.0f;
        if (zIsNaN) {
            fMax = 0.0f;
        } else {
            boolean zA = gVar.a();
            float height = view.getHeight();
            float fMax2 = Math.max(Math.min(Math.abs(zA ? height * (1.0f - Math.abs(f16)) : height * f16) / this.f389037b, 1.0f), 0.0f);
            f17 = fMax2;
            fMax = Math.max(Math.min((fMax2 - 0.5f) * 2.0f, 1.0f), 0.0f);
        }
        m2.j("FinderLiveBottomSheet", "onSlide " + f16 + ", percent:" + f17 + ", arrowPercent:" + fMax, null);
        ViewGroup.LayoutParams layoutParams = gVar.f389055p.getLayoutParams();
        o.f(layoutParams, "getLayoutParams(...)");
        float f18 = this.f389039d;
        float f19 = this.f389038c;
        layoutParams.height = (int) (f19 + (f17 * (f18 - f19)));
        gVar.f389055p.setLayoutParams(layoutParams);
        View view2 = gVar.f389056q;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(fMax));
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet$enableScrollHeaderLine$1", "onSlide", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/finder/live/actionsheet/FinderLiveBottomSheet$enableScrollHeaderLine$1", "onSlide", "(Landroid/view/View;F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }

    @Override // o9.c
    public void b(View view, int i16) {
        o.g(view, "view");
        StringBuilder sb6 = new StringBuilder("onStateChanged ");
        sb6.append(i16);
        sb6.append(", isShowing:");
        g gVar = this.f389036a;
        sb6.append(gVar.f389042c.f());
        m2.j("FinderLiveBottomSheet", sb6.toString(), null);
        if (i16 == 5 && gVar.f389042c.f()) {
            gVar.f389042c.o();
        }
        if (i16 == 4 && gVar.a() && gVar.f389042c.f()) {
            gVar.f389042c.o();
        }
    }
}
