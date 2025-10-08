package vq1;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes12.dex */
public final class g implements Runnable {

    /* renamed from: d */
    public static final g f385454d = new g();

    @Override // java.lang.Runnable
    public final void run() {
        boolean zContains;
        Iterator it = ((LinkedHashMap) i.f385459g).keySet().iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            List list = a.f385433e;
            if (list != null) {
                zContains = ((ArrayList) list).contains(Integer.valueOf(iIntValue));
            } else {
                zContains = true;
            }
            if (zContains) {
                s sVarA = k.f385462a.a(iIntValue);
                if (sVarA != null) {
                    q3 q3VarI = sVarA.i();
                    Message messageObtainMessage = sVarA.i().obtainMessage();
                    messageObtainMessage.what = 1003;
                    q3VarI.sendMessage(messageObtainMessage);
                }
                m2.j("MicroMsg.CgiReportService", "bizId = " + iIntValue + " start do history msg!", null);
            }
        }
    }
}
