package com.tencent.mm.plugin.appbrand.widget.halfscreen;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.AppBrandHalfScreenCloseAnimationSettingEvent;
import com.tencent.mm.plugin.appbrand.config.HalfScreenConfig;
import com.tencent.mm.ui.nc;
import h21.z1;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes8.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ n0 f85948d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(n0 n0Var) {
        super(0);
        this.f85948d = n0Var;
    }

    @Override // di5.a
    public Object invoke() {
        n0 n0Var = this.f85948d;
        Activity activityU = n0Var.f85952a.U();
        if (activityU == null) {
            return null;
        }
        HalfScreenConfig halfScreenConfig = n0Var.f85952a.a0().D1;
        halfScreenConfig.getClass();
        HalfScreenConfig.CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig = HalfScreenConfig.CloseWhenClickEmptyAreaConfig.f72962f;
        HalfScreenConfig.CloseWhenClickEmptyAreaConfig closeWhenClickEmptyAreaConfig2 = halfScreenConfig.f72941i;
        boolean z16 = false;
        if (!kotlin.jvm.internal.o.b(closeWhenClickEmptyAreaConfig2, closeWhenClickEmptyAreaConfig)) {
            AppBrandHalfScreenCloseAnimationSettingEvent appBrandHalfScreenCloseAnimationSettingEvent = new AppBrandHalfScreenCloseAnimationSettingEvent();
            int iHashCode = activityU.hashCode();
            dl.t tVar = appBrandHalfScreenCloseAnimationSettingEvent.f51326g;
            tVar.f214136a = iHashCode;
            z1 style = closeWhenClickEmptyAreaConfig2.f72964e;
            kotlin.jvm.internal.o.g(style, "style");
            tVar.f214137b = Integer.valueOf(l0.f85947a[style.ordinal()] == 1 ? R.anim.a7 : nc.f196248d).intValue();
            appBrandHalfScreenCloseAnimationSettingEvent.e();
            Intent intent = new Intent();
            intent.putExtra("extra_start_by_half_screen_empty_area_click_scene", true);
            intent.addFlags(603979776);
            intent.setClass(activityU, Class.forName(closeWhenClickEmptyAreaConfig2.f72963d));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(activityU, arrayList.toArray(), "com/tencent/mm/plugin/appbrand/config/HalfScreenConfig", "performCloseHalfScreen", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            activityU.startActivity((Intent) arrayList.get(0));
            ie0.a.f(activityU, "com/tencent/mm/plugin/appbrand/config/HalfScreenConfig", "performCloseHalfScreen", "(Landroid/app/Activity;Lkotlin/jvm/functions/Function1;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
