package dt3;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class j extends jy3.b {
    /* JADX WARN: Illegal instructions before constructor call */
    public j(float f16, float f17, long j16, Activity context, View animView, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 32) != 0 ? true : z16;
        o.g(context, "context");
        o.g(animView, "animView");
        super(context, animView, z16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f16, f17);
        this.f284698c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new h(this));
        this.f284698c.addListener(new i(this));
        this.f284698c.setDuration(j16);
    }

    public static final /* synthetic */ jy3.c e(j jVar) {
        SnsMethodCalculate.markStartTimeMs("access$getListener$p$s495274197", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenValueAnimation");
        jy3.c cVar = jVar.f284699d;
        SnsMethodCalculate.markEndTimeMs("access$getListener$p$s495274197", "com.tencent.mm.plugin.sns.ad.landingpage.ui.animation.AdHalfScreenValueAnimation");
        return cVar;
    }
}
