package lh2;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import tw4.g4;
import tw4.o4;

/* loaded from: classes.dex */
public final class z implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public static final z f298172d = new z();

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            g4Var.a(1, R.string.f48441h74);
            g4Var.a(2, R.string.f48442h75);
            g4Var.a(3, R.string.f48439h72);
            g4Var.a(4, R.string.h76);
            g4Var.a(5, R.string.f48440h73);
        }
        m2.j("NearbyPersonUIC", "showLiveBottomSheet create menu.", null);
    }
}
