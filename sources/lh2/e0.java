package lh2;

import android.view.View;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import java.util.ArrayList;
import yt4.e1;
import yt4.g0;
import yt4.h0;
import yt4.n0;

/* loaded from: classes9.dex */
public final class e0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NearbyPersonV1UIC f298132d;

    public e0(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298132d = nearbyPersonV1UIC;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$showPermissionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        NearbyPersonV1UIC nearbyPersonV1UIC = this.f298132d;
        if (nearbyPersonV1UIC.C3()) {
            if (!((e1) ((n0) bv4.n0.c(n0.class))).sa(h0.LOCAION, g0.f439609t)) {
                NearbyPersonV1UIC.B3(nearbyPersonV1UIC);
            }
        } else {
            nearbyPersonV1UIC.I3();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/nearby/person/NearbyPersonV1UIC$showPermissionView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
