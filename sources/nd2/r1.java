package nd2;

import android.view.MenuItem;
import tw4.g4;
import tw4.h4;
import tw4.o4;

/* loaded from: classes3.dex */
public final class r1 implements o4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s1 f310221d;

    public r1(s1 s1Var) {
        this.f310221d = s1Var;
    }

    @Override // tw4.o4
    public final void onCreateMMMenu(g4 g4Var) {
        if (g4Var.z()) {
            h3 h3Var = h3.f310165d;
            MenuItem menuItemF = g4Var.f(1, "\u7231\u5fc3*1");
            s1 s1Var = this.f310221d;
            ((h4) menuItemF).f367669y = new i1(s1Var);
            h3 h3Var2 = h3.f310165d;
            ((h4) g4Var.f(2, "\u638c\u58f0\u54cd\u8d77*1")).f367669y = new j1(s1Var);
            ((h4) g4Var.f(3, "\u638c\u58f0\u54cd\u8d77*3")).f367669y = new k1(s1Var);
            h3 h3Var3 = h3.f310165d;
            ((h4) g4Var.f(4, "\u5e72\u676f*2")).f367669y = new l1(s1Var);
            h3 h3Var4 = h3.f310165d;
            ((h4) g4Var.f(5, "\u64b8\u4e32*3")).f367669y = new m1(s1Var);
            h3 h3Var5 = h3.f310165d;
            ((h4) g4Var.f(6, "\u5976\u8336*1")).f367669y = new n1(s1Var);
            h3 h3Var6 = h3.f310165d;
            ((h4) g4Var.f(7, "\u4e07\u67ff\u5174\u9f99*1")).f367669y = new o1(s1Var);
            h3 h3Var7 = h3.f310165d;
            ((h4) g4Var.f(8, "\u706b\u7bad*2")).f367669y = new p1(s1Var);
            h3 h3Var8 = h3.f310165d;
            ((h4) g4Var.f(9, "\u6458\u661f\u661f*3")).f367669y = new q1(s1Var);
            h3 h3Var9 = h3.f310165d;
            ((h4) g4Var.f(10, "\u6843\u82b1\u5c9b*1")).f367669y = new f1(s1Var);
            h3 h3Var10 = h3.f310165d;
            ((h4) g4Var.f(11, "\u62b1\u62b1*1")).f367669y = new g1(s1Var);
            h3 h3Var11 = h3.f310165d;
            ((h4) g4Var.f(12, "\u544a\u767d\u6c14\u7403*1")).f367669y = new h1(s1Var);
        }
    }
}
