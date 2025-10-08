package lh2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298166d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(NearbyPersonV1UIC nearbyPersonV1UIC) {
        super(0);
        this.f298166d = nearbyPersonV1UIC;
    }

    @Override // di5.a
    public Object invoke() {
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298166d;
        AppCompatActivity activity = nearbyPersonV1UIC.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        NearbyHomeUIC nearbyHomeUIC = (NearbyHomeUIC) d05.z.f207384a.a(activity).a(NearbyHomeUIC.class);
        nearbyHomeUIC.getClass();
        if (g12.g.f235098a.b()) {
            nearbyHomeUIC.E3(1006);
        } else {
            nearbyHomeUIC.E3(1001);
        }
        nearbyPersonV1UIC.B = false;
        return f0.f319900a;
    }
}
