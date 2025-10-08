package com.tencent.mm.plugin.fts;

import com.tencent.mm.autogen.mmdata.rpt.FTSBuildInfoReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.wcdb.DatabaseErrorHandler;
import com.tencent.wcdb.database.SQLiteDatabase;
import rg0.j1;

/* loaded from: classes9.dex */
public final /* synthetic */ class d0$$a implements DatabaseErrorHandler {

    /* renamed from: a */
    public final /* synthetic */ d0 f129203a;

    public /* synthetic */ d0$$a(d0 d0Var) {
        this.f129203a = d0Var;
    }

    @Override // com.tencent.wcdb.DatabaseErrorHandler
    public final void onCorruption(SQLiteDatabase sQLiteDatabase) {
        d0 d0Var = this.f129203a;
        t tVar = d0Var.f129183d;
        new FTSBuildInfoReportStruct();
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FTS_MASTER_DB_CORRUPT_REBUILD_TIME_INT_SYNC;
        int iIntValue = ((Integer) r2VarD.m(y2Var, 5)).intValue();
        m2.e("MicroMsg.FTS.PluginFTS", "DB onCorrupt dbCorruptRebuildTimes: %d", Integer.valueOf(iIntValue));
        if (iIntValue <= 0) {
            d0Var.lb("CorruptAndRecoverOverThreeTime");
            return;
        }
        j1.i();
        j1.u().d().x(y2Var, Integer.valueOf(iIntValue - 1));
        try {
            d0Var.Ca();
            d0Var.Fa();
            d0Var.sa();
            o.f();
            tVar.a().b();
            m2.j("MicroMsg.FTS.FTSTaskDaemon", "searchTaskThread clearAllTask", null);
            d0Var.f129184e.a().b();
            m2.j("MicroMsg.FTS.FTSTaskDaemon", "searchTaskThread clearAllTask", null);
            tVar.b(-131072, new j0(d0Var));
            tVar.b(-131071, new i0(d0Var, null));
        } catch (Exception e16) {
            m2.n("MicroMsg.FTS.PluginFTS", e16, "onCorruption handle error", new Object[0]);
        }
        d0Var.lb("CorruptAndTryFix");
        throw new q("Throw FTSStopTaskException From FTSDatabaseErrorHandler");
    }
}
