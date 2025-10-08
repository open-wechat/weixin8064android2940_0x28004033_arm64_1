package kk3;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;
import java.io.File;

/* loaded from: classes4.dex */
public final class h {

    /* renamed from: a */
    public static final h f290933a;

    static {
        h hVar = new h();
        f290933a = hVar;
        m2.j("MicroMsg.MediaFilePathUtil", "useMediaTempPath:" + hVar.f(), null);
        ((rd5.t0) rd5.t0.f344539d).g(g.f290931d);
    }

    public static /* synthetic */ String d(h hVar, String str, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = null;
        }
        if ((i16 & 2) != 0) {
            str2 = null;
        }
        return hVar.c(str, str2);
    }

    public final String a(String biz) {
        kotlin.jvm.internal.o.g(biz, "biz");
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0(biz);
        if (!r6VarI0.m()) {
            r6VarI0.H();
        }
        String strT = r6VarI0.t();
        kotlin.jvm.internal.o.f(strT, "getPath(...)");
        return strT;
    }

    public final String b(String biz) {
        kotlin.jvm.internal.o.g(biz, "biz");
        r7 r7Var = q7.f199827a;
        String str = vj0.b.i0("media") + File.separator + biz;
        w6.v(str);
        return str;
    }

    public final String c(String str, String str2) {
        if (str2 == null) {
            str2 = String.valueOf(System.currentTimeMillis());
        }
        if (TextUtils.isEmpty(str)) {
            r7 r7Var = q7.f199827a;
            return vj0.b.i0("media") + File.separator + str2;
        }
        kotlin.jvm.internal.o.d(str);
        return b(str) + File.separator + str2;
    }

    public final String[] e(String biz, String... desc) {
        kotlin.jvm.internal.o.g(biz, "biz");
        kotlin.jvm.internal.o.g(desc, "desc");
        String strB = b(biz);
        long jCurrentTimeMillis = System.currentTimeMillis();
        int length = desc.length;
        String[] strArr = new String[length];
        for (int i16 = 0; i16 < length; i16++) {
            strArr[i16] = strB + File.separator + desc[i16] + '_' + jCurrentTimeMillis;
        }
        return strArr;
    }

    public final boolean f() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_file_temp_path, true);
    }
}
