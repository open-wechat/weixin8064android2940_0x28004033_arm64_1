package ra0;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import ho4.j0;
import ho4.k0;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final double f343683a;

    /* renamed from: b, reason: collision with root package name */
    public final double f343684b;

    /* renamed from: c, reason: collision with root package name */
    public long f343685c;

    /* renamed from: d, reason: collision with root package name */
    public long f343686d;

    /* renamed from: e, reason: collision with root package name */
    public e f343687e;

    /* renamed from: f, reason: collision with root package name */
    public String f343688f = "";

    /* renamed from: g, reason: collision with root package name */
    public y71.h f343689g;

    /* renamed from: h, reason: collision with root package name */
    public v0 f343690h;

    /* renamed from: i, reason: collision with root package name */
    public j0 f343691i;

    public i(double d16, double d17) {
        this.f343683a = d16;
        this.f343684b = d17;
    }

    public final void a() {
        j0 j0Var = this.f343691i;
        if (j0Var != null) {
            ((k0) n0.c(k0.class)).nh(j0Var);
            this.f343691i = null;
        }
    }

    public final double b() {
        long j16 = this.f343685c;
        if (j16 <= 0) {
            return 0.0d;
        }
        long j17 = this.f343686d;
        if (j17 <= 0 || j17 <= j16) {
            return 0.0d;
        }
        return (j17 - j16) / 1000.0d;
    }

    public final String c(int i16, boolean z16) {
        String strB = q7.b("TingAudioCache");
        if (strB == null) {
            strB = "";
        }
        String strConcat = strB.concat("/TingAudioRecord/UploadTemp/");
        if (!w6.k(strConcat)) {
            w6.v(strConcat);
        }
        if (!z16) {
            return strConcat + i16 + ".mp3";
        }
        String strI = w6.i(strConcat + i16 + ".mp3", true);
        return strI == null ? "" : strI;
    }
}
