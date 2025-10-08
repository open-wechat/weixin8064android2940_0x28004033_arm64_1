package ff3;

import bv4.n0;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadRoomFile;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadRoomLargeImg;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadRoomMidImg;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadRoomVideo;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadSingleFile;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadSingleLargeImg;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadSingleMidImg;
import com.tencent.mm.repairer.config.c2cpreload.RepairerConfigC2CPreloadSingleVideo;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import iw1.e0;
import java.util.Map;
import kotlin.jvm.internal.o;
import v55.c1;
import wk5.i0;

/* loaded from: classes7.dex */
public final class i {
    public i(kotlin.jvm.internal.i iVar) {
    }

    public final int a(int i16, int i17, int i18, int i19) {
        int iB = b(i18, i19);
        if (i17 == 0) {
            return 0;
        }
        if (iB != 1 && iB != 2 && iB != 3) {
            i17 = 0;
        }
        return i17;
    }

    public final int b(int i16, int i17) {
        if (i16 == 1) {
            if (i17 == 0) {
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadSingleMidImg());
            }
            return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadRoomMidImg());
        }
        if (i16 == 2) {
            if (i17 == 0) {
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadSingleLargeImg());
            }
            return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadRoomLargeImg());
        }
        if (i16 == 3) {
            if (i17 == 0) {
                return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadSingleVideo());
            }
            return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadRoomVideo());
        }
        if (i16 != 4) {
            return 0;
        }
        if (i17 == 0) {
            return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadSingleFile());
        }
        return ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigC2CPreloadRoomFile());
    }

    public final int c(int i16, String str) {
        if (str == null) {
            str = "";
        }
        return b(i16, d(str));
    }

    public final int d(String msgInfoTalker) {
        o.g(msgInfoTalker, "msgInfoTalker");
        return i0.l(msgInfoTalker, "@chatroom", false) ? 1 : 0;
    }

    public final h e(String str) {
        Map mapC = da.c(str, "msgsource", null);
        h hVar = new h();
        if (mapC == null || !mapC.containsKey(".msgsource.appmsg_pd.$cdnattachurl_pd_pri")) {
            if (c1.f378898a.g(new RepairerConfigC2CPreloadSingleFile()) == 4) {
                hVar.f228707c = 1;
            }
            return hVar;
        }
        hVar.f228705a = x8.U((String) mapC.get(".msgsource.appmsg_pd.$cdnattachurl_size"), 0L);
        hVar.f228706b = x8.O((String) mapC.get(".msgsource.appmsg_pd.$cdnattachurl_pd_pri"), 0);
        hVar.f228707c = x8.O((String) mapC.get(".msgsource.appmsg_pd.$cdnattachurl_pd"), 0);
        if (c1.f378898a.g(new RepairerConfigC2CPreloadSingleFile()) == 4) {
            hVar.f228707c = 1;
        }
        return hVar;
    }

    public final j f(String str) {
        Map mapC = da.c(str, "msgsource", null);
        j jVar = new j();
        if (mapC == null || !mapC.containsKey(".msgsource.imgmsg_pd.$cdnmidimgurl_pd_pri")) {
            c1 c1Var = c1.f378898a;
            if (c1Var.g(new RepairerConfigC2CPreloadSingleMidImg()) == 4) {
                jVar.f228710c = 1;
            }
            if (c1Var.g(new RepairerConfigC2CPreloadSingleLargeImg()) == 4) {
                jVar.f228713f = 1;
            }
            return jVar;
        }
        jVar.f228708a = x8.U((String) mapC.get(".msgsource.imgmsg_pd.$cdnmidimgurl_size"), 0L);
        jVar.f228709b = x8.O((String) mapC.get(".msgsource.imgmsg_pd.$cdnmidimgurl_pd_pri"), 0);
        jVar.f228710c = x8.O((String) mapC.get(".msgsource.imgmsg_pd.$cdnmidimgurl_pd"), 0);
        jVar.f228711d = x8.U((String) mapC.get(".msgsource.imgmsg_pd.$cdnbigimgurl_size"), 0L);
        jVar.f228712e = x8.O((String) mapC.get(".msgsource.imgmsg_pd.$cdnbigimgurl_pd_pri"), 0);
        jVar.f228713f = x8.O((String) mapC.get(".msgsource.imgmsg_pd.$cdnbigimgurl_pd"), 0);
        c1 c1Var2 = c1.f378898a;
        if (c1Var2.g(new RepairerConfigC2CPreloadSingleMidImg()) == 4) {
            jVar.f228710c = 1;
        }
        if (c1Var2.g(new RepairerConfigC2CPreloadSingleLargeImg()) == 4) {
            jVar.f228713f = 1;
        }
        return jVar;
    }
}
