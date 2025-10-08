package bh3;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.plugin.qqmail.ui.AttachDownloadPage;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public class b implements tw4.c1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c f15942a;

    public b(c cVar) {
        this.f15942a = cVar;
    }

    @Override // tw4.c1
    public void l(int i16) {
        com.tencent.mm.vfs.x1 x1VarM;
        if (i16 != 0) {
            return;
        }
        AttachDownloadPage attachDownloadPage = this.f15942a.f15952d;
        int i17 = AttachDownloadPage.E;
        String strP6 = attachDownloadPage.P6(false);
        attachDownloadPage.getClass();
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        String strR = w6.r(strP6);
        boolean zK0 = x8.K0(strP6);
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (zK0) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Qqmail.GetFavDataSource", "fill favorite event fail, event is null or image path is empty", null);
            d4Var.f212568l = R.string.cac;
        } else {
            z7 z7VarA = z7.a(strP6);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            long j16 = (z2VarO.a() && (x1VarM = z2VarO.f199952a.m(z2VarO.f199953b)) != null) ? x1VarM.f199919c : 0L;
            ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).getClass();
            if (j16 > ho.c.g()) {
                d4Var.f212568l = R.string.hko;
            } else {
                tl0 tl0Var = new tl0();
                bm0 bm0Var = new bm0();
                zk0 zk0Var = new zk0();
                zk0Var.V = strP6;
                zk0Var.k0(8);
                zk0Var.l0(w6.o(strP6));
                zk0Var.B0(true);
                zk0Var.R0(strR);
                zk0Var.p0("");
                bm0Var.e(nt0.w1.s());
                bm0Var.j(nt0.w1.s());
                bm0Var.g(9);
                bm0Var.c(System.currentTimeMillis());
                tl0Var.o(bm0Var);
                tl0Var.f410838f.add(zk0Var);
                String str2 = zk0Var.f416077d;
                d4Var.f212560d = str2;
                d4Var.f212561e = str2;
                d4Var.f212557a = tl0Var;
                d4Var.f212559c = 8;
            }
        }
        d4Var.f212565i = attachDownloadPage;
        d4Var.f212569m = 6;
        doFavoriteEvent.e();
    }
}
