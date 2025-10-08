package dt3;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class g extends jy3.b {
    /* JADX WARN: Illegal instructions before constructor call */
    public g(Activity context, View animView, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 4) != 0 ? true : z16;
        o.g(context, "context");
        o.g(animView, "animView");
        super(context, animView, z16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f284698c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new e(this));
        this.f284698c.addListener(new f(this));
        this.f284698c.setDuration(300L);
    }

    public static final /* synthetic */ jy3.c e(g gVar) {
        SnsMethodCalculate.markStartTimeMs("access$getListener$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
        jy3.c cVar = gVar.f284699d;
        SnsMethodCalculate.markEndTimeMs("access$getListener$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
        return cVar;
    }

    public static final /* synthetic */ View f(g gVar) {
        SnsMethodCalculate.markStartTimeMs("access$getView$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
        View view = gVar.f284697b;
        SnsMethodCalculate.markEndTimeMs("access$getView$p$s1957697529", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenShrinkAnimation");
        return view;
    }
}
