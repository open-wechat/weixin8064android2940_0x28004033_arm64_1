package io1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public static final j1 f271556a = new j1();

    /* renamed from: b, reason: collision with root package name */
    public static boolean f271557b;

    /* renamed from: c, reason: collision with root package name */
    public static boolean f271558c;

    /* renamed from: d, reason: collision with root package name */
    public static long f271559d;

    /* renamed from: e, reason: collision with root package name */
    public static long f271560e;

    public final void a() throws NoSuchAlgorithmException {
        String strK = vn.w0.k();
        long jP = r4.E("clean_status_report", rg0.j1.b().h(), 1).p("latest_chat_log_size", 0L);
        long jP2 = r4.E("clean_status_report", rg0.j1.b().h(), 1).p("latest_wechat_total_size", 0L);
        r4 r4VarE = r4.E("LATEST_STORAGE_DATA", rg0.j1.b().h(), 1);
        long jP3 = r4VarE.p("latest_clean_cache_time", 0L);
        long jP4 = r4VarE.p("latest_clean_chat_log_time", 0L);
        int i16 = (jP3 != 0 || jP4 <= 0) ? (jP3 <= 0 || jP4 != 0) ? (jP3 <= 0 || jP4 <= 0) ? 0 : 3 : 2 : 1;
        m2.j("MicroMsg.VFSExpireCallbackManager", "report32337, deviceId = " + strK + ", cleanedOriginImageSize = " + f271559d + ", cleanedOriginVideoSize = " + f271560e + ", latestChatLogSize = " + jP + ", latestWechatTotalSize = " + jP2 + ", cleanType = " + i16, null);
        ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).lc("auto_cleaup_finish", ph5.c1.j(new oh5.l("device_uniqle_id", strK), new oh5.l("auto_cleanup_origin_video", Long.valueOf(f271560e)), new oh5.l("auto_cleanup_origin_image", Long.valueOf(f271559d)), new oh5.l("before_auto_cleanup_total_size", Long.valueOf(jP2)), new oh5.l("before_auto_cleanup_chat_size", Long.valueOf(jP)), new oh5.l("if_manual_cleanup_before_last_auto", Integer.valueOf(i16))), 32337);
        r4VarE.remove("latest_clean_cache_time");
        r4VarE.remove("latest_clean_chat_log_time");
        f271557b = false;
        f271558c = false;
    }
}
