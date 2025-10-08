package ta0;

import bv4.n0;
import com.tencent.mm.repairer.config.ting.player.RepairerConfigTingRecLocalFile;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.y3;
import com.tencent.mm.sdk.platformtools.z2;
import iw1.e0;
import pa0.f2;
import vj.j8;
import vj.q8;

/* loaded from: classes9.dex */
public final class a0 {

    /* renamed from: a */
    public static final a0 f362758a = new a0();

    /* renamed from: b */
    public static final r4 f362759b;

    /* renamed from: c */
    public static final y3 f362760c;

    /* renamed from: d */
    public static final oh5.g f362761d;

    /* renamed from: e */
    public static boolean f362762e;

    static {
        r4 mmkv = r4.H("__ting_rec_local_file_mmkv_key__");
        f362759b = mmkv;
        kotlin.jvm.internal.o.f(mmkv, "mmkv");
        f362760c = new y3(mmkv, 2592000L);
        f362761d = oh5.h.a(z.f362806d);
    }

    public final String a(String str) {
        StringBuilder sb6 = new StringBuilder("authorResult_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        return sb6.toString();
    }

    public final void b(int i16, String str) {
        ((f2) ((j8) n0.c(j8.class))).fa("MusicRec", i16, str);
    }

    public final String c(String str) {
        return wk5.n0.A(str, "/", false, 2, null) ? (String) ph5.n0.g0(wk5.n0.b0(str, new String[]{"/"}, false, 0, 6, null)) : str;
    }

    public final r4 d() {
        return (r4) ((oh5.n) f362761d).getValue();
    }

    public final int e() {
        if (((pa0.z2) ((q8) n0.c(q8.class))).Sa()) {
            return 0;
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigTingRecLocalFile());
    }

    public final String f(String str, String str2) {
        return "recResult_" + z2.a(str + '-' + str2);
    }
}
