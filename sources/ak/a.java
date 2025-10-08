package ak;

import android.database.Cursor;
import com.tencent.mm.autogen.events.ExtCursorForTimeLineEvent;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.event.IEvent;
import dl.f8;

/* loaded from: classes4.dex */
public class a extends com.tencent.mm.sdk.event.n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        String str;
        ExtCursorForTimeLineEvent extCursorForTimeLineEvent = (ExtCursorForTimeLineEvent) iEvent;
        if (cw3.q0.e() == null) {
            return true;
        }
        f8 f8Var = extCursorForTimeLineEvent.f51543h;
        cw3.h0 h0VarE = cw3.q0.e();
        String str2 = extCursorForTimeLineEvent.f51542g.f212687a;
        a2 a2Var = (a2) h0VarE;
        a2Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getCursorForTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        a2Var.C3();
        if (a2Var.y4(str2)) {
            str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 )  AND " + a2Var.X1(str2);
        } else {
            str = "select *,rowid from SnsInfo  where  (sourceType & 2 != 0 ) ";
        }
        Cursor cursorJ = a2Var.f156212d.j(str + a2.f156200o, null);
        SnsMethodCalculate.markEndTimeMs("getCursorForTimeLine", "com.tencent.mm.plugin.sns.storage.SnsInfoStorage");
        f8Var.f212789a = cursorJ;
        return true;
    }
}
