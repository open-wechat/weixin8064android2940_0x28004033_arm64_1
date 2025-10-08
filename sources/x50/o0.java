package x50;

import android.app.Activity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import da3.j2;
import da3.o2;
import dl.d4;
import nt0.w1;
import wq4.al0;
import wq4.bm0;
import wq4.i72;
import wq4.rh4;
import wq4.tl0;
import wq4.zk0;
import y50.r0;

@cv4.b
/* loaded from: classes9.dex */
public class o0 extends bv4.w implements r0 {
    public void aa(iv0.r rVar, i72 i72Var, Activity activity, rh4 rh4Var) {
        int i16 = j2.f209474a;
        com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10910, "3");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        zk0Var.R0(i72Var.getString(0));
        zk0Var.H0(i72Var.getString(6));
        zk0Var.G0(i72Var.getString(8));
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(rh4Var.getInteger(18) > 0 ? 36 : 27);
        boolean z16 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        if (((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).Ia(j2.d(rVar))) {
            bm0Var.b(j2.d(rVar));
        }
        zk0Var.L0(rVar.f272614n);
        zk0Var.M0(rVar.f272615o);
        zk0Var.N0(rVar.f272616p);
        ia3.a aVarX0 = o2.da().x0(pa3.c.a(rVar));
        if (aVarX0 != null) {
            if (!x8.K0(aVarX0.field_songHAlbumUrl)) {
                zk0Var.s0(aVarX0.field_songHAlbumUrl);
            } else {
                zk0Var.s0(aVarX0.field_songAlbumUrl);
            }
        }
        zk0Var.A0(true);
        String strF = j2.f(rVar);
        if (w6.k(strF)) {
            zk0Var.W = strF;
        } else {
            zk0Var.B0(true);
        }
        zk0Var.R0(rVar.f272610g);
        zk0Var.p0(rVar.f272611h);
        zk0Var.k0(rh4Var.getInteger(18) > 0 ? 32 : 29);
        if (!x8.K0(rVar.f272624x)) {
            zk0Var.G0(rVar.f272624x);
        }
        if (!x8.K0(rVar.f272617q)) {
            zk0Var.H0(rVar.f272617q);
        }
        al0 al0Var = new al0();
        al0Var.C = rh4Var;
        zk0Var.A1 = al0Var;
        String str = rVar.f272610g;
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = str;
        d4Var.f212561e = rVar.f272611h;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = rh4Var.getInteger(18) <= 0 ? 21 : 32;
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        d4Var.f212565i = activity;
        d4Var.f212569m = 3;
        doFavoriteEvent.e();
    }

    public boolean da(String str, String str2) {
        int i16 = j2.f209474a;
        return (x8.K0(str) && x8.K0(str2)) ? false : true;
    }

    public boolean fa(String str) {
        return j2.i(str);
    }
}
