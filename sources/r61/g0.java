package r61;

import android.text.TextUtils;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.udr.api.WxUdrResource;
import com.tencent.mm.udr.r0;
import com.tencent.mm.vfs.w6;

/* loaded from: classes.dex */
public final class g0 {

    /* renamed from: b */
    public static long f342772b;

    /* renamed from: a */
    public static final g0 f342771a = new g0();

    /* renamed from: c */
    public static final oh5.g f342773c = oh5.h.a(f0.f342764d);

    public final String a() throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j16 = jCurrentTimeMillis - f342772b;
        oh5.g gVar = f342773c;
        if (j16 < 60000) {
            return ((r4) ((oh5.n) gVar).getValue()).getString("key_ignore_frequency_config", "");
        }
        f342772b = jCurrentTimeMillis;
        WxUdrResource wxUdrResourceMa = ((r0) ((com.tencent.mm.udr.e0) n0.c(com.tencent.mm.udr.e0.class))).ma("ilinkres_11f07170", "IgnoreFrequencyCheckWhiteListJson");
        if (wxUdrResourceMa == null || TextUtils.isEmpty(wxUdrResourceMa.getPath())) {
            return ((r4) ((oh5.n) gVar).getValue()).getString("key_ignore_frequency_config", "");
        }
        String strN = w6.N(wxUdrResourceMa.getPath());
        if (strN != null) {
            if (!(strN.length() == 0)) {
                ((r4) ((oh5.n) gVar).getValue()).putString("key_ignore_frequency_config", strN);
            }
        }
        return strN;
    }
}
