package wf0;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import qr.v0;
import qr.w0;
import xu4.a0;

/* loaded from: classes6.dex */
public abstract class e {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f391540a = new a0();

    /* renamed from: b, reason: collision with root package name */
    public static final a0 f391541b = new a0();

    public static a0 a() {
        ((yf0.f) ((v0) n0.c(v0.class))).requireAccountInitialized();
        return f391540a;
    }

    public static a0 b() {
        ((mf0.e) ((w0) n0.c(w0.class))).requireAccountInitialized();
        return f391541b;
    }

    public static int c() {
        int iO = x8.O(qy1.d.g().j("clicfg_kara_data_clean_days", "-1", false, true), -1);
        if (iO == -1) {
            return 30;
        }
        return iO;
    }

    public static long d(long j16) {
        return j16 - ((((e() * 1000) * 60) * 60) * 24);
    }

    public static int e() {
        int iO = x8.O(qy1.d.g().j("clicfg_kara_vaild_days", "-1", false, true), -1);
        if (iO == -1) {
            return 21;
        }
        return iO;
    }
}
