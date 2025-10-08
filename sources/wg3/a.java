package wg3;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import sn0.g0;

/* loaded from: classes4.dex */
public class a implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCString iPCString = (IPCString) obj;
        m2.j("MicroMsg.DelMailMsgTask", "delete mail msg %s", iPCString.toString());
        String[] strArrSplit = iPCString.toString().split(";");
        if (strArrSplit.length == 2) {
            long jE1 = x8.E1(strArrSplit[0]);
            String str = strArrSplit[1];
            if (jE1 != 0) {
                g0.g7(str, jE1);
            }
        }
    }
}
