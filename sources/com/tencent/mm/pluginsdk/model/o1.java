package com.tencent.mm.pluginsdk.model;

import com.tencent.mars.cdn.CdnLogic;
import kotlin.coroutines.Continuation;
import vz1.g4;
import wq4.zk0;

@cv4.b
/* loaded from: classes7.dex */
public final class o1 extends bv4.w implements vz1.e3 {
    public dm.l aa(String taskName, zk0 dataItem) {
        kotlin.jvm.internal.o.g(taskName, "taskName");
        kotlin.jvm.internal.o.g(dataItem, "dataItem");
        dm.l lVar = new dm.l();
        lVar.f214947d = taskName;
        lVar.field_mediaId = dataItem.T;
        lVar.f214951h = 2;
        lVar.field_appType = 10;
        if (dataItem.I == 4) {
            if (dataItem.R >= 26214400) {
                lVar.field_fileType = CdnLogic.kMediaTypeFavoriteBigFile;
            } else {
                lVar.field_fileType = 10002;
            }
        } else if (dataItem.R >= 26214400) {
            lVar.field_fileType = CdnLogic.kMediaTypeFavoriteBigFile;
        } else {
            lVar.field_fileType = 10001;
        }
        lVar.f214948e = false;
        lVar.field_totalLen = dataItem.R;
        lVar.field_aesKey = dataItem.f416111u;
        lVar.field_fileId = dataItem.f416107s;
        lVar.field_priority = 2;
        lVar.field_fullpath = vz1.o1.x(dataItem) + ".temp";
        lVar.field_needStorage = true;
        lVar.Y = 4;
        return lVar;
    }

    public Object da(String str, dm.l lVar, zk0 zk0Var, boolean z16, Continuation continuation) {
        ug0.o service = ((g02.q) ((com.tencent.mm.plugin.fav.o) ((g4) bv4.n0.c(g4.class))).Ka()).f372752d;
        kotlin.jvm.internal.o.g(service, "service");
        if (!ug0.g.class.isAssignableFrom(g02.p.class)) {
            throw new IllegalArgumentException(service.getClass().getName().concat(" must extends FeatureServiceComponent"));
        }
        androidx.lifecycle.c1 c1VarA = new androidx.lifecycle.j1(service.getViewModel(), new ug0.e(service)).a(g02.p.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        ug0.g gVar = (ug0.g) c1VarA;
        g02.p pVar = gVar instanceof g02.p ? (g02.p) gVar : null;
        if (pVar != null) {
            return pVar.S3(str, lVar, false, zk0Var, z16, continuation);
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavApiFeatureService", "can not get downloader", null);
        return Boolean.FALSE;
    }
}
