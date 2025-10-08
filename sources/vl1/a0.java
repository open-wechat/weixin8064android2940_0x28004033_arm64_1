package vl1;

import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.channels.ReadableByteChannel;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Map;
import ph5.c1;

/* loaded from: classes10.dex */
public abstract class a0 {

    /* renamed from: a */
    public static final Map f384209a;

    /* renamed from: b */
    public static final boolean f384210b;

    /* renamed from: c */
    public static final ThreadLocal f384211c;

    /* renamed from: d */
    public static final Integer[] f384212d;

    static {
        wl1.e eVar = new wl1.e();
        f384209a = c1.j(new oh5.l(43, eVar), new oh5.l(62, eVar), new oh5.l(44, eVar), new oh5.l(486539313, eVar), new oh5.l(34, new wl1.f()), new oh5.l(3, new wl1.d()), new oh5.l(49, new wl1.b()), new oh5.l(268435505, new wl1.a()));
        f384210b = qy1.d.g().l("clicfg_mm_bg_task_scheduler_calc_wx_service_enable", false, true, true);
        f384211c = new ThreadLocal();
        f384212d = new Integer[]{7, 8, 9, 10};
    }

    public static final boolean a() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_attachment_duplicate_file_linkify, false);
    }

    public static final byte[] b(String str) throws IllegalAccessException, NoSuchAlgorithmException, IOException, IllegalArgumentException, InvocationTargetException {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(4096);
        ThreadLocal threadLocal = f384211c;
        Object messageDigest = threadLocal.get();
        if (messageDigest == null) {
            messageDigest = MessageDigest.getInstance("SHA-1");
            kotlin.jvm.internal.o.f(messageDigest, "getInstance(...)");
            threadLocal.set(messageDigest);
        }
        MessageDigest messageDigest2 = (MessageDigest) messageDigest;
        ReadableByteChannel readableByteChannelH = w6.H(str);
        while (readableByteChannelH.read(byteBufferAllocateDirect) >= 0) {
            try {
                byteBufferAllocateDirect.flip();
                messageDigest2.update(byteBufferAllocateDirect);
                byteBufferAllocateDirect.clear();
            } finally {
            }
        }
        ai5.b.a(readableByteChannelH, null);
        byte[] bArrDigest = messageDigest2.digest();
        kotlin.jvm.internal.o.f(bArrDigest, "digest(...)");
        return bArrDigest;
    }

    public static final boolean c() {
        return kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_download_migration_linkify_04", "0", false, true));
    }

    public static final String d(String str) {
        if (!wk5.i0.w(str, "wcf://", false)) {
            return wk5.i0.w(str, "/storage/emulated/0/tencent/MicroMsg/", false) ? i(wk5.n0.T(str, "/storage/emulated/0/tencent/MicroMsg/")) : i(str);
        }
        String strSubstring = "";
        String strU = wk5.i0.u(str, "wcf://", "", false);
        int length = strU.length();
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                break;
            }
            if (!(strU.charAt(i16) == '/')) {
                strSubstring = strU.substring(i16);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                break;
            }
            i16++;
        }
        return (String) vk5.d0.g(wk5.n0.c0(strSubstring, new char[]{'/'}, false, 0, 6, null), 0, z.f384292d);
    }

    public static final long e() {
        String strIa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ia("clicfg_file_index_rescan", "0");
        kotlin.jvm.internal.o.f(strIa, "getExpt(...)");
        Long lH = wk5.h0.h(strIa);
        if (lH != null) {
            return lH.longValue();
        }
        return 0L;
    }

    public static final boolean f() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_all_duplicate_file_linkify, false);
    }

    public static final boolean g() {
        return kotlin.jvm.internal.o.b("1", qy1.d.g().j("clicfg_linkify_failed_killself", "0", false, true));
    }

    public static final long h(long j16) {
        if (j16 < 1000000) {
            return j16;
        }
        if (j16 < 10000000) {
            return 1000000L;
        }
        return j16 - 9000000;
    }

    public static final String i(String str) {
        String strSubstring;
        int length = str.length();
        int i16 = 0;
        while (true) {
            if (i16 >= length) {
                strSubstring = "";
                break;
            }
            if (!(str.charAt(i16) == '/')) {
                strSubstring = str.substring(i16);
                kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
                break;
            }
            i16++;
        }
        return (String) vk5.d0.g(wk5.n0.c0(wk5.i0.u(strSubstring, "Download/", "Download/Download/", false), new char[]{'/'}, false, 0, 6, null), 1, y.f384291d);
    }
}
