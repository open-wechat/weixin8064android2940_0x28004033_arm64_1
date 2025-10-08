package com.tencent.mm.plugin.finder.live.widget;

import android.content.Context;
import android.content.res.Resources;
import android.view.MenuItem;
import java.util.ArrayList;
import wq4.lg1;
import wq4.sf1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class t5 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u5 f113190d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.be f113191e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f113192f;

    public t5(u5 u5Var, qb2.be beVar, int i16) {
        this.f113190d = u5Var;
        this.f113191e = beVar;
        this.f113192f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Resources.NotFoundException {
        su1 su1Var;
        int itemId = menuItem.getItemId();
        u5 u5Var = this.f113190d;
        if (itemId == u5Var.L) {
            u5Var.f113277l1.a();
            p62.j0 j0Var = u5Var.I;
            if (j0Var != null) {
                int i17 = this.f113192f;
                p62.p1 p1Var = (p62.p1) j0Var;
                qb2.be musicItem = this.f113191e;
                kotlin.jvm.internal.o.g(musicItem, "musicItem");
                tb2.e eVar = p1Var.f325032e;
                qb2.be beVarD = ((zd2.v0) eVar.a(zd2.v0.class)).N3().d();
                su1 su1Var2 = beVarD != null ? beVarD.f334206a : null;
                su1 su1Var3 = musicItem.f334206a;
                if (su1Var2 == null || !qb2.q.d(su1Var3, su1Var2)) {
                    su1Var = su1Var3;
                } else if (((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f.size() > 1) {
                    oh5.l lVarC = ((zd2.v0) eVar.a(zd2.v0.class)).N3().c(musicItem, ((zd2.v0) eVar.a(zd2.v0.class)).N3().f334753d);
                    qb2.be beVar = (qb2.be) lVarC.f319907d;
                    if (beVar != null) {
                        su1Var = su1Var3;
                        p62.j0.J2(p1Var, beVar, ((Number) lVarC.f319908e).intValue(), false, 4, null);
                    } else {
                        su1Var = su1Var3;
                        ei0.v0 v0VarF = qb2.nc.f334681a.f();
                        if (v0VarF != null) {
                            v0VarF.A0();
                        }
                    }
                } else {
                    su1Var = su1Var3;
                    ei0.v0 v0VarF2 = qb2.nc.f334681a.f();
                    if (v0VarF2 != null) {
                        v0VarF2.A0();
                    }
                }
                qb2.p pVarN3 = ((zd2.v0) eVar.a(zd2.v0.class)).N3();
                pVarN3.getClass();
                ArrayList arrayList = pVarN3.f334755f;
                try {
                    Object obj = arrayList.get(i17);
                    kotlin.jvm.internal.o.f(obj, "get(...)");
                    qb2.be beVar2 = (qb2.be) obj;
                    lg1 lg1Var = (lg1) pVarN3.f334754e.get(i17);
                    if (qb2.q.d(su1Var, beVar2.f334206a) && qb2.q.c(su1Var, lg1Var)) {
                        arrayList.remove(i17);
                        pVarN3.f334754e.remove(i17);
                        int i18 = pVarN3.f334753d;
                        if (i18 > i17) {
                            pVarN3.f334753d = i18 - 1;
                        } else if (i18 == i17) {
                            pVarN3.f334753d = -1;
                        }
                    }
                    com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicData", "deleteMusicItem item:" + musicItem + " songId size:" + pVarN3.f334754e.size() + ", musicList id size:" + arrayList.size() + ", locMusicItem:" + beVar2 + " locSongId:" + lg1Var + ", curPlayPos:" + pVarN3.f334753d, null);
                } catch (Exception e16) {
                    j42.c.a(e16, "FinderLiveAnchorMusicData deleteMusicItem");
                }
                if (((zd2.v0) eVar.a(zd2.v0.class)).N3().f334755f.isEmpty()) {
                    p62.k0 k0Var = p1Var.f325035h;
                    if (k0Var != null) {
                        ((p62.q1) k0Var).a(false);
                    }
                } else {
                    od2.l lVar = p1Var.f325036i;
                    if (lVar != null) {
                        lVar.v(true);
                    }
                }
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicPresenter", "deleteMusic bgMusicId:" + su1Var2 + ", songPlayId:" + su1Var, null);
                long j16 = ((zd2.x0) eVar.a(zd2.x0.class)).f444317q.getLong(0);
                byte[] bArr = ((zd2.x0) eVar.a(zd2.x0.class)).f444314n;
                Context context = p1Var.f325031d.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                String strE = np2.c.e(context);
                long j17 = ((zd2.x0) eVar.a(zd2.x0.class)).f444313m;
                sf1 sf1VarF = ((zd2.v0) eVar.a(zd2.v0.class)).N3().f();
                new rb2.d1(j16, bArr, strE, j17, sf1VarF, 3, new jd2.a(j16, bArr, strE, j17, sf1VarF)).j();
                p62.a4 a4Var = p62.a4.f324613a;
                boolean zW4 = ((zd2.v0) eVar.a(zd2.v0.class)).W4();
                yc2.q2[] q2VarArr = yc2.q2.f434343d;
                a4Var.a(zW4, 4, qb2.q.e(su1Var));
            }
            u5Var.Q(false);
        }
    }
}
