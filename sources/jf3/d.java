package jf3;

import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import rg0.j1;
import ug0.h;
import ug0.k;

/* loaded from: classes4.dex */
public final class d {
    public d(i iVar) {
    }

    public final void a() {
        c1 c1VarA;
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_PREDOWNLOAD_CHECK_DB_VERSION_INT;
        Object objM = r2VarD.m(y2Var, 0);
        String str = j1.u().h() + "PreDownloadCheck.db";
        if (!o.b(objM, 2)) {
            m2.j("MicroMsg.PreDownloadCheckDB", "diff version, delete old db;", null);
            w6.h(str);
        }
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(e.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(e.class);
        }
        if (((e) c1VarA).B3(str)) {
            j1.u().d().x(y2Var, 2);
        }
    }
}
