package com.tencent.mm.plugin.fav.ui;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import com.tencent.mm.sdk.event.IEvent;
import java.util.HashSet;
import java.util.LinkedList;
import wq4.cd4;
import wq4.fd4;
import wq4.tl0;

/* loaded from: classes13.dex */
public class v extends com.tencent.mm.sdk.event.n {
    public v() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws ClassNotFoundException {
        int i16;
        boolean z16;
        DoFavoriteEvent doFavoriteEvent = (DoFavoriteEvent) iEvent;
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        int iD = -2;
        if (-2 == d4Var.f212559c) {
            long jU = com.tencent.mm.sdk.platformtools.x8.U(d4Var.f212562f, -1L);
            if (0 >= jU) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavAddItemListener", "error fav info local id", null);
            } else {
                vz1.d2 d2VarV = ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().v(jU);
                if (d2VarV == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavAddItemListener", "error fav info null", null);
                } else {
                    if (com.tencent.mm.sdk.platformtools.x8.K0(d2VarV.field_favProto.f410844o)) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10873, 6);
                    } else {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(10874, 6);
                    }
                    tl0 tl0Var = d2VarV.field_favProto;
                    tl0Var.f410844o = d4Var.f212561e;
                    tl0Var.f410845p = true;
                    ((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Ta().H(d2VarV, "rowid");
                    String str = d4Var.f212561e;
                    int i17 = d2VarV.field_id;
                    if (i17 <= 0) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavAddItemListener", "modRemark favid:%d", Integer.valueOf(i17));
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        LinkedList linkedList = new LinkedList();
                        cd4 cd4Var = new cd4();
                        cd4Var.f396337d = 4;
                        cd4Var.f396338e = 0;
                        linkedList.add(cd4Var);
                        LinkedList linkedList2 = new LinkedList();
                        fd4 fd4Var = new fd4();
                        fd4Var.f398986d = "favitem.remark";
                        fd4Var.f398988f = str;
                        linkedList2.add(fd4Var);
                        fd4 fd4Var2 = new fd4();
                        fd4Var2.f398986d = "favitem.remark";
                        fd4Var2.f398987e = "time";
                        fd4Var2.f398988f = jCurrentTimeMillis + "";
                        linkedList2.add(fd4Var2);
                        rg0.j1.d().g(new vz1.m4(d2VarV.field_id, linkedList, linkedList2, 0));
                    }
                }
            }
        } else {
            HashSet hashSet = vz1.r1.f387431a;
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            vz1.g2 g2Var = vz1.g2.f387336a;
            g2Var.f(1, jCurrentTimeMillis2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavApiUtil", "[startFavAddReportEnv] session = " + jCurrentTimeMillis2, null);
            FavAddQualityStruct favAddQualityStructB = g2Var.b();
            favAddQualityStructB.f53430d = d4Var.f212559c;
            if (d4Var.f212557a == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Fav.FavAddService", "handleEvent error, event is null", null);
                if (d4Var.f212568l == 0) {
                    d4Var.f212568l = R.string.cac;
                }
                i16 = d4Var.f212568l;
            } else {
                i16 = 0;
            }
            if (d4Var.f212565i == null && d4Var.f212566j == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavAddService", "handleEvent context = null && frament = null", null);
            }
            int i18 = d4Var.f212568l;
            if (i18 > 0) {
                iD = i18;
            } else {
                int i19 = d4Var.f212559c;
                com.tencent.mm.sdk.platformtools.r4 r4Var = vz1.o1.f387406a;
                int[] iArr = vz1.a.f387279a;
                int i26 = 0;
                while (true) {
                    if (i26 >= 7) {
                        z16 = false;
                        break;
                    }
                    if (iArr[i26] == i19) {
                        z16 = true;
                        break;
                    }
                    i26++;
                }
                if (z16) {
                    FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
                    favoriteOperationEvent.f51591g.f212390a = 36;
                    favoriteOperationEvent.e();
                    if (favoriteOperationEvent.f51592h.f212472a != 1) {
                        iD = d4Var.f212568l;
                        d4Var.f212571o = new x(doFavoriteEvent);
                    }
                } else {
                    iD = i16;
                }
            }
            if (d4Var.f212570n && ((Integer) rg0.j1.u().d().l(225281, 0)).intValue() != 1) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavAddService", "try show intro ui", null);
                vz1.o1.C0(d4Var.f212565i, ".ui.FavTipsUI", new Intent(), null);
                rg0.j1.u().d().w(225281, 1);
            }
            o1.e(d4Var.f212559c, iD, d4Var.f212569m, d4Var.f212565i, d4Var.f212566j, d4Var.f212567k, d4Var.f212572p, d4Var.f212571o, null, d4Var.f212573q, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Fav.FavAddService", "err Type = %d", Integer.valueOf(iD));
            if (iD == -9 || iD == 0) {
                favAddQualityStructB.f53431e = iD;
                iD = a0.d(doFavoriteEvent);
            } else {
                favAddQualityStructB.f53431e = iD;
                favAddQualityStructB.k();
                vz1.g2.f387336a.g(1);
            }
            doFavoriteEvent.f51438h.f212683a = iD;
        }
        return false;
    }
}
