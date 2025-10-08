package ox0;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class i1 implements ru0.c {

    /* renamed from: d */
    public final /* synthetic */ String f322893d;

    /* renamed from: e */
    public final /* synthetic */ boolean f322894e;

    /* renamed from: f */
    public final /* synthetic */ int f322895f;

    /* renamed from: g */
    public final /* synthetic */ di5.l f322896g;

    public i1(String str, boolean z16, int i16, di5.l lVar) {
        this.f322893d = str;
        this.f322894e = z16;
        this.f322895f = i16;
        this.f322896g = lVar;
    }

    @Override // ru0.c
    public final boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ((rd5.t0) rd5.t0.f344539d).B(h1.f322888d);
        m2.j("MicroMsg.OpenIMKefuLocationReqController", "LocationGet isOk = %s, talkUsername = %s, useWgs84 = %s, fromScene = %s", Boolean.valueOf(z16), this.f322893d, Boolean.valueOf(this.f322894e), Integer.valueOf(this.f322895f));
        if (!z16) {
            return false;
        }
        String str = "WGS84";
        if (i16 != 0 && i16 == 1) {
            str = "GCJ02";
        }
        String str2 = str;
        double d19 = f16;
        double d26 = f17;
        String kfUsername = this.f322893d;
        int i17 = this.f322895f;
        di5.l successCallback = this.f322896g;
        kotlin.jvm.internal.o.g(kfUsername, "kfUsername");
        kotlin.jvm.internal.o.g(successCallback, "successCallback");
        LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
        if (lifecycleScope != null) {
            us4.i.d(lifecycleScope, null, new m1(kfUsername, str2, d19, d26, d17, i17, successCallback, null), 1, null);
        }
        return false;
    }
}
