package pj;

import android.content.pm.PackageInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dj.b0;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class g {

    /* renamed from: a, reason: collision with root package name */
    public static final g f327727a = new g();

    /* renamed from: b, reason: collision with root package name */
    public static final oh5.g f327728b = oh5.h.a(d.f327724d);

    /* renamed from: c, reason: collision with root package name */
    public static final oh5.g f327729c = oh5.h.a(f.f327726d);

    public final boolean a(String str, long j16) {
        PackageInfo packageInfoA;
        int i16 = (str == null || (packageInfoA = zc1.b.a(a3.f181960a, str)) == null) ? 0 : packageInfoA.versionCode;
        m2.j("MagicAdCommonUtils", "checkPkgVersionOk, pkg: " + str + ", pkgVersion: " + i16 + ", minVersion: " + j16, null);
        return ((long) i16) >= j16;
    }

    public final b0 b(String adPosId) {
        o.g(adPosId, "adPosId");
        b0 b0Var = b0.f211801h;
        if (o.b(adPosId, "3129000639557638")) {
            return b0Var;
        }
        b0 b0Var2 = b0.f211802i;
        if (o.b(adPosId, "9149505629256890")) {
            return b0Var2;
        }
        b0 b0Var3 = b0.f211803m;
        if (o.b(adPosId, "6149404629250842")) {
            return b0Var3;
        }
        b0 b0Var4 = b0.f211804n;
        if (o.b(adPosId, "1129709619951853")) {
            return b0Var4;
        }
        b0 b0Var5 = b0.f211805o;
        if (o.b(adPosId, "6149005689753884")) {
            return b0Var5;
        }
        return o.b(adPosId, "8199405689756825") ? b0.f211806p : b0.f211800g;
    }
}
