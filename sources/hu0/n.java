package hu0;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.Arrays;

/* loaded from: classes14.dex */
public final /* synthetic */ class n extends kotlin.jvm.internal.m implements di5.l {
    public n(Object obj) {
        super(1, obj, v.class, "doStart", "doStart(Lcom/tencent/mm/modelcdntran/CdnFSC$RunningObj;)I", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        int iP;
        b p06 = (b) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        ((v) this.receiver).getClass();
        ((wv.l) ((xv.z) bv4.n0.c(xv.z.class))).getClass();
        c3.Ma().a();
        dm.l lVar = p06.f264860a;
        int i16 = lVar.field_fileType;
        if (i16 == 40001 || i16 == 19) {
            iP = c3.Ka().p(lVar);
        } else {
            iP = -1;
            if (i16 == 30001 || i16 == 30003 || i16 == 30007 || i16 == 31000) {
                lVar.f214951h = -1;
                if ((i16 == 30003 || i16 == 30007) && lVar.M) {
                    lVar.f214959p1 = 30002;
                    lVar.f214953l1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_patchdl_maxpcdn, 0);
                }
                if (!lVar.C) {
                    lVar.N = "Accept-Encoding:";
                }
                iP = c3.Ka().i(lVar);
            } else if (lVar.F) {
                lVar.f214951h = -1;
                String str = String.format("X-Forwarded-Access-Type:%s\r\n", Arrays.copyOf(new Object[]{w4.c(com.tencent.mm.sdk.platformtools.a3.f181960a)}, 1));
                kotlin.jvm.internal.o.f(str, "format(...)");
                lVar.N = str;
                lVar.field_fileType = 30002;
                lVar.D = 18;
                lVar.f214959p1 = CdnLogic.PCDNAppID.kGame;
                lVar.f214953l1 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_gamedl_maxpcdn, 0);
                iP = c3.Ka().i(lVar);
            } else if (lVar.K) {
                if (lVar instanceof dm.h) {
                    iP = c3.Ka().m((dm.h) lVar);
                } else if (lVar instanceof dm.i) {
                    iP = c3.Ka().n((dm.i) lVar);
                }
            } else if (lVar.f214951h == 3 && !lVar.f214948e) {
                iP = c3.Ka().i(lVar);
            } else if (i16 == 0 && !lVar.f214948e) {
                iP = c3.Ka().p(lVar);
            } else if (lVar.f214948e) {
                iP = c3.Ka().r(lVar);
            } else {
                h1 h1VarKa = c3.Ka();
                iP = CdnLogic.startC2CDownload(h1VarKa.a(lVar), h1VarKa);
            }
        }
        return Integer.valueOf(iP);
    }
}
