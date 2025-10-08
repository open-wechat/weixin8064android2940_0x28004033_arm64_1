package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import java.io.UnsupportedEncodingException;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class y4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ c5 f188359d;

    public y4(c5 c5Var) {
        this.f188359d = c5Var;
    }

    @Override // java.lang.Runnable
    public void run() throws UnsupportedEncodingException {
        Activity activityG;
        int i16;
        Activity activityG2;
        int i17;
        com.tencent.mm.storage.i8 i8Var;
        rn0.q qVarU;
        c5 c5Var = this.f188359d;
        e5 e5Var = c5Var.f187160d;
        e5Var.f187312o = "";
        List<com.tencent.mm.storage.i8> listK0 = e5Var.k0();
        if (com.tencent.mm.ui.chatting.j3.q(listK0)) {
            tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.car), "", e5Var.f186947d.g().getString(R.string.h), new z4(c5Var));
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        e5Var.f187308h.getClass();
        LinkedList linkedList = (LinkedList) listK0;
        int size = linkedList.size();
        dl.d4 d4Var = doFavoriteEvent.f51437g;
        if (size == 1 && (i8Var = (com.tencent.mm.storage.i8) linkedList.get(0)) != null && (i8Var.n2() || i8Var.w2())) {
            if (i8Var.q2() && (qVarU = rn0.q.u(i8Var.j())) != null && qVarU.f347435i == 74) {
                tw4.e1.x(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.cez), "", e5Var.f186947d.g().getString(R.string.h), new a5(c5Var));
                return;
            }
            String strA = nt0.k2.a("" + i8Var.P0());
            nt0.i2 i2VarC = nt0.k2.d().c(strA, true);
            i2VarC.i("prePublishId", "msg_" + i8Var.P0());
            i2VarC.i("preUsername", com.tencent.mm.ui.chatting.viewitems.a0.r(i8Var, e5Var.f187309i, ((com.tencent.mm.ui.chatting.component.biz.a) ((hx4.g) e5Var.f186947d.f315255c.a(hx4.g.class))).f187075r));
            i2VarC.i("preChatName", e5Var.f187308h.h1());
            i2VarC.i("preMsgIndex", 0);
            i2VarC.i("sendAppMsgScene", 1);
            ((pq3.o4) ((cw3.k0) bv4.n0.c(cw3.k0.class))).aa("adExtStr", i2VarC, i8Var);
            d4Var.f212564h = strA;
        }
        if (com.tencent.mm.pluginsdk.model.b2.h(e5Var.f186947d.g(), doFavoriteEvent, e5Var.f187308h.h1(), listK0, false, true)) {
            for (com.tencent.mm.storage.i8 i8Var2 : listK0) {
                if (i8Var2.n2()) {
                    j50.v vVar = (j50.v) bv4.n0.c(j50.v.class);
                    int iA = rn0.u.a(i8Var2);
                    ((i50.a) vVar).getClass();
                    com.tencent.mm.modelstat.h hVar = com.tencent.mm.modelstat.h.f67379f;
                    if (hVar.b()) {
                        hVar.c(i8Var2, com.tencent.mm.modelstat.g.fav, iA);
                    }
                } else {
                    ((i50.a) ((j50.v) bv4.n0.c(j50.v.class))).da(i8Var2);
                }
            }
            c5Var.b(doFavoriteEvent);
            Iterator it = e5Var.k0().iterator();
            while (it.hasNext()) {
                com.tencent.mm.ui.chatting.e.c(com.tencent.mm.ui.chatting.c.Fav, com.tencent.mm.ui.chatting.d.Samll, (com.tencent.mm.storage.i8) it.next(), 0);
            }
            return;
        }
        if (((LinkedList) e5Var.k0()).size() <= 1) {
            if (d4Var.f212568l == R.string.cds) {
                tw4.e1.r(e5Var.f186947d.g(), e5Var.f186947d.g().getString(R.string.cds, Integer.valueOf((int) ((((com.tencent.mm.plugin.fav.o) ((vz1.g4) bv4.n0.c(vz1.g4.class))).Qb() / 1024) / 1024))), "");
                return;
            } else {
                tw4.e1.i(e5Var.f186947d.g(), d4Var.f212568l, 0);
                return;
            }
        }
        Activity activityG3 = e5Var.f186947d.g();
        if (d4Var.f212568l >= 0) {
            activityG = e5Var.f186947d.g();
            i16 = R.string.caq;
        } else {
            activityG = e5Var.f186947d.g();
            i16 = R.string.cap;
        }
        String string = activityG.getString(i16);
        if (d4Var.f212568l >= 0) {
            activityG2 = e5Var.f186947d.g();
            i17 = R.string.bb1;
        } else {
            activityG2 = e5Var.f186947d.g();
            i17 = R.string.hjg;
        }
        tw4.e1.z(activityG3, string, "", activityG2.getString(i17), e5Var.f186947d.g().getString(R.string.baz), new b5(c5Var, listK0, doFavoriteEvent), null);
    }
}
