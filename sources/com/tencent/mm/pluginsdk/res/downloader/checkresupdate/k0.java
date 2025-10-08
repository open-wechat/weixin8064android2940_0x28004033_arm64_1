package com.tencent.mm.pluginsdk.res.downloader.checkresupdate;

import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import wq4.hz;
import wq4.iz;
import wq4.vf5;

/* loaded from: classes8.dex */
public class k0 extends m0 implements j0 {
    public k0(int i16) {
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.NetSceneCheckResUpdate", "NetSceneCheckResUpdate init, resType:%d", Integer.valueOf(i16));
        vf5 vf5Var = new vf5();
        vf5Var.f412469d = i16;
        ((LinkedList) this.f179325e).clear();
        ((LinkedList) this.f179325e).add(vf5Var);
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0
    public v0 K() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        hz hzVar = new hz();
        hzVar.f401174d.addAll(this.f179325e);
        if (w4.z(a3.f181960a)) {
            hzVar.f401175e = 1;
        } else {
            hzVar.f401175e = 2;
        }
        lVar.f66574a = hzVar;
        lVar.f66575b = new iz();
        lVar.f66576c = "/cgi-bin/micromsg-bin/checkresupdate";
        lVar.f66577d = 721;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        return lVar.a();
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0
    public String L() {
        return "MicroMsg.ResDownloader.CheckResUpdate.NetSceneCheckResUpdate";
    }

    @Override // com.tencent.mm.pluginsdk.res.downloader.checkresupdate.m0
    public iz M(v0 v0Var) {
        return (iz) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 721;
    }

    public k0(List list) {
        m2.j("MicroMsg.ResDownloader.CheckResUpdate.NetSceneCheckResUpdate", "NetSceneCheckResUpdate init, resType:%s", list.toString());
        ((LinkedList) this.f179325e).clear();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Integer num = (Integer) it.next();
            vf5 vf5Var = new vf5();
            vf5Var.f412469d = num.intValue();
            ((LinkedList) this.f179325e).add(vf5Var);
        }
    }
}
