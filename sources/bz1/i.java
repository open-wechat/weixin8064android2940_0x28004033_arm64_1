package bz1;

import com.tencent.mm.plugin.ext.provider.ExtControlProviderNearBy;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes9.dex */
public class i implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ ExtControlProviderNearBy f18709d;

    public i(ExtControlProviderNearBy extControlProviderNearBy) {
        this.f18709d = extControlProviderNearBy;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ExtControlProviderNearBy extControlProviderNearBy = this.f18709d;
        if (extControlProviderNearBy.f94367w) {
            return false;
        }
        extControlProviderNearBy.f94367w = true;
        if (z16) {
            j1.d().g(new sb3.f(extControlProviderNearBy.f94359o, f16, f17, (int) d17, i16, "", ""));
            return false;
        }
        m2.e("MicroMsg.ExtControlProviderNearBy", "get location failed", null);
        ExtControlProviderNearBy.n(extControlProviderNearBy);
        extControlProviderNearBy.f94364t.countDown();
        return false;
    }
}
