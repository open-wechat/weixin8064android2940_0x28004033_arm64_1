package ho;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.tmassistantsdk.downloadservice.DownloadHelper;
import iw1.d0;
import iw1.e0;
import rg0.j1;

/* loaded from: classes7.dex */
public abstract class c {
    public static int a() {
        try {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitSendAppMsgEmotionBufSize"), 5242880);
        } catch (Exception e16) {
            m2.m("MicroMsg.BoundaryConfig", "getAppEmojiMsgMaxSize:%s", e16);
            return 5242880;
        }
    }

    public static int b() {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_emoji_custom_max_size, 10);
        m2.j("MicroMsg.BoundaryConfig", "getCustomEmojiMaxSize: %s", Integer.valueOf(iSa));
        return iSa * 1048576;
    }

    public static int c() {
        try {
            return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitSendEmotionWidth"), 1024);
        } catch (Exception e16) {
            m2.m("MicroMsg.BoundaryConfig", "getCustomEmojiMaxWidthAndHeight:%s", e16);
            return 1024;
        }
    }

    public static int d() {
        return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitFavText"), 100000) * 2;
    }

    public static int e() {
        return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitSendEmotionBufSize"), 10485760);
    }

    public static String f() {
        return ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitForbiddenChar");
    }

    public static long g() {
        try {
            String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitFavFileSize");
            if (x8.K0(strD)) {
                m2.j("MicroMsg.BoundaryConfig", "getFileSizeLimit nullOrNil", null);
            } else {
                m2.j("MicroMsg.BoundaryConfig", "getFileSizeLimit " + strD, null);
            }
            return x8.U(strD, DownloadHelper.SAVE_LENGTH);
        } catch (Throwable th6) {
            m2.n("MicroMsg.BoundaryConfig", th6, "getMaxFavFileSize", new Object[0]);
            return DownloadHelper.SAVE_LENGTH;
        }
    }

    public static long h() {
        return x8.U(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitFavNotesSize"), 1073741824L);
    }

    public static long i() {
        return x8.U(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitGroupFileTotalSize"), 1073741824L);
    }

    public static long j() {
        String strD = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitSendFileSize");
        m2.j("MicroMsg.BoundaryConfig", "MaxSendFileSize, svrLimit:%s, localLimit:%s", strD, Long.valueOf(DownloadHelper.SAVE_LENGTH));
        return x8.U(strD, DownloadHelper.SAVE_LENGTH);
    }

    public static long k() {
        return x8.U(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitVideoSize"), 26214400L);
    }

    public static int l() {
        return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("SnsCommentMaxSize"), 1000) * 2;
    }

    public static int m() {
        return x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().d("InputLimitSNSObjectText"), 2000) * 2;
    }
}
