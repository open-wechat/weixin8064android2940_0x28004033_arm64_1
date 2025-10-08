package ei2;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.material.appbar.AppBarLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.jvm.internal.e0;

/* loaded from: classes9.dex */
public final class s implements com.google.android.material.appbar.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f221583a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ e0 f221584b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x f221585c;

    public s(e0 e0Var, e0 e0Var2, x xVar) {
        this.f221583a = e0Var;
        this.f221584b = e0Var2;
        this.f221585c = xVar;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        if (appBarLayout != null) {
            int height = appBarLayout.getHeight();
            float f16 = height * 1;
            e0 e0Var = this.f221583a;
            e0Var.f292774d = f16 / 3.0f;
            e0 e0Var2 = this.f221584b;
            e0Var2.f292774d = f16 / 6.0f;
            int height2 = appBarLayout.getHeight() + i16;
            float f17 = e0Var.f292774d;
            x xVar = this.f221585c;
            float fB3 = x.B3(xVar, height2, f17);
            float fB32 = x.B3(xVar, height2, e0Var2.f292774d);
            View viewFindViewById = xVar.getContext().findViewById(R.id.nv_);
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(fB32));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "updateTabListBackground", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                viewFindViewById.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/nearby/ui/special/uic/FinderLiveThemeActionBarUIC", "updateTabListBackground", "(F)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
            ImageView imageView = xVar.f221597h;
            if (imageView == null) {
                kotlin.jvm.internal.o.o("headerBgView");
                throw null;
            }
            imageView.setAlpha(fB3);
            TextView textView = xVar.f221598i;
            if (textView == null) {
                kotlin.jvm.internal.o.o("headerTitleTextView");
                throw null;
            }
            textView.setAlpha(fB3);
            ImageView imageView2 = xVar.f221595f;
            if (imageView2 == null) {
                kotlin.jvm.internal.o.o("themeHeaderBgView");
                throw null;
            }
            imageView2.setAlpha((1.0f - fB3) * 0.5f);
            m2.j(d05.o.TAG, "onOffsetChanged: " + height2 + " mainAlpha: " + fB3 + " tabListAlpha: " + fB32 + " initHeaderHeight: " + height + " mainOffestHeight: " + e0Var.f292774d + " tabListOffestHeight: " + e0Var2.f292774d, null);
        }
    }
}
