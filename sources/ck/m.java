package ck;

import android.content.Context;
import com.tencent.matrix.lifecycle.owners.ProcessExplicitBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppDeepBackgroundOwner;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.app.plugin.worker.DBDataCleanWorkManger;
import com.tencent.mm.autogen.mmdata.rpt.MsgRefactorReportStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class m {
    public m(kotlin.jvm.internal.i iVar) {
    }

    public final int a() {
        int i16 = Calendar.getInstance().get(11);
        return 1 <= i16 && i16 <= 6 ? ((Number) ((oh5.n) DBDataCleanWorkManger.f51110s).getValue()).intValue() : ((Number) ((oh5.n) DBDataCleanWorkManger.f51109r).getValue()).intValue();
    }

    public final t5.y b(Context context) {
        if (!(AppExplicitBackgroundOwner.INSTANCE.isBackground() || AppDeepBackgroundOwner.INSTANCE.isBackground() || ProcessExplicitBackgroundOwner.INSTANCE.isBackground()) && !((Boolean) ((oh5.n) DBDataCleanWorkManger.f51108q).getValue()).booleanValue()) {
            m2.j("MicroMsg.DBDataCleanWorkManger", "Foreground task not executed", null);
            return t5.y.a();
        }
        if (DBDataCleanWorkManger.f51111t) {
            m2.j("MicroMsg.DBDataCleanWorkManger", "is working, not executed", null);
            return t5.y.a();
        }
        DBDataCleanWorkManger.f51111t = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        sn0.p.T0.getClass();
        MsgRefactorReportStruct msgRefactorReportStruct = new MsgRefactorReportStruct();
        msgRefactorReportStruct.p("db_start_clean");
        msgRefactorReportStruct.k();
        m2.j("MicroMsg.DBDataCleanWorkManger", "Background task executed start", null);
        List list = DBDataCleanWorkManger.f51106o;
        if (list == null) {
            kotlin.jvm.internal.o.o("works");
            throw null;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            Object objNewInstance = Class.forName(((Class) it.next()).getName()).getConstructor(Context.class).newInstance(context);
            t tVar = objNewInstance instanceof t ? (t) objNewInstance : null;
            if (tVar != null) {
                tVar.a();
            }
        }
        DBDataCleanWorkManger.f51111t = false;
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        sn0.p.T0.getClass();
        MsgRefactorReportStruct msgRefactorReportStruct2 = new MsgRefactorReportStruct();
        msgRefactorReportStruct2.p("db_end_clean");
        msgRefactorReportStruct2.f56381n = (int) (jCurrentTimeMillis2 / 1000);
        msgRefactorReportStruct2.k();
        m2.j("MicroMsg.DBDataCleanWorkManger", "Background task executed done, timeCost: " + jCurrentTimeMillis2, null);
        return t5.y.a();
    }
}
