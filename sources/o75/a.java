package o75;

import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.g;

/* loaded from: classes14.dex */
public final class a implements g {

    /* renamed from: a */
    public final /* synthetic */ k75.b f317247a;

    public a(k75.b bVar) {
        this.f317247a = bVar;
    }

    @Override // com.google.android.material.appbar.e
    public final void a(AppBarLayout appBarLayout, int i16) {
        boolean z16 = i16 >= 0;
        boolean z17 = appBarLayout.getTotalScrollRange() + i16 <= 0;
        b bVar = (b) this.f317247a;
        bVar.f317251g = z16;
        bVar.f317252h = z17;
    }
}
