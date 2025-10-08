package ti1;

import android.database.Cursor;
import com.tencent.mm.autogen.events.ExDeviceGetBoundDevicesEvent;
import com.tencent.mm.autogen.events.ExDeviceGetBoundIotDevicesEvent;
import com.tencent.mm.autogen.events.GetCardCountEvent;
import com.tencent.mm.autogen.events.OnAuthSyncEvent;
import com.tencent.mm.pluginsdk.model.app.l5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dv0.y1;
import java.util.ArrayList;
import nt0.s9;
import tq4.lf;

/* loaded from: classes9.dex */
public class a implements Runnable {
    public a(b bVar) {
    }

    @Override // java.lang.Runnable
    public void run() {
        s9.I("ver" + lf.f366626g);
        com.tencent.mm.pluginsdk.model.app.d1 d1VarYa = l5.ya();
        d1VarYa.getClass();
        com.tencent.mm.pluginsdk.model.app.z zVarSa = qd3.p.sa();
        zVarSa.getClass();
        ArrayList arrayList = new ArrayList();
        Cursor cursorRawQuery = zVarSa.rawQuery("select appId from AppInfo where openId is NULL ", new String[0]);
        if (cursorRawQuery == null) {
            m2.e("MicroMsg.AppInfoStorage", "get null cursor", null);
        } else {
            int count = cursorRawQuery.getCount();
            if (count <= 0) {
                m2.s("MicroMsg.AppInfoStorage", "getNullOpenIdList fail, cursor count = " + count, null);
                cursorRawQuery.close();
            } else {
                if (cursorRawQuery.moveToFirst()) {
                    while (!cursorRawQuery.isAfterLast()) {
                        int columnIndex = cursorRawQuery.getColumnIndex("appId");
                        if (columnIndex >= 0) {
                            String string = cursorRawQuery.getString(columnIndex);
                            if (!x8.K0(string)) {
                                arrayList.add(string);
                            }
                        }
                        cursorRawQuery.moveToNext();
                    }
                }
                cursorRawQuery.close();
            }
        }
        d1VarYa.c(arrayList);
        if (com.tencent.mm.sdk.event.d.f181880d == null) {
            m2.e("MicroMsg.BigBallAuthHandle", "EventPool is null.", null);
            return;
        }
        GetCardCountEvent getCardCountEvent = new GetCardCountEvent();
        getCardCountEvent.f51727g.f213151a = true;
        getCardCountEvent.e();
        new ExDeviceGetBoundDevicesEvent().e();
        ExDeviceGetBoundIotDevicesEvent exDeviceGetBoundIotDevicesEvent = new ExDeviceGetBoundIotDevicesEvent();
        exDeviceGetBoundIotDevicesEvent.f51478g.f214073a = true;
        exDeviceGetBoundIotDevicesEvent.e();
        new OnAuthSyncEvent().e();
        com.tencent.mm.modelsimple.a0.K(true);
        y1.aa().h(3);
        m2.j("MicroMsg.BigBallAuthHandle", "summerbadcr triggerSync bgfg after manual auth", null);
    }

    public String toString() {
        return super.toString() + "|onGYNetEnd2";
    }
}
