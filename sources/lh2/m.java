package lh2;

import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import yt4.l0;

/* loaded from: classes9.dex */
public final class m implements l0 {

    /* renamed from: a */
    public final /* synthetic */ NearbyPersonV1UIC f298159a;

    public m(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298159a = nearbyPersonV1UIC;
    }

    @Override // yt4.l0
    public final void onOp(Boolean bool) {
        kotlin.jvm.internal.o.d(bool);
        boolean zBooleanValue = bool.booleanValue();
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298159a;
        if (zBooleanValue) {
            nearbyPersonV1UIC.E3();
        } else {
            nearbyPersonV1UIC.K3();
        }
    }
}
