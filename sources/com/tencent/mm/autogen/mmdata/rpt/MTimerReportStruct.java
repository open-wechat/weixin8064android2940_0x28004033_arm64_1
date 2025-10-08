package com.tencent.mm.autogen.mmdata.rpt;

import gl.d4;
import ql3.a;

/* loaded from: classes4.dex */
public final class MTimerReportStruct extends a {
    public MTimerReportStruct() {
        j("initOfflineTask", "");
        j("setTask", "");
        j("unsetTask", "");
        j("executeTask", "");
        j("executeTaskTime", 0);
        j(d4.COL_UPDATETIME, "");
    }

    @Override // ql3.a
    public int g() {
        return 25357;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(f("initOfflineTask"));
        stringBuffer.append(",");
        stringBuffer.append(f("setTask"));
        stringBuffer.append(",");
        stringBuffer.append(f("unsetTask"));
        stringBuffer.append(",");
        stringBuffer.append(f("executeTask"));
        stringBuffer.append(",");
        stringBuffer.append(f("executeTaskTime"));
        stringBuffer.append(",");
        stringBuffer.append(f(d4.COL_UPDATETIME));
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("initOfflineTask:");
        stringBuffer.append(f("initOfflineTask"));
        stringBuffer.append("\r\nsetTask:");
        stringBuffer.append(f("setTask"));
        stringBuffer.append("\r\nunsetTask:");
        stringBuffer.append(f("unsetTask"));
        stringBuffer.append("\r\nexecuteTask:");
        stringBuffer.append(f("executeTask"));
        stringBuffer.append("\r\nexecuteTaskTime:");
        stringBuffer.append(f("executeTaskTime"));
        stringBuffer.append("\r\nupdateTime:");
        stringBuffer.append(f(d4.COL_UPDATETIME));
        return stringBuffer.toString();
    }
}
