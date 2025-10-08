package ba4;

import com.tencent.mm.R;
import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import rj.y;
import tq4.lf;

/* loaded from: classes11.dex */
public class h extends ConcurrentHashMap {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m f13931d;

    public h(m mVar, a aVar) {
        this.f13931d = mVar;
        w9.a(R.string.fyt);
    }

    public void a() throws Throwable {
        Map map;
        String str;
        r6 r6Var = new r6(m.f13942i);
        boolean zM = r6Var.m();
        m mVar = this.f13931d;
        if (!zM) {
            try {
                r6Var.k();
                w6.a(m.f13942i, (mVar.f13947d + "\n").getBytes());
            } catch (IOException e16) {
                m2.e("MicroMsg.MMTraceRoute", "create log file err " + e16.getMessage(), null);
                m2.n("MicroMsg.MMTraceRoute", e16, "", new Object[0]);
                m.a(mVar);
                return;
            }
        }
        Iterator it = mVar.f13945b.entrySet().iterator();
        while (it.hasNext()) {
            String str2 = (String) ((Map.Entry) it.next()).getKey();
            if (!x8.K0(str2) && mVar.f13945b.containsKey(str2) && (map = (Map) mVar.f13945b.get(str2)) != null) {
                if (map.size() != 1 || map.get(1) == null) {
                    String str3 = "";
                    boolean z16 = false;
                    for (int i16 = 0; i16 < map.size() && !z16; i16++) {
                        if (map.get(Integer.valueOf(i16)) != null) {
                            String string = ((StringBuilder) map.get(Integer.valueOf(i16))).toString();
                            if (!x8.K0(string)) {
                                str3 = str3 + string;
                                if (string.contains("FIN")) {
                                    z16 = true;
                                }
                            }
                        }
                    }
                    str = str3;
                } else {
                    str = "" + ((StringBuilder) map.get(1)).toString();
                }
                if (str.length() > 0) {
                    m2.j("MicroMsg.MMTraceRoute", str2 + str, null);
                    w6.a(m.f13942i, str.getBytes());
                }
            }
        }
        byte[] bArrO = w6.O(m.f13942i, 0, -1);
        if (x8.M0(bArrO)) {
            m2.e("MicroMsg.MMTraceRoute", "read log failed", null);
            m.a(mVar);
            return;
        }
        int length = bArrO.length;
        String lowerCase = rj.k.g(String.format("weixin#$()%d%d", Integer.valueOf(lf.f366626g), Integer.valueOf(length)).getBytes()).toLowerCase();
        byte[] bArrA = y.a(bArrO);
        PByteArray pByteArray = new PByteArray();
        rj.d.b(pByteArray, bArrA, lowerCase.getBytes());
        ot4.d.b(new g(this, length, lowerCase, pByteArray), "MMTraceRoute_uploadLog");
    }
}
