package rc4;

import android.content.ContentValues;
import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import gl.p0;
import ht4.i0;
import kotlin.jvm.internal.o;
import lt4.d0;
import lt4.h0;
import lt4.m0;
import rg0.j1;
import ug0.h;
import ug0.i;
import ug0.k;

/* loaded from: classes4.dex */
public final class e {

    /* renamed from: a */
    public static final e f344350a = new e();

    public final i0 a() {
        i iVar = k.f372754h;
        i0 i0VarL2 = ((c) iVar.a(c.class)).L2();
        if (i0VarL2 != null) {
            return i0VarL2;
        }
        b();
        i0 i0VarL22 = ((c) iVar.a(c.class)).L2();
        o.d(i0VarL22);
        return i0VarL22;
    }

    public final void b() {
        c1 c1VarA;
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SNS_BACKGROUND_VIDEO_DATA_DB_VERSION_INT;
        Object objM = r2VarD.m(y2Var, 0);
        o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        if (iIntValue != 0) {
            m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "diff sql version\uff0c delete sql file, " + iIntValue + ", 0", null);
            w6.f(j1.u().h() + "mediaOpt/remux/dbFolder/");
        }
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(c.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(c.class);
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(j1.u().h() + "mediaOpt/remux/dbFolder/");
        sb6.append("background_video_table.db");
        if (((c) c1VarA).B3(sb6.toString())) {
            j1.u().d().x(y2Var, 0);
        }
    }

    public final p0 c(int i16, int i17) {
        i0 i0VarA = a();
        lt4.i iVarD = new m0("sns_local_id", String.valueOf(i16)).d(new m0("sns_create_time", String.valueOf(i17)));
        d0 d0VarI = p0.R.i();
        d0VarI.f300464c = "MicroMsg\uff0cBackgroundVideoInfoStorageManager";
        d0VarI.f300465d = iVarD;
        p0 p0Var = (p0) d0VarI.a().o(i0VarA, p0.class);
        StringBuilder sb6 = new StringBuilder("selectVideoInfoBySnsLocalIdAndCreateTime >> snsLocalId: ");
        sb6.append(i16);
        sb6.append(", snsCreateTime: ");
        sb6.append(i17);
        sb6.append(", result is find: ");
        sb6.append(p0Var != null);
        m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", sb6.toString(), null);
        return p0Var;
    }

    public final p0 d(String workTagId) {
        o.g(workTagId, "workTagId");
        i0 i0VarA = a();
        d0 d0VarI = p0.R.i();
        d0VarI.f300465d = p0.S.j(workTagId);
        d0VarI.f300464c = "MicroMsg.SDK.BaseBackgroundVideoInfo";
        p0 p0Var = (p0) d0VarI.a().o(i0VarA, p0.class);
        StringBuilder sb6 = new StringBuilder("selectVideoInfoByWorkTagId >> workTagId: ");
        sb6.append(workTagId);
        sb6.append(", result is find: ");
        sb6.append(p0Var != null);
        m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", sb6.toString(), null);
        return p0Var;
    }

    public final void e(String workTagId, boolean z16) {
        o.g(workTagId, "workTagId");
        i0 i0VarA = a();
        lt4.i0 i0Var = p0.R;
        ContentValues contentValues = new ContentValues();
        contentValues.put("is_sns_double_check", Integer.valueOf(z16 ? 1 : 2));
        h0 h0VarJ = p0.S.j(workTagId);
        lt4.c1 c1VarJ = p0.R.j(contentValues);
        c1VarJ.b(h0VarJ);
        m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "updateUseSnsDoubleCheckByWorkTagId >> workTagId: " + workTagId + ", isUse: " + z16 + ", result: " + c1VarJ.a().f(i0VarA), null);
    }

    public final void f(String workTagId, int i16) {
        o.g(workTagId, "workTagId");
        i0 i0VarA = a();
        lt4.i0 i0Var = p0.R;
        ContentValues contentValues = new ContentValues();
        contentValues.put("work_type", Integer.valueOf(i16));
        h0 h0VarJ = p0.S.j(workTagId);
        lt4.c1 c1VarJ = p0.R.j(contentValues);
        c1VarJ.b(h0VarJ);
        m2.j("MicroMsg\uff0cBackgroundVideoInfoStorageManager", "updateWorkTypeByWorkTagId >> workTagId: " + workTagId + ", workType: " + i16 + ", result: " + c1VarJ.a().f(i0VarA), null);
    }
}
