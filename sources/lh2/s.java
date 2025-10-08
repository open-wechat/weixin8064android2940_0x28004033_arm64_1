package lh2;

import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import oh5.f0;

/* loaded from: classes9.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298165d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(NearbyPersonV1UIC nearbyPersonV1UIC) {
        super(0);
        this.f298165d = nearbyPersonV1UIC;
    }

    @Override // di5.a
    public Object invoke() {
        this.f298165d.getContext().finish();
        return f0.f319900a;
    }
}
