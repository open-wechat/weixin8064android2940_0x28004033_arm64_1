package sw;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.e0;
import com.tencent.mm.pluginsdk.res.downloader.checkresupdate.v;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.ac;
import yy0.j1;

/* loaded from: classes6.dex */
public class a implements ac {
    @Override // nt0.ac
    public void D0(p0 p0Var) {
        String strG = j1.g(p0Var.f66635a.f395287h);
        if (x8.K0(strG)) {
            m2.s("CheckResUpdateSysCmdMsgListener", "msg content is null", null);
            return;
        }
        if (x8.K0(strG)) {
            return;
        }
        Map mapC = da.c(strG, "sysmsg", null);
        e0.a(0L, 0L);
        Object[] objArr = new Object[1];
        objArr[0] = mapC == null ? "null" : String.valueOf(mapC.size());
        m2.j("MicroMsg.CheckResUpdateNewXmlParser", "parsed values.size = %s", objArr);
        if (mapC == null) {
            e0.a(0L, 30L);
        } else {
            e0.a(0L, 31L);
        }
        if (mapC == null || mapC.size() <= 0) {
            return;
        }
        String str = (String) mapC.get(".sysmsg.$type");
        if (str == null) {
            str = "";
        }
        if (str.equalsIgnoreCase("resourcemgr")) {
            v.c(".sysmsg", "delete", mapC, true);
            v.c(".sysmsg", "cache", mapC, true);
            v.c(".sysmsg", "decrypt", mapC, true);
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
