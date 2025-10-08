package we2;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f391424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f391425e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Activity activity, BaseFinderFeed baseFinderFeed) {
        super(1);
        this.f391424d = activity;
        this.f391425e = baseFinderFeed;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Activity activity = this.f391424d;
            activity.finish();
            xa0.g0 g0Var = (xa0.g0) bv4.n0.c(xa0.g0.class);
            Bundle bundle = new Bundle();
            bundle.putString("feed_id", ah0.v.t(this.f391425e.getItemId()));
            ((wa0.h0) g0Var).Ba(activity, 123, bundle);
        }
        return oh5.f0.f319900a;
    }
}
