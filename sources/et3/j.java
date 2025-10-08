package et3;

import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.sns.ad.landingpage.halfscreen.HalfScreenScrollableFrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class j extends e {

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f223915n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f223916o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f223917p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f223918q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f223915n = oh5.h.a(new g(this));
        this.f223916o = oh5.h.a(new i(this));
        this.f223917p = oh5.h.a(new h(this));
        this.f223918q = oh5.h.a(new f(this));
    }

    public final FrameLayout E3() {
        SnsMethodCalculate.markStartTimeMs("getBottomComponent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
        FrameLayout frameLayout = (FrameLayout) ((oh5.n) this.f223918q).getValue();
        SnsMethodCalculate.markEndTimeMs("getBottomComponent", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
        return frameLayout;
    }

    public final HalfScreenScrollableFrameLayout F3() {
        SnsMethodCalculate.markStartTimeMs("getBottomContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
        HalfScreenScrollableFrameLayout halfScreenScrollableFrameLayout = (HalfScreenScrollableFrameLayout) ((oh5.n) this.f223915n).getValue();
        SnsMethodCalculate.markEndTimeMs("getBottomContainer", "com.tencent.mm.plugin.sns.ad.landingpage.ui.uic.AdBottomComponentUIC");
        return halfScreenScrollableFrameLayout;
    }
}
