package r74;

import android.app.Activity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d4;
import gf5.jx;
import nt0.w1;
import wq4.a96;
import wq4.al0;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class o implements qa0.u {

    /* renamed from: a */
    public final /* synthetic */ jx f342990a;

    /* renamed from: b */
    public final /* synthetic */ Activity f342991b;

    /* renamed from: c */
    public final /* synthetic */ int f342992c;

    /* renamed from: d */
    public final /* synthetic */ v f342993d;

    public o(jx jxVar, Activity activity, int i16, v vVar) {
        this.f342990a = jxVar;
        this.f342991b = activity;
        this.f342992c = i16;
        this.f342993d = vVar;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        jx jxVar = this.f342990a;
        String strK = x74.d.k(jxVar);
        if (strK == null) {
            strK = "";
        }
        v vVar = this.f342993d;
        vVar.getClass();
        a96 a96Var = new a96();
        a96Var.f394557d = jxVar.f241433n;
        a96Var.f394558e = x74.d.e(jxVar);
        String strC = jxVar.c();
        a96Var.f394559f = strC != null ? strC : "";
        zk0 zk0Var = new zk0();
        zk0Var.R0(jxVar.f());
        zk0Var.p0(vVar.a(jxVar));
        zk0Var.k0(33);
        zk0Var.N0(jxVar.getUrl());
        zk0Var.s0(strK);
        zk0Var.A0(true);
        m2.j("MicroMsg.TingShareHelper", "favAlbum title: " + jxVar.f() + ", categoryId: " + jxVar.c() + ", coverThumbPath: " + str + ", desc: " + zk0Var.f416081f, null);
        if (str == null || str.length() == 0) {
            zk0Var.B0(true);
        } else {
            zk0Var.W = str;
        }
        al0 al0Var = new al0();
        al0Var.G = a96Var;
        zk0Var.A1 = al0Var;
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        String strF = jxVar.f();
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212560d = strF;
        d4Var.f212561e = vVar.a(jxVar);
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        bm0Var.e(w1.s());
        bm0Var.j(w1.s());
        bm0Var.g(36);
        boolean z17 = x8.f182599a;
        bm0Var.c(System.currentTimeMillis());
        bm0Var.i(jxVar.c());
        tl0Var.o(bm0Var);
        tl0Var.f410838f.add(zk0Var);
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 33;
        d4Var.f212565i = this.f342991b;
        d4Var.f212569m = this.f342992c;
        ah0.v.V(new p(doFavoriteEvent));
    }
}
