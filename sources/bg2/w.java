package bg2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.finder.nearby.live.NearbyLiveItemConvertFactory;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes2.dex */
public final class w extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyLiveItemConvertFactory f15661d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(NearbyLiveItemConvertFactory nearbyLiveItemConvertFactory) {
        super(1);
        this.f15661d = nearbyLiveItemConvertFactory;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean z16;
        View it = (View) obj;
        kotlin.jvm.internal.o.g(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - q52.i.f333220a >= 500) {
            z16 = false;
        } else {
            m2.j("FinderFastClickHandler", "[isFastClick] true, currentClickTime:" + jCurrentTimeMillis + ", lastClickTime:" + q52.i.f333220a, null);
            z16 = true;
        }
        q52.i.f333220a = jCurrentTimeMillis;
        if (!z16) {
            ((vf2.k) ((dc5.g) bv4.n0.c(dc5.g.class))).fa(this.f15661d.baseContext, new Intent());
        }
        return oh5.f0.f319900a;
    }
}
