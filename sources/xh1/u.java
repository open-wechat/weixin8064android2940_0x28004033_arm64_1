package xh1;

import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.repairer.config.ting.RepairerConfigFloatBallAnimationInterpolator;
import com.tencent.mm.sdk.platformtools.a3;
import v55.c1;

/* loaded from: classes3.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public static final u f423793a = new u();

    /* renamed from: b, reason: collision with root package name */
    public static final int f423794b = a3.a(R.color.UN_BW_0_Alpha_0_5);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f423795c = oh5.h.a(p.f423771d);

    /* renamed from: d, reason: collision with root package name */
    public static final oh5.g f423796d = oh5.h.a(q.f423772d);

    /* renamed from: e, reason: collision with root package name */
    public static final oh5.g f423797e = oh5.h.a(n.f423769d);

    static {
        oh5.h.a(o.f423770d);
    }

    public final Interpolator a() {
        int iG = c1.f378898a.g(new RepairerConfigFloatBallAnimationInterpolator());
        return iG != 1 ? iG != 2 ? iG != 3 ? iG != 4 ? iG != 5 ? lw4.h.f301234a.c() : new PathInterpolator(0.0f, 0.0f, 0.58f, 1.0f) : lw4.h.f301234a.b() : new AccelerateDecelerateInterpolator() : new DecelerateInterpolator() : lw4.h.f301234a.c();
    }
}
