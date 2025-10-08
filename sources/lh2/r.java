package lh2;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import oh5.f0;
import vf2.m0;

/* loaded from: classes7.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298164d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(NearbyPersonV1UIC nearbyPersonV1UIC) {
        super(0);
        this.f298164d = nearbyPersonV1UIC;
    }

    @Override // di5.a
    public Object invoke() {
        AppCompatActivity activity = this.f298164d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ((m0) d05.z.f207384a.a(activity).a(m0.class)).D3();
        return f0.f319900a;
    }
}
