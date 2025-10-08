package fy1;

import android.os.Process;
import com.tencent.mm.autogen.mmdata.rpt.SessionFlowSingleStatStruct;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import rg0.j1;

/* loaded from: classes14.dex */
public abstract class b {
    public static boolean a(String str) {
        if (str == null || str.isEmpty()) {
            return false;
        }
        m2.j("HABBYGE-MALI.HellSessionDetailReport", "reportSessionDetail: %s", str);
        List listC = ql3.a.c(str.replace(',', '#'), 5120);
        if (listC == null) {
            return false;
        }
        SessionFlowSingleStatStruct sessionFlowSingleStatStruct = new SessionFlowSingleStatStruct();
        sessionFlowSingleStatStruct.f57358d = Process.myPid();
        sessionFlowSingleStatStruct.f57359e = sessionFlowSingleStatStruct.b("PName", ((vg0.c) j1.p().a()).f381488a, true);
        sessionFlowSingleStatStruct.f57360f = ql3.a.e();
        ArrayList arrayList = (ArrayList) listC;
        sessionFlowSingleStatStruct.f57362h = arrayList.size();
        for (int i16 = 0; i16 < arrayList.size(); i16++) {
            sessionFlowSingleStatStruct.f57361g = i16;
            sessionFlowSingleStatStruct.f57363i = sessionFlowSingleStatStruct.b("DataContent", (String) arrayList.get(i16), false);
            sessionFlowSingleStatStruct.k();
        }
        return true;
    }
}
