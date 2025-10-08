package ts0;

import android.content.ContentValues;
import androidx.lifecycle.c1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import gl.ab;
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
public final class d {

    /* renamed from: a */
    public static final d f366763a = new d();

    public final i0 a() {
        i iVar = k.f372754h;
        i0 i0VarL2 = ((b) iVar.a(b.class)).L2();
        if (i0VarL2 != null) {
            return i0VarL2;
        }
        b();
        i0 i0VarL22 = ((b) iVar.a(b.class)).L2();
        o.d(i0VarL22);
        return i0VarL22;
    }

    public final void b() {
        c1 c1VarA;
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_SNS_TEMPLATE_BACKGROUND_VIDEO_DATA_DB_VERSION_INT;
        Object objM = r2VarD.m(y2Var, 0);
        o.e(objM, "null cannot be cast to non-null type kotlin.Int");
        int iIntValue = ((Integer) objM).intValue();
        String str = j1.u().h() + "mediaOpt/maas_clip/dbFolder/";
        if (iIntValue != 0) {
            m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "diff sql version\uff0c delete sql file, " + iIntValue + ", 0", null);
            w6.f(str);
        }
        synchronized (k.f372755i) {
            j1.b().c();
            if (!k.class.isAssignableFrom(b.class)) {
                throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
            }
            c1VarA = new androidx.lifecycle.j1(j1.b().f345549g, new h()).a(b.class);
        }
        if (((b) c1VarA).B3(str + "template_background_video_table.db")) {
            j1.u().d().x(y2Var, 0);
        }
    }

    public final ab c(int i16, int i17) {
        i0 i0VarA = a();
        lt4.i iVarD = new m0("sns_local_id", String.valueOf(i16)).d(new m0("sns_create_time", String.valueOf(i17)));
        d0 d0VarI = ab.f248292y.i();
        d0VarI.f300464c = "MicroMsg.TemplateBackgroundVideoInfoStorageManager";
        d0VarI.f300465d = iVarD;
        ab abVar = (ab) d0VarI.a().o(i0VarA, ab.class);
        StringBuilder sb6 = new StringBuilder("selectVideoInfoBySnsLocalIdAndCreateTime >> snsLocalId: ");
        sb6.append(i16);
        sb6.append(", snsCreateTime: ");
        sb6.append(i17);
        sb6.append(", result is find: ");
        sb6.append(abVar != null);
        m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", sb6.toString(), null);
        return abVar;
    }

    public final ab d(String workTagId) {
        o.g(workTagId, "workTagId");
        i0 i0VarA = a();
        d0 d0VarI = ab.f248292y.i();
        d0VarI.f300465d = ab.f248293z.j(workTagId);
        d0VarI.f300464c = "MicroMsg.SDK.BaseTemplateBackgroundVideoInfo";
        ab abVar = (ab) d0VarI.a().o(i0VarA, ab.class);
        StringBuilder sb6 = new StringBuilder("selectVideoInfoByWorkTagId >> workTagId: ");
        sb6.append(workTagId);
        sb6.append(", workType:");
        sb6.append(abVar != null ? Integer.valueOf(abVar.field_work_type) : null);
        sb6.append(", result is find: ");
        sb6.append(abVar != null);
        m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", sb6.toString(), null);
        return abVar;
    }

    public final void e(String workTagId, int i16) {
        o.g(workTagId, "workTagId");
        i0 i0VarA = a();
        lt4.i0 i0Var = ab.f248292y;
        ContentValues contentValues = new ContentValues();
        contentValues.put("work_type", Integer.valueOf(i16));
        h0 h0VarJ = ab.f248293z.j(workTagId);
        lt4.c1 c1VarJ = ab.f248292y.j(contentValues);
        c1VarJ.b(h0VarJ);
        m2.j("MicroMsg.TemplateBackgroundVideoInfoStorageManager", "updateWorkTypeByWorkTagId >> workTagId: " + workTagId + ", workType: " + i16 + ", result: " + c1VarJ.a().f(i0VarA), null);
    }
}
