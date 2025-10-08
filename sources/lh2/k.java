package lh2;

import android.content.DialogInterface;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.nearby.NearbyHomeUIC;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import rg0.j1;

/* loaded from: classes9.dex */
public final class k implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298157d;

    public k(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298157d = nearbyPersonV1UIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        qh2.u.f337101a.b(4L);
        j1.u().d().w(4104, Boolean.TRUE);
        AppCompatActivity activity = this.f298157d.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        NearbyHomeUIC nearbyHomeUIC = (NearbyHomeUIC) d05.z.f207384a.a(activity).a(NearbyHomeUIC.class);
        nearbyHomeUIC.getClass();
        if (g12.g.f235098a.b()) {
            nearbyHomeUIC.E3(1006);
        } else {
            nearbyHomeUIC.E3(1001);
        }
    }
}
