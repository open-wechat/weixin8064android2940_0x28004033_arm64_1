package com.tencent.mars.smc;

import java.util.ArrayList;
import java.util.LinkedList;
import uq4.a;
import uq4.b;
import uq4.c;
import uq4.d;
import uq4.e;
import uq4.f;
import uq4.g;
import uq4.h;
import uq4.i;
import uq4.j;
import uq4.k;
import uq4.l;
import uq4.m;
import uq4.n;
import uq4.o;
import wq4.d43;
import wq4.e43;
import wq4.eo3;
import wq4.fo3;
import wq4.n26;
import wq4.ok4;
import wq4.w00;
import wq4.wt3;
import wq4.x00;
import wq4.y00;

/* loaded from: classes11.dex */
public class SmcProtoBufUtil {
    private static o fillStrategyTable(LinkedList<n26> linkedList) {
        o oVar = new o();
        for (int i16 = 0; i16 < linkedList.size(); i16++) {
            n26 n26Var = linkedList.get(i16);
            m mVar = new m();
            mVar.f375151d = n26Var.f405337d;
            mVar.f375152e = n26Var.f405338e;
            int i17 = 0;
            while (true) {
                LinkedList linkedList2 = n26Var.f405339f;
                if (i17 < linkedList2.size()) {
                    ok4 ok4Var = (ok4) linkedList2.get(i17);
                    n nVar = new n();
                    nVar.f375154d = ok4Var.f406617d;
                    nVar.f375155e = ok4Var.f406620g;
                    nVar.f375156f = ok4Var.f406618e;
                    nVar.f375157g = ok4Var.f406619f;
                    nVar.f375158h = ok4Var.f406621h;
                    nVar.f375159i = ok4Var.f406622i;
                    nVar.f375160m = ok4Var.f406623m;
                    nVar.f375161n = ok4Var.f406624n;
                    mVar.f375153f.add(nVar);
                    i17++;
                }
            }
            oVar.f375162d.add(mVar);
        }
        return oVar;
    }

    public static d43 toMMGetStrategyReq() {
        d43 d43Var = new d43();
        ArrayList<Integer> strategyVersions = SmcLogic.getStrategyVersions();
        if (strategyVersions.size() != 6) {
            return null;
        }
        d43Var.f397074d = strategyVersions.get(0).intValue();
        d43Var.f397075e = strategyVersions.get(1).intValue();
        d43Var.f397076f = strategyVersions.get(2).intValue();
        d43Var.f397078h = strategyVersions.get(3).intValue();
        d43Var.f397079i = strategyVersions.get(4).intValue();
        d43Var.f397080m = strategyVersions.get(5).intValue();
        return d43Var;
    }

    public static x00 toMMReportIdkeyReq(g gVar) {
        x00 x00Var = new x00();
        x00Var.f413882d = gVar.f375114d;
        x00Var.f413883e = gVar.f375115e;
        x00Var.f413884f = 0;
        int i16 = 0;
        while (true) {
            LinkedList linkedList = gVar.f375116f;
            if (i16 >= linkedList.size()) {
                return x00Var;
            }
            b bVar = (b) linkedList.get(i16);
            w00 w00Var = new w00();
            w00Var.f413029d = bVar.f375079d;
            w00Var.f413031f = bVar.f375080e;
            w00Var.f413032g = bVar.f375082g;
            int i17 = 0;
            while (true) {
                LinkedList linkedList2 = bVar.f375081f;
                if (i17 < linkedList2.size()) {
                    a aVar = (a) linkedList2.get(i17);
                    wt3 wt3Var = new wt3();
                    wt3Var.f413710d = aVar.f375076d;
                    wt3Var.f413713g = 0;
                    wt3Var.f413712f = 0;
                    wt3Var.f413714h = aVar.f375078f;
                    wt3Var.f413711e = com.tencent.mm.protobuf.g.b(Integer.toString(aVar.f375077e).getBytes());
                    w00Var.f413033h.add(wt3Var);
                    i17++;
                }
            }
            x00Var.f413885g.add(w00Var);
            i16++;
        }
    }

    public static x00 toMMReportKvReq(i iVar) {
        x00 x00Var = new x00();
        x00Var.f413882d = iVar.f375126d;
        x00Var.f413883e = iVar.f375127e;
        x00Var.f413884f = iVar.f375128f;
        int i16 = 0;
        while (true) {
            LinkedList linkedList = iVar.f375129g;
            if (i16 >= linkedList.size()) {
                return x00Var;
            }
            e eVar = (e) linkedList.get(i16);
            w00 w00Var = new w00();
            w00Var.f413029d = eVar.f375095d;
            w00Var.f413031f = eVar.f375096e;
            w00Var.f413032g = eVar.f375097f;
            w00Var.f413030e = eVar.f375101m;
            w00Var.f413034i = eVar.f375099h;
            w00Var.f413035m = eVar.f375100i;
            w00Var.f413036n = eVar.f375102n;
            w00Var.f413037o = eVar.f375103o;
            w00Var.f413038p = eVar.f375104p;
            int i17 = 0;
            while (true) {
                LinkedList linkedList2 = eVar.f375098g;
                if (i17 < linkedList2.size()) {
                    d dVar = (d) linkedList2.get(i17);
                    wt3 wt3Var = new wt3();
                    wt3Var.f413710d = dVar.f375090d;
                    wt3Var.f413711e = dVar.f375091e;
                    wt3Var.f413712f = dVar.f375092f;
                    wt3Var.f413713g = dVar.f375093g;
                    wt3Var.f413714h = dVar.f375094h;
                    w00Var.f413033h.add(wt3Var);
                    i17++;
                }
            }
            x00Var.f413885g.add(w00Var);
            i16++;
        }
    }

    public static eo3 toMMSelfMonitor(k kVar) {
        eo3 eo3Var = new eo3();
        eo3Var.f398344d = kVar.f375141d;
        int i16 = 0;
        while (true) {
            LinkedList linkedList = kVar.f375142e;
            if (i16 >= linkedList.size()) {
                return eo3Var;
            }
            fo3 fo3Var = new fo3();
            l lVar = (l) linkedList.get(i16);
            fo3Var.f399240d = lVar.f375143d;
            fo3Var.f399241e = lVar.f375144e;
            fo3Var.f399242f = lVar.f375145f;
            fo3Var.f399243g = lVar.f375146g;
            fo3Var.f399244h = lVar.f375147h;
            fo3Var.f399245i = lVar.f375148i;
            fo3Var.f399246m = lVar.f375149m;
            fo3Var.f399247n = lVar.f375150n;
            eo3Var.f398345e.add(fo3Var);
            i16++;
        }
    }

    public static c toSmcIdkeyStrategyResp(e43 e43Var) {
        c cVar = new c();
        cVar.f375083d = e43Var.f397897d;
        cVar.f375084e = e43Var.f397898e;
        cVar.f375085f = e43Var.f397899f;
        cVar.f375088i = e43Var.f397904n;
        cVar.f375089m = e43Var.f397906p;
        cVar.f375086g = fillStrategyTable(e43Var.f397901h);
        cVar.f375087h = fillStrategyTable(e43Var.f397902i);
        return cVar;
    }

    public static f toSmcKVStrategyResp(e43 e43Var) {
        f fVar = new f();
        fVar.f375105d = e43Var.f397897d;
        fVar.f375106e = e43Var.f397907q;
        fVar.f375107f = e43Var.f397908r;
        fVar.f375108g = e43Var.f397909s;
        fVar.f375112n = e43Var.f397904n;
        fVar.f375113o = e43Var.f397906p;
        fVar.f375109h = fillStrategyTable(e43Var.f397910t);
        fVar.f375110i = fillStrategyTable(e43Var.f397911u);
        fVar.f375111m = fillStrategyTable(e43Var.f397912v);
        return fVar;
    }

    public static h toSmcReportIdkeyResp(y00 y00Var) {
        h hVar = new h();
        hVar.f375118d = y00Var.f414805d;
        hVar.f375119e = y00Var.f414806e;
        hVar.f375120f = y00Var.f414807f;
        hVar.f375123i = y00Var.f414812n;
        hVar.f375124m = y00Var.f414813o;
        hVar.f375125n = y00Var.f414814p;
        hVar.f375121g = fillStrategyTable(y00Var.f414809h);
        hVar.f375122h = fillStrategyTable(y00Var.f414810i);
        return hVar;
    }

    public static j toSmcReportKvResp(y00 y00Var) {
        j jVar = new j();
        jVar.f375131d = y00Var.f414805d;
        jVar.f375132e = y00Var.f414806e;
        jVar.f375133f = y00Var.f414807f;
        jVar.f375134g = y00Var.f414808g;
        jVar.f375138n = y00Var.f414812n;
        jVar.f375139o = y00Var.f414813o;
        jVar.f375140p = y00Var.f414814p;
        jVar.f375135h = fillStrategyTable(y00Var.f414809h);
        jVar.f375136i = fillStrategyTable(y00Var.f414810i);
        jVar.f375137m = fillStrategyTable(y00Var.f414811m);
        return jVar;
    }
}
