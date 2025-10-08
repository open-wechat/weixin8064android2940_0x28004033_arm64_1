package lf1;

import ah0.v;
import android.app.Activity;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.d4;
import gf5.jx;
import nt0.w1;
import qa0.u;
import wq4.a96;
import wq4.al0;
import wq4.bm0;
import wq4.tl0;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class b implements u {

    /* renamed from: a */
    public final /* synthetic */ jx f298025a;

    /* renamed from: b */
    public final /* synthetic */ Activity f298026b;

    /* renamed from: c */
    public final /* synthetic */ int f298027c;

    /* renamed from: d */
    public final /* synthetic */ h f298028d;

    public b(jx jxVar, Activity activity, int i16, h hVar) {
        this.f298025a = jxVar;
        this.f298026b = activity;
        this.f298027c = i16;
        this.f298028d = hVar;
    }

    @Override // qa0.u
    public void a(boolean z16, String str) {
        jx jxVar = this.f298025a;
        String strK = x74.d.k(jxVar);
        if (strK == null) {
            strK = "";
        }
        h hVar = this.f298028d;
        hVar.getClass();
        a96 a96Var = new a96();
        a96Var.f394557d = jxVar.f241433n;
        a96Var.f394558e = x74.d.e(jxVar);
        String strC = jxVar.c();
        a96Var.f394559f = strC != null ? strC : "";
        zk0 zk0Var = new zk0();
        zk0Var.R0(jxVar.f());
        zk0Var.p0(hVar.a(jxVar));
        zk0Var.k0(33);
        zk0Var.N0(jxVar.getUrl());
        zk0Var.s0(strK);
        zk0Var.A0(true);
        m2.j("MicroMsg.BizAudioShareHelper", "favAlbum title: " + jxVar.f() + ", categoryId: " + jxVar.c() + ", coverThumbPath: " + str + ", desc: " + zk0Var.f416081f, null);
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
        d4Var.f212561e = hVar.a(jxVar);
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
        d4Var.f212565i = this.f298026b;
        d4Var.f212569m = this.f298027c;
        v.V(new c(doFavoriteEvent));
    }
}
