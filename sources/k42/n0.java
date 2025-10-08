package k42;

import android.os.SystemClock;
import b32.o1;
import com.tencent.mm.autogen.events.FinderSyncRedDotEvent;
import com.tencent.mm.autogen.mmdata.rpt.FinderRedDotInfoStruct;
import com.tencent.mm.autogen.mmdata.rpt.FinderSyncRedDotStruct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.gd;
import java.util.ArrayList;
import java.util.Iterator;
import wq4.jq2;
import wq4.kr2;
import wq4.lk2;
import wq4.mq2;
import wq4.ms0;

/* loaded from: classes9.dex */
public class n0 implements o1 {

    /* renamed from: d */
    public final FinderSyncRedDotStruct f286217d = new FinderSyncRedDotStruct();

    public final void a(String str, String str2, int i16, int i17) {
        if (x8.K0(str)) {
            return;
        }
        FinderSyncRedDotStruct finderSyncRedDotStruct = this.f286217d;
        finderSyncRedDotStruct.f55050d = finderSyncRedDotStruct.b("TipsId", str, true);
        finderSyncRedDotStruct.f55053g = finderSyncRedDotStruct.b("CtrlType", str2, true);
        finderSyncRedDotStruct.f55051e = i16;
        finderSyncRedDotStruct.f55052f = i17;
        finderSyncRedDotStruct.k();
        m2.j("MicroMsg.FinderSyncReportHandler", "report RedDot [%s] ctrl[%s] scene[%d] cmdId[%d]", str, str2, Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // b32.o1
    public void e1(ms0 ms0Var, int i16, int i17) {
        int i18;
        if (ms0Var == null) {
            return;
        }
        boolean z16 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        int i19 = 0;
        if (ms0Var.getInteger(0) != 113) {
            i18 = 0;
        } else {
            ArrayList arrayList = new ArrayList();
            jq2 jq2Var = new jq2();
            try {
                jq2Var.parseFrom(ms0Var.getByteString(1).g());
                if (jq2Var.getList(0) != null) {
                    int i26 = 0;
                    while (i26 < jq2Var.getList(i19).size()) {
                        mq2 mq2Var = (mq2) jq2Var.getList(i19).get(i26);
                        if (mq2Var != null && ((lk2) mq2Var.getCustom(i19)) != null && ((lk2) mq2Var.getCustom(i19)).f404137g != null && !((lk2) mq2Var.getCustom(i19)).f404137g.isEmpty()) {
                            Iterator it = ((lk2) mq2Var.getCustom(i19)).f404137g.iterator();
                            while (it.hasNext()) {
                                kr2 kr2Var = (kr2) it.next();
                                if ("FinderEntrance".equals(kr2Var.f403377i) || "NearbyEntrance".equals(kr2Var.f403377i) || "FinderLiveEntrance".equals(kr2Var.f403377i)) {
                                    FinderRedDotInfoStruct finderRedDotInfoStruct = new FinderRedDotInfoStruct();
                                    finderRedDotInfoStruct.f54858d = finderRedDotInfoStruct.b("TipsId", ((lk2) mq2Var.getCustom(i19)).f404138h, true);
                                    finderRedDotInfoStruct.f54860f = ((lk2) mq2Var.getCustom(0)).f404135e;
                                    finderRedDotInfoStruct.f54861g = finderRedDotInfoStruct.b("Path", kr2Var.f403377i, true);
                                    finderRedDotInfoStruct.f54862h = kr2Var.f403372d;
                                    String str = kr2Var.f403375g;
                                    if (str == null) {
                                        str = "";
                                    }
                                    finderRedDotInfoStruct.f54863i = finderRedDotInfoStruct.b("Url", str, true);
                                    finderRedDotInfoStruct.f54859e = i17;
                                    arrayList.add(finderRedDotInfoStruct);
                                    i19 = 0;
                                }
                            }
                        }
                        i26++;
                        i19 = 0;
                    }
                }
                if (!arrayList.isEmpty()) {
                    StringBuffer stringBuffer = new StringBuffer();
                    StringBuffer stringBuffer2 = new StringBuffer();
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        FinderRedDotInfoStruct finderRedDotInfoStruct2 = (FinderRedDotInfoStruct) it5.next();
                        stringBuffer.append(finderRedDotInfoStruct2.f54858d);
                        stringBuffer.append(";");
                        stringBuffer2.append(finderRedDotInfoStruct2.f54860f);
                        stringBuffer2.append(";");
                    }
                    try {
                        a(stringBuffer.toString(), stringBuffer2.toString(), i17, ms0Var.getInteger(0));
                    } catch (Exception e16) {
                        e = e16;
                        i18 = 0;
                        m2.n("MicroMsg.FinderSyncReportHandler", e, "report tab tips", new Object[0]);
                        FinderSyncRedDotEvent finderSyncRedDotEvent = new FinderSyncRedDotEvent();
                        ms0Var.getInteger(i18);
                        gd gdVar = finderSyncRedDotEvent.f51673g;
                        gdVar.getClass();
                        gdVar.getClass();
                        gdVar.getClass();
                        finderSyncRedDotEvent.e();
                        m2.j("MicroMsg.FinderSyncReportHandler", "FinderSyncReport handle cmd[%d] selector[%d] scene[%d] cost[%d]", Integer.valueOf(ms0Var.getInteger(i18)), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
                    }
                }
                i18 = 0;
            } catch (Exception e17) {
                e = e17;
            }
        }
        FinderSyncRedDotEvent finderSyncRedDotEvent2 = new FinderSyncRedDotEvent();
        ms0Var.getInteger(i18);
        gd gdVar2 = finderSyncRedDotEvent2.f51673g;
        gdVar2.getClass();
        gdVar2.getClass();
        gdVar2.getClass();
        finderSyncRedDotEvent2.e();
        m2.j("MicroMsg.FinderSyncReportHandler", "FinderSyncReport handle cmd[%d] selector[%d] scene[%d] cost[%d]", Integer.valueOf(ms0Var.getInteger(i18)), Integer.valueOf(i16), Integer.valueOf(i17), Long.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
    }
}
