package t42;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes2.dex */
public final class r6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final r6 f361207d = new r6();

    public r6() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        b52.h observer = (b52.h) obj;
        kotlin.jvm.internal.o.g(observer, "observer");
        y42.l0 l0Var = observer.f12658g;
        View view = observer.f12655d;
        if (l0Var != null && view != null) {
            BaseFinderFeed baseFinderFeed = l0Var.f429616f;
            if (baseFinderFeed != null && j42.i0.y(baseFinderFeed.getFeedObject().getFeedObject(), false)) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.BaseAdFeedJumperUIC", "onPause feedId=".concat(ah0.v.t(baseFinderFeed.getItemId())), null);
            }
            l0Var.A = false;
            observer.w(view, l0Var);
        }
        return oh5.f0.f319900a;
    }
}
