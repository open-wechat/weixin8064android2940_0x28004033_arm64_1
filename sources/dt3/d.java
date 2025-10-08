package dt3;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class d extends jy3.b {

    /* renamed from: o, reason: collision with root package name */
    public static final c f216000o = new c(null);

    /* JADX WARN: Illegal instructions before constructor call */
    public d(Activity context, View animView, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? true : z16;
        o.g(context, "context");
        o.g(animView, "animView");
        super(context, animView, z16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f284698c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new a(this));
        this.f284698c.addListener(new b(this));
        this.f284698c.setDuration(400L);
    }

    public static final /* synthetic */ jy3.c e(d dVar) {
        SnsMethodCalculate.markStartTimeMs("access$getListener$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        jy3.c cVar = dVar.f284699d;
        SnsMethodCalculate.markEndTimeMs("access$getListener$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        return cVar;
    }

    public static final /* synthetic */ View f(d dVar) {
        SnsMethodCalculate.markStartTimeMs("access$getView$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        View view = dVar.f284697b;
        SnsMethodCalculate.markEndTimeMs("access$getView$p$s-537423224", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenExpandAnimation");
        return view;
    }
}
