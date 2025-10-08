package com.tencent.mm.plugin.appbrand.appcache.predownload;

import android.database.sqlite.SQLiteDiskIOException;
import android.util.LongSparseArray;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import java.util.List;

/* loaded from: classes4.dex */
public class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f71450d;

    public h(long j16) {
        this.f71450d = j16;
    }

    public final void a(List list) {
        o11.f.INSTANCE.b(0, 0);
        ma5.g gVarJ = new i(list, null).j();
        f65.j jVar = f65.d.f226143b;
        gVarJ.a(jVar, new g(this));
        gVarJ.q(jVar, new f(this));
    }

    @Override // java.lang.Runnable
    public void run() {
        int size;
        List listP;
        LongSparseArray longSparseArray = i.f71453m;
        synchronized (longSparseArray) {
            longSparseArray.remove(this.f71450d);
            size = longSparseArray.size();
        }
        if (size > 0) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1422, 12);
        }
        if (!rg0.j1.b().f345558p || h9.sa() == null || h9.ga() == null) {
            return;
        }
        r2 r2VarD = rg0.j1.u().d();
        y2 y2Var = y2.APPBRAND_PREDOWNLOAD_CGI_PULL_LAST_TIME_IN_SECOND_LONG;
        long jLongValue = ((Long) r2VarD.m(y2Var, 0L)).longValue();
        long j16 = AppBrandGlobalSystemConfig.b().M.f72842d;
        long jI1 = x8.i1();
        int i16 = 0;
        boolean z16 = true;
        if (jI1 < jLongValue + j16 && jLongValue <= j16 + jI1) {
            z16 = false;
        }
        if (z16) {
            rg0.j1.u().d().x(y2Var, Long.valueOf(jI1));
            try {
                listP = i.p();
            } catch (SQLiteDiskIOException | com.tencent.wcdb.database.SQLiteDiskIOException e16) {
                m2.e("MicroMsg.AppBrand.CgiBatchSyncPkgVersion", "pullIfExceedLimit::collectReqInfoList, e=%s", e16);
                listP = null;
            }
            if (x8.L0(listP)) {
                m2.e("MicroMsg.AppBrand.CgiBatchSyncPkgVersion", "pullIfExceedLimit, empty list", null);
                return;
            }
            m2.j("MicroMsg.AppBrand.CgiBatchSyncPkgVersion", "pullIfExceedLimit, collectReqInfoList.size=%d", Integer.valueOf(listP.size()));
            int i17 = AppBrandGlobalSystemConfig.b().M.f72845g;
            int i18 = 0;
            while (i16 < listP.size() / i17) {
                int i19 = i16 * i17;
                int i26 = i19 + i17;
                a(listP.subList(i19, i26));
                i16++;
                i18 = i26;
            }
            if (i18 < listP.size()) {
                a(listP.subList(i18, listP.size()));
            }
        }
    }
}
