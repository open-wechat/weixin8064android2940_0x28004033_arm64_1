package y62;

import android.view.View;

/* loaded from: classes3.dex */
public final class j implements i40.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k f430946a;

    public j(k kVar) {
        this.f430946a = kVar;
    }

    @Override // i40.s
    public void a(View view) {
        k kVar = this.f430946a;
        com.tencent.mm.sdk.platformtools.m2.j(kVar.f431055m, "start lite app succ", null);
        kVar.f431060r = true;
        kVar.getClass();
        ld2.u.d(kVar, kotlinx.coroutines.p1.f293216c, null, new i(kVar, null), 2, null);
    }

    @Override // i40.s
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f430946a.f431055m, "start lite app failed", null);
    }
}
