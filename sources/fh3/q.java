package fh3;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.d4;
import nt0.ba;
import nt0.w1;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public abstract class q {
    public static boolean a(DoFavoriteEvent doFavoriteEvent, ba baVar, int i16) {
        if (doFavoriteEvent == null || baVar == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or readerAppInfo is null", null);
            if (doFavoriteEvent == null) {
                return false;
            }
            doFavoriteEvent.f51437g.f212568l = R.string.cac;
            return false;
        }
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        bm0Var.e("newsapp");
        bm0Var.j(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(1);
        bm0Var.c(baVar.f314130i);
        bm0Var.f395715s = baVar.f314137p + "";
        bm0Var.f395716t = true;
        bm0Var.f(baVar.h());
        bm0Var.B = "newsapp";
        bm0Var.C = true;
        zk0Var.N0(baVar.h());
        zk0Var.R0(baVar.f());
        zk0Var.p0(baVar.d());
        zk0Var.s0(baVar.c());
        zk0Var.A0(true);
        zk0Var.B0(true);
        zk0Var.k0(5);
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        String strF = baVar.f();
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212561e = strF;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 5;
        return true;
    }
}
