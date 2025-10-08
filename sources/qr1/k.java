package qr1;

import com.google.android.material.appbar.AppBarLayout;

/* loaded from: classes14.dex */
public class k implements com.google.android.material.appbar.e {

    /* renamed from: a */
    public int f339309a = 0;

    /* renamed from: b */
    public final /* synthetic */ AppBarLayout f339310b;

    public k(e eVar, AppBarLayout appBarLayout) {
        this.f339310b = appBarLayout;
    }

    @Override // com.google.android.material.appbar.e
    public void a(AppBarLayout appBarLayout, int i16) {
        this.f339309a += i16;
        e.aa(e.fa(), this.f339310b, 0, this.f339309a);
    }
}
