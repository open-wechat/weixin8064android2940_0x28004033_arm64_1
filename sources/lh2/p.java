package lh2;

import android.content.DialogInterface;
import com.tencent.mm.plugin.finder.nearby.person.NearbyPersonV1UIC;
import com.tencent.mm.sdk.platformtools.l2;

/* loaded from: classes9.dex */
public final class p implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ NearbyPersonV1UIC f298162d;

    public p(NearbyPersonV1UIC nearbyPersonV1UIC) {
        this.f298162d = nearbyPersonV1UIC;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        l2.c(this.f298162d.getActivity());
    }
}
